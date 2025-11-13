import { useEffect, useRef, useState } from 'react'
import axios from 'axios'
import { Client } from '@stomp/stompjs'
import SockJS from 'sockjs-client'
import Sidebar from '../../components/Sidebar'
import ChatArea from '../../components/ChatArea'

const Dashboard = () => {
	const [user, setUser] = useState(null)
	const [conversations, setConversations] = useState([])
	const [messages, setMessages] = useState([])
	const [stompClient, setStompClient] = useState(null)
	const messageRef = useRef(null)
	const [activeChat, setActiveChat] = useState(null)
	const [users, setUsers] = useState([])

	// Connect STOMP WebSocket and subscribe to messages
	useEffect(() => {
		if (!user?.id) return

		const client = new Client({
			webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
			withCredentials: true,
			reconnectDelay: 5000,
			onConnect: () => {
				console.log('✅ STOMP connected')

				client.subscribe(`/user/queue/messages`, (messageFrame) => {
					try {
						const receivedMsg = JSON.parse(messageFrame.body)
						setMessages(prev => [
							...prev,
							{
								id: receivedMsg.id || Date.now(),
								text: receivedMsg.content,
								senderId: receivedMsg.senderId,
								time: new Date().toLocaleTimeString([], {
									hour: '2-digit',
									minute: '2-digit'
								})
							}
						])
					} catch (err) {
						console.error('❌ Failed to parse message:', err)
					}
				})
			},
			onDisconnect: () => {
				console.log('⚠️ STOMP disconnected')
			},
			onStompError: (error) => {
				console.error('❌ STOMP error:', error)
			}
		})

		client.activate()
		setStompClient(client)

		return () => {
			if (client.active) {
				client.deactivate()
			}
		}
	}, [user?.id])



	useEffect(() => {
		messageRef?.current?.scrollIntoView({ behavior: 'smooth' })
	}, [messages])

	// Fetch current user on mount
	useEffect(() => {
		const fetchUser = async () => {
			try {
				const response = await axios.get(`http://localhost:8080/api/v1/user`, { withCredentials: true })
				setUser(response.data.data)
			} catch (error) {
				console.error('Failed to fetch user:', error)
			}
		}
		fetchUser()
	}, [])

	// Fetch all users for search
	useEffect(() => {
		const fetchUsers = async () => {
			try {
				const response = await axios.get(`http://localhost:8080/api/v1/user`, { withCredentials: true })
				setUsers(response.data)
			} catch (error) {
				console.error('Failed to fetch users:', error)
			}
		}
		fetchUsers()
	}, [])

	const handleSelectChat = async (id) => {
		try {
			// API 1: Get user info by ID
			const userResponse = await axios.get(
				`http://localhost:8080/api/v1/user/${id}`,
				{ withCredentials: true }
			)

			const selectedUser = userResponse.data.data
			setActiveChat(selectedUser)

			const messagesResponse = await axios.get(
				`http://localhost:8080/api/v1/message/user/${id}`,
				{ withCredentials: true }
			)

			const messagesData = messagesResponse.data.data || []
			const formattedMessages = Array.isArray(messagesData) ? messagesData.map(msg => ({
				id: msg.id,
				text: msg.content,
				senderId: msg.senderId,
				time: msg.timestamp || new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
			})) : []

			setMessages(formattedMessages)
		} catch (error) {
			console.error('Failed to fetch chat data:', error)
			setActiveChat(null)
			setMessages([])
		}
	}

	const handleSendMessage = async (content) => {
		const trimmedMessage = content?.trim()
		if (!trimmedMessage || !activeChat || !user) return
		console.log('Sending message via WS:', trimmedMessage)

		try {
			const newMessage = {
				id: Date.now(),
				text: trimmedMessage,
				senderId: user.id,
				time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
			}

			// Add to local messages immediately
			setMessages(prev => [...prev, newMessage])

			// Send message via WebSocket
			if (stompClient && stompClient.connected) {
				stompClient.publish({
					destination: '/app/user',
					body: JSON.stringify({
						content: trimmedMessage,
						senderId: user.id,
						receiverId: activeChat.id
					})
				})
			}
		} catch (error) {
			console.error('Failed to send message:', error)
		}
	}


	return (
		<div className="flex h-screen bg-[#f0f2f5]">
			<Sidebar
				user={user}
				conversations={conversations}
				onSelectChat={handleSelectChat}
				activeChat={activeChat}
			/>
			<ChatArea
				messages={messages}
				currentUser={user}
				receiver={activeChat}
				onSendMessage={handleSendMessage}
			/>
		</div>
	)
}

export default Dashboard