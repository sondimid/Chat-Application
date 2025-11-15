import { useEffect, useRef, useState } from 'react'
import axios from 'axios'
import { Client } from '@stomp/stompjs'
import SockJS from 'sockjs-client'
import Sidebar from '../../components/Sidebar'
import CreateGroupModal from '../../components/CreateGroupModal'
import PersonalChat from '../PersonalChat'
import GroupChat from '../GroupChat'

const Dashboard = () => {
	const [user, setUser] = useState(null)
	const [conversations, setConversations] = useState([])
	const [stompClient, setStompClient] = useState(null)
	const [activeChat, setActiveChat] = useState(null)
	const [users, setUsers] = useState([])
	const [isCreateGroupModalOpen, setIsCreateGroupModalOpen] = useState(false)
	const activeChatRef = useRef(null)

	// Connect STOMP WebSocket and subscribe to messages
	useEffect(() => {
		if (!user?.id) return

		const client = new Client({
			webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
			withCredentials: true,
			reconnectDelay: 5000,
			onConnect: () => {
				console.log('✅ STOMP connected')

				// PersonalChat sẽ tự subscribe riêng
				// Không cần subscribe ở đây nữa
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

	// Cập nhật activeChatRef mỗi khi thay đổi
	useEffect(() => {
		activeChatRef.current = activeChat
	}, [activeChat])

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

	const handleSelectChat = async (chatInfo) => {
		const id = typeof chatInfo === 'object' ? chatInfo.id : chatInfo
		const type = typeof chatInfo === 'object' ? chatInfo.type : 'user'

		try {
			if (type === 'room') {
				// Get room info
				const messagesResponse = await axios.get(
					`http://localhost:8080/api/v1/room/message/${id}`,
					{ withCredentials: true }
				)

				const responseData = messagesResponse.data.data || {}

				// Set activeChat - GroupChat sẽ tự load messages
				setActiveChat({
					id: responseData.id || id,
					name: responseData.name || responseData.roomName,
					roomName: responseData.name || responseData.roomName,
					type: 'room'
				})
			} else {
				// Handle user chat (personal)
				const userResponse = await axios.get(
					`http://localhost:8080/api/v1/user/${id}`,
					{ withCredentials: true }
				)

				const selectedUser = userResponse.data.data
				// Set activeChat - PersonalChat sẽ tự load messages
				setActiveChat(selectedUser)
			}
		} catch (error) {
			console.error('Failed to fetch chat data:', error)
			setActiveChat(null)
		}
	}

	const handleCreateGroup = () => {
		setIsCreateGroupModalOpen(true)
	}

	const handleCreateGroupSubmit = async (groupData) => {
		try {
			// Gọi API tạo nhóm
			const response = await axios.post(
				'http://localhost:8080/api/v1/room',
				{
					name: groupData.name,
					userIds: groupData.members
				},
				{ withCredentials: true }
			)

			if (response.data.status === 'SUCCESS') {
				console.log('Group created successfully:', response.data)
				setIsCreateGroupModalOpen(false)
				// TODO: Refresh conversations list hoặc thêm nhóm mới vào danh sách
				alert('Group created successfully!')
			}
		} catch (error) {
			console.error('Failed to create group:', error)
			alert(error.response?.data?.message || 'Failed to create group')
		}
	}

	return (
		<div className="flex h-screen bg-[#f0f2f5]">
			<Sidebar
				user={user}
				conversations={conversations}
				onSelectChat={handleSelectChat}
				activeChat={activeChat}
				onCreateGroup={handleCreateGroup}
			/>
			{activeChat?.type === 'room' ? (
				<GroupChat
					user={user}
					activeChat={activeChat}
					stompClient={stompClient}
					onSelectChat={handleSelectChat}
				/>
			) : activeChat ? (
				<PersonalChat
					user={user}
					activeChat={activeChat}
					stompClient={stompClient}
					onSelectChat={handleSelectChat}
				/>
			) : (
				<div className="flex-1 flex items-center justify-center text-gray-500">
					<div className="text-center">
						<svg className="w-20 h-20 mx-auto mb-4 text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
							<path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z" />
						</svg>
						<p className="text-lg font-medium">Select a chat to start messaging</p>
					</div>
				</div>
			)}
			<CreateGroupModal
				isOpen={isCreateGroupModalOpen}
				onClose={() => setIsCreateGroupModalOpen(false)}
				onCreateGroup={handleCreateGroupSubmit}
			/>
		</div>
	)
}

export default Dashboard