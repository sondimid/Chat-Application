import { useEffect, useRef, useState } from 'react'
import axios from 'axios'
import { Client } from '@stomp/stompjs'
import ChatArea from '../../components/ChatArea'

const GroupChat = ({ user, activeChat, stompClient, onSelectChat }) => {
	const [messages, setMessages] = useState([])
	const messagesRef = useRef([])
	const roomSubscriptionRef = useRef(null)
	const currentRoomIdRef = useRef(null)
	const pendingMessagesRef = useRef(new Set()) // Track pending messages

	useEffect(() => {
		messagesRef.current = messages
	}, [messages])

	// Load messages khi chọn room
	useEffect(() => {
		if (!activeChat || activeChat.type !== 'room') {
			setMessages([])
			return
		}
		// Hủy subscription cũ trước khi tạo mới
		if (roomSubscriptionRef.current) {
			roomSubscriptionRef.current.unsubscribe();
			roomSubscriptionRef.current = null;
		}

		const loadMessages = async () => {
			try {
				const messagesResponse = await axios.get(
					`http://localhost:8080/api/v1/room/message/${activeChat.id}`,
					{ withCredentials: true }
				)

				const responseData = messagesResponse.data.data || {}
				const messagesData = Array.isArray(responseData) ? responseData : (responseData.messages || [])

				const formattedMessages = Array.isArray(messagesData) ? messagesData.map(msg => ({
					id: msg.id,
					text: msg.content,
					senderId: msg.senderId,
					time: msg.timestamp || new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }),
					senderName: msg.senderName || msg.sender?.fullName || msg.sender?.username,
					senderAvatar: msg.senderAvatar || msg.sender?.avatarUrl || msg.sender?.avatar
				})) : []

				setMessages(formattedMessages)
			} catch (error) {
				console.error('Failed to load group messages:', error)
				setMessages([])
			}
		}

		loadMessages()
	}, [activeChat?.id])

	// Subscribe to room messages
	useEffect(() => {
		if (!stompClient || !stompClient.connected) return;
		if (!activeChat || activeChat.type !== 'room') return;

		const roomId = activeChat.id;

		// Nếu đã subscribe đúng room, không làm lại
		if (roomSubscriptionRef.current && currentRoomIdRef.current === roomId) {
			console.log("✅ Already subscribed room:", roomId);
			return;
		}

		// Hủy sub room cũ
		// if (roomSubscriptionRef.current && currentRoomIdRef.current !== roomId) {
		// 	console.log("🔌 Unsub old:", currentRoomIdRef.current);
		// 	roomSubscriptionRef.current.unsubscribe();
		// 	roomSubscriptionRef.current = null;
		// }

		console.log("📨 Subscribing room:", roomId);
		roomSubscriptionRef.current = stompClient.subscribe(`/topic/${roomId}`, frame => {
			const msg = JSON.parse(frame.body);

			setMessages(prev => {
				const newMessage = {
					id: msg.id || Date.now(),
					text: msg.content,
					senderId: msg.senderId,
					senderName: msg.senderName,
					senderAvatar: msg.senderAvatar,
					time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
				};
				const updated = [...prev, newMessage];
				messagesRef.current = updated;
				return updated;
			});

			// Remove from pending if it was sent by current user
			if (msg.senderId === user?.id && msg.tempId) {
				pendingMessagesRef.current.delete(msg.tempId);
			}
		});

		currentRoomIdRef.current = roomId;

		return () => {
			if (roomSubscriptionRef.current) {
				roomSubscriptionRef.current.unsubscribe();
				roomSubscriptionRef.current = null;
				
			}
		};
	}, [stompClient?.connected, activeChat?.id, user?.id]);

	const handleSendMessage = async (content) => {
		const trimmedMessage = content?.trim()
		if (!trimmedMessage || !activeChat || !user || !stompClient?.connected) {
			return
		}

		try {

			// KHÔNG thêm vào local state ngay lập tức
			// Chỉ gửi qua WebSocket và đợi nhận lại
			stompClient.publish({
				destination: '/app/room',
				body: JSON.stringify({
					content: trimmedMessage,
					senderId: user.id,
					roomId: activeChat.id,
					senderName: user.fullName || user.username,
					senderAvatar: user.avatarUrl || user.avatar,
				})
			})

			console.log("✉️ Message sent, waiting for server response...");
		} catch (error) {
			console.error('Failed to send message:', error)
			// Nếu lỗi, có thể thêm thông báo cho user
		}
	}

	return (
		<ChatArea
			messages={messages}
			currentUser={user}
			receiver={activeChat}
			onSendMessage={handleSendMessage}
			isGroupChat={true}
		/>
	)
}

export default GroupChat