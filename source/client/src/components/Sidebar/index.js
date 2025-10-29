import React from 'react'
import Img1 from '../../assets/img1.jpg'

const Sidebar = ({ user, conversations = [], onSelectChat }) => {
    return (
        <div className="w-[280px] h-screen bg-[#1A1F37] text-white">
            <div className="p-6">
                <div className="flex items-center justify-between mb-8">
                    <h1 className="text-xl font-bold">Messages</h1>
                    <button className="w-8 h-8 rounded-full bg-blue-500/10 flex items-center justify-center">
                        <span className="text-blue-400">+</span>
                    </button>
                </div>

                {/* Search box */}
                <div className="relative mb-6">
                    <input
                        type="text"
                        placeholder="Search messages"
                        className="w-full bg-white/10 text-white placeholder-white/50 rounded-xl px-4 py-2 outline-none"
                    />
                </div>

                {/* Conversations list */}
                <div className="space-y-4">
                    {conversations.map((chat, idx) => (
                        <div key={idx} className="flex items-center space-x-3 p-3 rounded-xl hover:bg-white/5 cursor-pointer">
                            <div className="relative">
                                <img src={chat.avatar || Img1} className="w-12 h-12 rounded-full" alt="" />
                                <div className="absolute -right-0 -bottom-0 w-3 h-3 bg-green-500 rounded-full border-2 border-[#1A1F37]"></div>
                            </div>
                            <div className="flex-1">
                                <div className="flex justify-between">
                                    <p className="font-medium">{chat.name}</p>
                                    <span className="text-xs text-gray-400">12:45</span>
                                </div>
                                <p className="text-sm text-gray-400 truncate">{chat.lastMessage}</p>
                            </div>
                        </div>
                    ))}
                </div>
            </div>
        </div>
    )
}

export default Sidebar
