import React from 'react'
import Img1 from '../../assets/img1.jpg'

const ChatHeader = ({ receiver }) => {
    const displayName = receiver?.name || receiver?.roomName || receiver?.username || receiver?.fullName || 'Select a chat'
    const isRoom = !!(receiver?.name || receiver?.roomName)
    
    return (
        <div className="h-[60px] bg-[#f0f2f5] flex items-center justify-between px-4 border-l border-[#d1d7db]">
            <div className="flex items-center">
                {isRoom ? (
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
                ) : (
                    <img src={receiver?.avatarUrl || Img1} className="w-10 h-10 rounded-full" alt="" />
                )}
                <div className="ml-4">
                    <div className="font-medium text-[#111b21]">{displayName}</div>
                    <div className="text-sm text-[#667781]">
                        {isRoom ? (receiver?.memberCount ? `${receiver.memberCount} members` : 'Group chat') : 'online'}
                    </div>
                </div>
            </div>

            <div className="flex items-center space-x-3 text-[#54656f]">
                <button className="p-2 hover:bg-[#e9edef] rounded-full">
                    <svg viewBox="0 0 24 24" width="24" height="24"><path fill="currentColor" d="M15.9 14.3H15l-.3-.3c1-1.1 1.6-2.7 1.6-4.3 0-3.7-3-6.7-6.7-6.7S3 6 3 9.7s3 6.7 6.7 6.7c1.6 0 3.2-.6 4.3-1.6l.3.3v.8l5.1 5.1 1.5-1.5-5-5.2zm-6.2 0c-2.6 0-4.6-2.1-4.6-4.6s2.1-4.6 4.6-4.6 4.6 2.1 4.6 4.6-2 4.6-4.6 4.6z"></path></svg>
                </button>
                <button className="p-2 hover:bg-[#e9edef] rounded-full">⋮</button>
            </div>
        </div>
    )
}

export default ChatHeader
