import React, { useState, useEffect } from 'react'
import axios from 'axios'
import Img1 from '../../assets/img1.jpg'

const Sidebar = ({ user, conversations = [], onSelectChat, activeChat }) => {
    const [searchQuery, setSearchQuery] = useState('')
    const [searchResults, setSearchResults] = useState([])
    const [activeTab, setActiveTab] = useState('chats')
    const [page, setPage] = useState(0)
    const [size] = useState(10)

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

    // Update search function with correct params
    useEffect(() => {
        const searchUsers = async () => {
            if (searchQuery.trim()) {
                try {
                    const response = await axios.get(`http://localhost:8080/api/v1/user/find-user`, {
                        params: {
                            username: searchQuery
                        },
                        withCredentials: true
                    });
                    if (response.data.status === 'SUCCESS') {
                        setSearchResults(response.data.data);
                    }
                } catch (error) {
                    console.error('Search failed:', error);
                }
            } else {
                setSearchResults([]);
            }
        };

        const timeoutId = setTimeout(searchUsers, 200);
        return () => clearTimeout(timeoutId);
    }, [searchQuery]);

    return (
        <div className="flex h-screen">
            {/* Left Sidebar - Icons */}
            <div className="w-[72px] bg-gray-50 border-r border-gray-200 py-4 flex flex-col items-center">
                <div className="mb-6">
                    <img
                        src={user?.avatar || Img1}
                        className="w-12 h-12 rounded-full border-2 border-white shadow-lg"
                        alt="profile"
                    />
                </div>

                <div className="space-y-4">
                    <SidebarIcon
                        icon={<svg className="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 10h.01M12 10h.01M16 10h.01M9 16H5a2 2 0 01-2-2V6a2 2 0 012-2h14a2 2 0 012 2v8a2 2 0 01-2 2h-4l-4 4z" />
                        </svg>}
                        isActive={activeTab === 'chats'}
                        badge="3"
                        onClick={() => setActiveTab('chats')}
                    />
                    {/* Add Phone Call Icon */}
                    <SidebarIcon
                        icon={<svg className="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2}
                                d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z" />
                        </svg>}
                        isActive={activeTab === 'calls'}
                        badge="3"
                        onClick={() => setActiveTab('calls')}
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
                            placeholder="Search users..."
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
                    {searchQuery ? (
                        searchResults.map((user) => (
                            <div
                                key={user.id}
                                onClick={() => onSelectChat(user)}
                                className="flex items-center p-3 cursor-pointer hover:bg-gray-50"
                            >
                                <div className="relative">
                                    <img
                                        src={user.avatarUrl || Img1}
                                        className="w-10 h-10 rounded-full"
                                        alt=""
                                    />
                                </div>
                                <div className="ml-3 flex flex-col">
                                    <span className="font-medium text-gray-900 text-sm">
                                        {user.username}
                                    </span>
                                    <span className="text-xs text-gray-500">
                                        {user.roles?.[0]?.name || 'USER'}
                                    </span>
                                </div>
                            </div>
                        ))
                    ) : (
                        conversations.map((chat, idx) => (
                            <div
                                key={idx}
                                onClick={() => onSelectChat(chat)}
                                className={`flex items-center p-3 cursor-pointer
                                      hover:bg-gray-50 transition-colors duration-150
                                      ${activeChat?.id === chat.id ? 'bg-blue-50' : ''}`}
                            >
                                <div className="relative">
                                    <img src={chat.avatar || Img1} className="w-10 h-10 rounded-full" alt="" />
                                    <div className={`absolute -bottom-0.5 -right-0.5 w-3.5 h-3.5 
                                              border-2 border-white rounded-full
                                              ${chat.online ? 'bg-green-500' : 'bg-gray-300'}`} />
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
