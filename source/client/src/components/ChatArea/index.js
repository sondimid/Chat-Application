import React, { useRef, useEffect } from 'react'
import Img1 from '../../assets/img1.jpg'
import Wallpaper from '../../assets/tutorialsdev.png'
import MessageInput from '../MessageInput'
import ChatHeader from '../ChatHeader'
import MessageBubble from '../MessageBubble'

const ChatArea = ({ messages, currentUser, receiver, onSendMessage }) => {
    const messagesEndRef = useRef(null)

    const scrollToBottom = () => {
        messagesEndRef.current?.scrollIntoView({ behavior: "smooth" })
    }

    useEffect(() => {
        scrollToBottom()
    }, [messages])

    return (
        <div className="flex-1 flex flex-col h-screen bg-gradient-to-b from-gray-50 to-gray-100">
            <ChatHeader receiver={receiver} />
            <div
                className="flex-1 overflow-y-auto px-[10%] py-6 bg-white/90 backdrop-blur-sm
                          scrollbar-thin scrollbar-thumb-gray-300 scrollbar-track-transparent
                          transition-all duration-300 ease-in-out"
                style={{
                    backgroundImage: `linear-gradient(rgba(255,255,255,0.9), rgba(255,255,255,0.9)), url(${Wallpaper})`,
                    backgroundSize: 'cover',
                    backgroundPosition: 'center',
                }}
            >
                <div className="space-y-6 animate-fadeIn">
                    {!messages?.length && (
                        <div className="flex flex-col items-center justify-center h-full text-gray-400">
                            <svg className="w-20 h-20 mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z" />
                            </svg>
                            <p className="text-lg font-medium">No messages yet</p>
                            <p className="text-sm">Start the conversation!</p>
                        </div>
                    )}
                    {messages?.map((msg, idx) => (
                        <div
                            key={idx}
                            className={`animate-slideIn ${idx % 2 === 0 ? 'animate-slideInLeft' : 'animate-slideInRight'}`}
                        >
                            <MessageBubble
                                message={msg.message}
                                time={msg.time || "12:45"}
                                isSender={msg.user?.id === currentUser?.id}
                            />
                        </div>
                    ))}
                    <div ref={messagesEndRef} />
                </div>
            </div>
            <MessageInput onSendMessage={onSendMessage} />
        </div>
    )
}

export default ChatArea
