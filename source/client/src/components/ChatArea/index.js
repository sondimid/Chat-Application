import React from 'react'
import Img1 from '../../assets/img1.jpg'

const ChatArea = ({ messages, currentUser, receiver, onSendMessage }) => {
    const [newMessage, setNewMessage] = React.useState('')

    return (
        <div className="flex-1 flex flex-col bg-white">
            {/* Header */}
            <div className="flex items-center justify-between p-4 border-b">
                <div className="flex items-center space-x-3">
                    <div className="relative">
                        <img src={receiver?.avatar || Img1} className="w-12 h-12 rounded-full" alt="" />
                        <div className="absolute -right-0 -bottom-0 w-3 h-3 bg-green-500 rounded-full border-2 border-white"></div>
                    </div>
                    <div>
                        <h3 className="font-semibold">{receiver?.fullName || 'Select a chat'}</h3>
                        <p className="text-sm text-gray-500">Active now</p>
                    </div>
                </div>
                <div className="flex items-center space-x-4">
                    <button className="p-2 hover:bg-gray-100 rounded-full">
                        <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" className="text-gray-600">
                            <path d="M12 5v14M5 12h14" strokeWidth="2" strokeLinecap="round" />
                        </svg>
                    </button>
                </div>
            </div>

            {/* Messages */}
            <div className="flex-1 overflow-y-auto p-4 space-y-4">
                {messages?.map((msg, idx) => (
                    <div key={idx} className={`flex ${msg.user?.id === currentUser?.id ? 'justify-end' : 'justify-start'}`}>
                        <div className={`max-w-[70%] p-3 rounded-2xl ${msg.user?.id === currentUser?.id
                                ? 'bg-blue-500 text-white rounded-br-none'
                                : 'bg-gray-100 rounded-bl-none'
                            }`}>
                            <p className="text-sm">{msg.message}</p>
                            <p className="text-[10px] mt-1 opacity-70">12:45 PM</p>
                        </div>
                    </div>
                ))}
            </div>

            {/* Input */}
            <div className="p-4 border-t">
                <div className="flex items-center space-x-2 bg-gray-100 rounded-full px-4 py-2">
                    <input
                        type="text"
                        value={newMessage}
                        onChange={(e) => setNewMessage(e.target.value)}
                        placeholder="Type your message..."
                        className="flex-1 bg-transparent outline-none"
                    />
                    <button
                        onClick={() => {
                            if (newMessage.trim()) {
                                onSendMessage(newMessage);
                                setNewMessage('');
                            }
                        }}
                        className="text-blue-500 hover:text-blue-600"
                    >
                        Send
                    </button>
                </div>
            </div>
        </div>
    )
}

export default ChatArea
