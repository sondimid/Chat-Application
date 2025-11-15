import { useEffect, useRef, useState } from 'react'
import axios from 'axios'
import ChatArea from '../../components/ChatArea'

const PersonalChat = ({ user, activeChat, stompClient }) => {
	const [messages, setMessages] = useState([])
	const messagesRef = useRef([])
	const activeChatRef = useRef(null)
	const subscriptionRef = useRef(null)

	// Update activeChatRef for latest value
	useEffect(() => {
		activeChatRef.current = activeChat
	}, [activeChat])

	useEffect(() => {
		messagesRef.current = messages
	}, [messages])

	//  Subscribe WebSocket for personal messages
	useEffect(() => {
		if (!stompClient || !stompClient.connected || !user?.id) {
			return
		}

		

		console.log(" Subscribing to personal messages: /queue/user/messages" + user.id)

		const subscription = stompClient.subscribe(`/user/queue/messages`, messageFrame => {
			try {
				const receivedMsg = JSON.parse(messageFrame.body)

				setMessages(prev => [
					...prev,
					{
						id: receivedMsg.id || Date.now(),
						text: receivedMsg.content,
						senderId: receivedMsg.senderId,
						time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
					}
				])
			} catch (err) {
				console.error('❌ Failed to parse personal socket message:', err)
			}
		})

		subscriptionRef.current = subscription

		// Cleanup when component unmount or stomp disconnect
		return () => {
			if (subscriptionRef.current) {
				console.log("🔌 Unsubscribe personal WS")
				subscriptionRef.current.unsubscribe()
				subscriptionRef.current = null
			}
		}
	}, [stompClient?.connected, user?.id])

	// Load messages when switching chat
	useEffect(() => {
		if (!activeChat || activeChat.type === 'room') {
			setMessages([])
			return
		}

		const loadMessages = async () => {
			try {
				const res = await axios.get(`http://localhost:8080/api/v1/message/user/${activeChat.id}`, {
					withCredentials: true
				})

				const data = res.data.data || []
				const formatted = data.map(msg => ({
					id: msg.id,
					text: msg.content,
					senderId: msg.senderId,
					time: msg.timestamp || new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
				}))

				setMessages(formatted)
			} catch (error) {
				console.error('Failed to load personal messages:', error)
				setMessages([])
			}
		}

		loadMessages()
	}, [activeChat?.id])

	const handleSendMessage = async (content) => {
		const trimmedMessage = content?.trim()
		if (!trimmedMessage || !activeChat || !user || !stompClient?.connected) return

		try {
			const newMessage = {
				id: Date.now(),
				text: trimmedMessage,
				senderId: user.id,
				time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
			}

			setMessages(prev => [...prev, newMessage])

			stompClient.publish({
				destination: '/app/user',
				body: JSON.stringify({
					content: trimmedMessage,
					senderId: user.id,
					receiverId: activeChat.id
				})
			})
		} catch (error) {
			console.error('Failed to send message:', error)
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
