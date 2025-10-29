import React from 'react'

const MessageBubble = ({ message, isSender }) => {
    return (
        <div className={`flex ${isSender ? 'justify-end' : 'justify-start'}`}>
            <div
                className={`max-w-[70%] px-4 py-3 rounded-2xl
          ${isSender
                        ? 'bg-gradient-to-r from-blue-500 to-blue-600 text-white rounded-br-sm'
                        : 'bg-gray-100 text-gray-800 rounded-bl-sm'
                    }`}
            >
                <p className="text-sm">{message}</p>
                <span className={`text-[10px] ${isSender ? 'text-blue-100' : 'text-gray-500'}`}>
                    12:45 PM
                </span>
            </div>
        </div>
    )
}

export default MessageBubble
