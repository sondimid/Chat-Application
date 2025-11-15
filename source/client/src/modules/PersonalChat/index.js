import { useEffect, useRef, useState } from 'react'
import axios from 'axios'
import ChatArea from '../../components/ChatArea'

const PersonalChat = ({ user, activeChat, stompClient }) => {
	const [messages, setMessages] = useState([])
	const messagesRef = useRef([])
	const activeChatRef = useRef(null)
	const subscriptionRef = useRef(null)

	// Update refs
	useEffect(() => { activeChatRef.current = activeChat }, [activeChat])
	useEffect(() => { messagesRef.current = messages }, [messages])

	// Subscribe to /user/queue/messages once after connect
	useEffect(() => {
		if (!stompClient || !user?.id) return

		if (!stompClient.connected) {
			// wait until connected
			const checkConnect = setInterval(() => {
				if (stompClient.connected) {
					clearInterval(checkConnect)
					subscribeToMessages()
				}
			}, 100)
		} else {
			subscribeToMessages()
		}

		function subscribeToMessages() {
			if (subscriptionRef.current) return

			subscriptionRef.current = stompClient.subscribe('/user/queue/messages', frame => {
				try {
					const msg = JSON.parse(frame.body)

					const normalized = {
						id: msg.id || Date.now(),
						text: msg.content,
						senderId: msg.senderId,
						receiverId: msg.receiverId,
						time: msg.timestamp
							? new Date(msg.timestamp).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
							: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
					}


					setMessages(prev => [...prev, normalized])
					
				} catch (err) {
					console.error('[PersonalChat] Error parsing message:', err)
				}
			})
		}

		return () => {
			if (subscriptionRef.current) {
				subscriptionRef.current.unsubscribe()
				subscriptionRef.current = null
			}
		}
	}, [stompClient, user?.id])

	// Load chat history when active chat changes
	useEffect(() => {
		if (!activeChat || activeChat.type === 'room') {
			setMessages([])
			return
		}

		const loadMessages = async () => {
			try {
				const res = await axios.get(
					`http://localhost:8080/api/v1/message/user/${activeChat.id}`,
					{ withCredentials: true }
				)
				const data = res.data?.data || []
				const formatted = data.map(msg => ({
					id: msg.id,
					text: msg.content,
					senderId: msg.senderId,
					receiverId: msg.receiverId,
					time: msg.timestamp
						? new Date(msg.timestamp).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
						: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
				}))
				setMessages(formatted)
				messagesRef.current = formatted
			} catch (error) {
				console.error('[PersonalChat] Failed to load messages:', error)
				setMessages([])
			}
		}

		loadMessages()
	}, [activeChat?.id])

	// Send message
	const handleSendMessage = (content) => {
		const trimmed = content?.trim()
		if (!trimmed || !user || !stompClient) return

		const receiverId = activeChatRef.current?.id
		if (!receiverId) return

		// Optimistic UI update
		const optimistic = {
			id: 'temp-' + Date.now(),
			text: trimmed,
			senderId: user.id,
			receiverId,
			time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
		}
		setMessages(prev => [...prev, optimistic])

		const payload = {
			content: trimmed,
			senderId: user.id,
			receiverId
		}

		try {
			stompClient.publish({
				destination: '/app/user',
				body: JSON.stringify(payload)
			})
		} catch (err) {
			console.error('[PersonalChat] Publish error:', err)
		}
	}

	return (
		<ChatArea
			messages={messages}
			currentUser={user}
			receiver={activeChat}
			onSendMessage={handleSendMessage}
			isGroupChat={false}
		/>
	)
}

export default PersonalChat
