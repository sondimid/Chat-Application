import React from 'react'
import Img1 from '../../assets/img1.jpg'

const ChatHeader = ({ contact }) => {
    const name = contact?.fullName || contact?.username || 'Select a chat'
    const avatar = contact?.avatar || Img1

    return (
        <div className="w-full bg-white px-6 py-4 flex items-center justify-between border-b border-gray-200">
            <div className="flex items-center space-x-4">
                <img src={avatar} alt="avatar" className="w-12 h-12 rounded-full object-cover" />
                <div>
                    <div className="font-semibold text-gray-800">{name}</div>
                    <div className="text-xs text-gray-500">{contact ? (contact?.online ? 'Online' : 'Last seen recently') : ''}</div>
                </div>
            </div>

            <div className="flex items-center space-x-3 text-gray-600">
                <button className="p-2 hover:bg-gray-100 rounded-md">🔍</button>
                <button className="p-2 hover:bg-gray-100 rounded-md">📞</button>
                <button className="p-2 hover:bg-gray-100 rounded-md">📹</button>
                <button className="p-2 hover:bg-gray-100 rounded-md">⋯</button>
            </div>
        </div>
    )
}

export default ChatHeader
