import React, { useState, useEffect } from 'react'
import axios from 'axios'
import Img1 from '../../assets/img1.jpg'

const Sidebar = ({ user, conversations = [], onSelectChat, activeChat, onCreateGroup }) => {
    const [searchQuery, setSearchQuery] = useState('')
    const [searchResults, setSearchResults] = useState([])
    const [activeTab, setActiveTab] = useState('personal')

    const SidebarIcon = ({ icon, isActive, badge, onClick }) => (
        <div
            onClick={onClick}
            className={`relative p-3 cursor-pointer transition-all duration-200 
                      hover:bg-gray-100 rounded-lg group
                      ${isActive ? 'border-l-4 border-blue-500 bg-blue-50' : ''}`}
        >
            <div className={`w-6 h-6 flex items-center justify-center 
                           ${isActive ? 'text-blue-500' : 'text-gray-500'}`}>
                {icon}
            </div>
            {badge && (
                <div className="absolute -top-1 -right-1 w-5 h-5 bg-red-500 rounded-full
                               flex items-center justify-center text-xs text-white">
                    {badge}
                </div>
            )}
        </div>
    )

    useEffect(() => {
        const searchUsers = async () => {
            if (searchQuery.trim()) {
                try {
                    let response;

                    // Gọi API khác nhau tùy theo activeTab
                    if (activeTab === 'personal') {
                        // API tìm bạn bè (cá nhân)
                        response = await axios.get(`http://localhost:8080/api/v1/message/keyword/paging`, {
                            params: { keyword: searchQuery },
                            withCredentials: true
                        })
                    } else if (activeTab === 'room') {
                        // API tìm nhóm
                        response = await axios.get(`http://localhost:8080/api/v1/room/${searchQuery}`, {
                            withCredentials: true
                        })
                    }

                    if (response) {
                        // Safely extract content array
                        const content = response.data?.data?.content || response.data?.data || response.data
                        if (Array.isArray(content)) {
                            setSearchResults(content)
                        } else {
                            setSearchResults([])
                        }
                    }
                } catch (error) {
                    console.error('Search failed:', error)
                    setSearchResults([])
                }
            } else {
                setSearchResults([])
            }
        }

        const timeoutId = setTimeout(searchUsers, 200)
        return () => clearTimeout(timeoutId)
    }, [searchQuery, activeTab])

    return (
        <div className="flex h-screen">
            {/* Left Sidebar - Icons */}
            <div className="w-[72px] bg-gray-50 border-r border-gray-200 py-4 flex flex-col items-center">
                <div className="mb-6 flex flex-col items-center">
                    <img
                        src={user?.avatarUrl || Img1}
                        className="w-12 h-12 rounded-full border-2 border-white shadow-lg"
                        alt="profile"
                    />
                    <p className="mt-2 text-sm font-medium text-gray-800 text-center">{user?.username}</p>
                </div>

                <div className="space-y-4">
                    {/* Chat cá nhân */}
                    <SidebarIcon
                        icon={
                            <svg className="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4z"
                                />
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M6 20c0-2.21 2.686-4 6-4s6 1.79 6 4"
                                />
                            </svg>

                        }
                        isActive={activeTab === 'personal'}
                        onClick={() => {
                            setActiveTab('personal')
                            setSearchQuery('')
                            setSearchResults([])
                        }}
                    />

                    {/* Chat nhóm */}
                    <SidebarIcon
                        icon={
                            <svg className="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M12 11a3 3 0 100-6 3 3 0 000 6z"
                                />
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M6 21v-1a4 4 0 014-4h4a4 4 0 014 4v1"
                                />
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M5 9a3 3 0 116 0 3 3 0 01-6 0z"
                                />
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M3 21v-1a4 4 0 014-4"
                                />
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M19 9a3 3 0 11-6 0 3 3 0 016 0z"
                                />
                                <path
                                    strokeLinecap="round"
                                    strokeLinejoin="round"
                                    strokeWidth={2}
                                    d="M21 21v-1a4 4 0 00-4-4"
                                />
                            </svg>

                        }
                        isActive={activeTab === 'room'}
                        onClick={() => {
                            setActiveTab('room')
                            setSearchQuery('')
                            setSearchResults([])
                        }}
                    />

                </div>

                <div className="mt-auto">
                    <SidebarIcon
                        icon={<svg className="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z" />
                            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                        </svg>}
                    />
                </div>
            </div>

            {/* Main Sidebar - Chat List */}
            <div className="w-[320px] flex flex-col border-r border-gray-200">
                {/* Search */}
                <div className="p-4">
                    <div className="relative">
                        <input
                            type="text"
                            placeholder={activeTab === 'personal' ? 'Search users...' : 'Search groups...'}
                            value={searchQuery}
                            onChange={(e) => setSearchQuery(e.target.value)}
                            className="w-full bg-gray-100 pl-10 pr-4 py-2 rounded-md text-sm
                                     border-none focus:ring-2 focus:ring-blue-500/20"
                        />
                        <svg className="w-5 h-5 text-gray-400 absolute left-3 top-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
                        </svg>
                    </div>
                </div>

                {/* Chat List - Show search results if searching, otherwise show conversations */}
                <div className="flex-1 overflow-y-auto">
                    {searchQuery && Array.isArray(searchResults) && searchResults.length > 0 ? (
                        searchResults.map((item) => {
                            // Nếu là room, hiển thị tên nhóm
                            if (activeTab === 'room') {
                                return (
                                    <div
                                        key={item.id || item.roomId}
                                        onClick={() => onSelectChat({ id: item.id || item.roomId, type: 'room' })}
                                        className="flex items-center p-3 cursor-pointer hover:bg-gray-50"
                                    >
                                        <div className="relative">
                                            <div className="w-10 h-10 rounded-full bg-blue-100 flex items-center justify-center">
                                                <svg className="w-6 h-6 text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 11a3 3 0 100-6 3 3 0 000 6z" />
                                                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 21v-1a4 4 0 014-4h4a4 4 0 014 4v1" />
                                                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M5 9a3 3 0 116 0 3 3 0 01-6 0z" />
                                                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 21v-1a4 4 0 014-4" />
                                                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 9a3 3 0 11-6 0 3 3 0 016 0z" />
                                                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21v-1a4 4 0 00-4-4" />
                                                </svg>
                                            </div>
                                        </div>
                                        <div className="ml-3 flex flex-col">
                                            <span className="font-medium text-gray-900 text-sm">
                                                {item.name || item.roomName || 'Unnamed Group'}
                                            </span>
                                            <span className="text-xs text-gray-500">
                                                {item.memberCount ? `${item.memberCount} members` : 'Group chat'}
                                            </span>
                                        </div>
                                    </div>
                                )
                            }
                            // Nếu là personal, hiển thị như cũ
                            return (
                                <div
                                    key={item.id}
                                    onClick={() => onSelectChat({ id: item.senderId, type: 'user' })}
                                    className="flex items-center p-3 cursor-pointer hover:bg-gray-50"
                                >
                                    <div className="relative">
                                        <img
                                            src={item.senderAvatar || Img1}
                                            className="w-10 h-10 rounded-full"
                                            alt=""
                                        />
                                    </div>
                                    <div className="ml-3 flex flex-col">
                                        <span className="font-medium text-gray-900 text-sm">
                                            {item.senderName}
                                        </span>
                                        <span className="text-xs text-gray-500">
                                            {item.content || 'Click to start chat'}
                                        </span>
                                    </div>
                                </div>
                            )
                        })
                    ) : searchQuery ? (
                        activeTab === 'room' ? (
                            <div className="flex flex-col items-center justify-center p-8 text-center">
                                <div className="w-16 h-16 bg-gray-100 rounded-full flex items-center justify-center mb-4">
                                    <svg className="w-8 h-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 11a3 3 0 100-6 3 3 0 000 6z" />
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 21v-1a4 4 0 014-4h4a4 4 0 014 4v1" />
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M5 9a3 3 0 116 0 3 3 0 01-6 0z" />
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 21v-1a4 4 0 014-4" />
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 9a3 3 0 11-6 0 3 3 0 016 0z" />
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21v-1a4 4 0 00-4-4" />
                                    </svg>
                                </div>
                                <p className="text-gray-500 text-sm mb-2">No groups found</p>
                                <p className="text-gray-400 text-xs mb-4">Want to create a new group?</p>
                                <button
                                    onClick={() => onCreateGroup && onCreateGroup()}
                                    className="px-4 py-2 bg-blue-500 text-white rounded-lg hover:bg-blue-600 transition-colors text-sm font-medium"
                                >
                                    Create Group
                                </button>
                            </div>
                        ) : (
                            <div className="p-4 text-center text-gray-400">No users found</div>
                        )
                    ) : (
                        conversations.map((chat, idx) => (
                            <div
                                key={idx}
                                onClick={() => onSelectChat({ id: chat.id, type: activeTab === 'room' ? 'room' : 'user' })}
                                className={`flex items-center p-3 cursor-pointer hover:bg-gray-50 transition-colors duration-150 ${activeChat?.id === chat.id ? 'bg-blue-50' : ''}`}
                            >
                                <div className="relative">
                                    <img src={chat.avatar || Img1} className="w-10 h-10 rounded-full" alt="" />
                                    <div className={`absolute -bottom-0.5 -right-0.5 w-3.5 h-3.5 border-2 border-white rounded-full ${chat.online ? 'bg-green-500' : 'bg-gray-300'}`} />
                                </div>
                                <div className="ml-3 flex-1 min-w-0">
                                    <div className="flex items-center justify-between">
                                        <span className="font-medium text-gray-900 text-sm">{chat.name}</span>
                                        <span className="text-xs text-gray-500">12:45</span>
                                    </div>
                                    <p className="text-sm text-gray-500 truncate">{chat.lastMessage || 'Start chatting'}</p>
                                </div>
                            </div>
                        ))
                    )}
                </div>
            </div>
        </div>
    )
}

export default Sidebar
