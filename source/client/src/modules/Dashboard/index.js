import { useEffect, useRef, useState } from 'react'
import axios from 'axios'
import { io } from 'socket.io-client'
import Sidebar from '../../components/Sidebar'
import ChatArea from '../../components/ChatArea'

const Dashboard = () => {
	const [user, setUser] = useState(null)
	const [conversations, setConversations] = useState([])
	const [messages, setMessages] = useState({})
	const [message, setMessage] = useState('')
	const [users, setUsers] = useState([])
	const [socket, setSocket] = useState(null)
	const messageRef = useRef(null)
	const [activeChatId, setActiveChatId] = useState(null)

	// useEffect(() => {
	// 	setSocket(io('http://localhost:8080'))
	// }, [])

	useEffect(() => {
		socket?.emit('addUser', user?.id);
		socket?.on('getUsers', users => {
			console.log('activeUsers :>> ', users);
		})
		socket?.on('getMessage', data => {
			setMessages(prev => ({
				...prev,
				messages: [...prev.messages, { user: data.user, message: data.message }]
			}))
		})
	}, [socket])

	useEffect(() => {
		messageRef?.current?.scrollIntoView({ behavior: 'smooth' })
	}, [messages?.messages])

	// useEffect(() => {
	// 	const fetchConversations = async () => {
	// 		try {
	// 			const loggedInUser = JSON.parse(localStorage.getItem('user:detail'))
	// 			const response = await axios.get(`http://localhost:8080/api/conversations/${loggedInUser?.id}`)
	// 			setConversations(response.data)
	// 		} catch (error) {
	// 			console.error('Failed to fetch conversations:', error)
	// 		}
	// 	}
	// 	fetchConversations()
	// }, [])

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



	const fetchMessages = async (conversationId, receiver) => {
		// try {
		// 	const response = await axios.get(
		// 		`http://localhost:8080/api/message/${conversationId}`, {
		// 		params: {
		// 			senderId: user?.id,
		// 			receiverId: receiver?.receiverId
		// 		}
		// 	}
		// 	)
		// 	setMessages({ messages: response.data, receiver, conversationId })
		// } catch (error) {
		// 	console.error('Failed to fetch messages:', error)
		// }
	}

	const sendMessage = async () => {
		// try {
		// 	setMessage('')
		// 	socket?.emit('sendMessage', {
		// 		senderId: user?.id,
		// 		receiverId: messages?.receiver?.receiverId,
		// 		message,
		// 		conversationId: messages?.conversationId
		// 	})

		// 	await axios.post('http://localhost:8080/api/message', {
		// 		conversationId: messages?.conversationId,
		// 		senderId: user?.id,
		// 		message,
		// 		receiverId: messages?.receiver?.receiverId
		// 	})
		// } catch (error) {
		// 	console.error('Failed to send message:', error)
		// }
	}

	return (
		<div className="flex h-screen bg-[#f0f2f5]">
			<Sidebar
				user={user}
				conversations={conversations}
				onSelectChat={(chat) => fetchMessages(chat.conversationId, chat.user)}
			/>
			<ChatArea
				messages={messages?.messages}
				currentUser={user}
				receiver={messages?.receiver}
				onSendMessage={sendMessage}
			/>
		</div>
	)
}

export default Dashboard