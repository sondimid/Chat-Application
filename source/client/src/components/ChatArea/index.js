import React, { useRef, useEffect } from 'react'
import Img1 from '../../assets/img1.jpg'
import Wallpaper from '../../assets/HD-wallpaper-whatsapp-l-background-doodle-pattern-patterns.jpg'
import MessageInput from '../MessageInput'
import ChatHeader from '../ChatHeader'
import MessageBubble from '../MessageBubble'

const ChatArea = ({ messages, currentUser, receiver, onSendMessage, onOpenSidebar, isGroupChat = false }) => {
    const messagesEndRef = useRef(null)

    const scrollToBottom = () => {
        messagesEndRef.current?.scrollIntoView({ behavior: "auto" })
    }

    useEffect(() => {
        scrollToBottom()
    }, [messages])

    return (
        <div className="flex-1 flex flex-col h-screen bg-gradient-to-b from-gray-50 to-gray-100">
            {/* Mobile menu button - always visible on mobile */}
            <div className="md:hidden px-2 py-2">
                <button
                    onClick={onOpenSidebar}
                    className="px-3 py-2 rounded-md bg-white text-gray-700 border border-gray-200 shadow-sm"
                >
                    ☰ Chats
                </button>
            </div>
            {/* Show ChatHeader only when receiver/activeChat is selected */}
            {receiver ? (
                <>
                    <ChatHeader receiver={receiver} />
                    <div
                        className="flex-1 overflow-y-auto px-2 sm:px-4 md:px-8 lg:px-[10%] py-6 bg-white/90 backdrop-blur-sm
                                  scrollbar-thin scrollbar-thumb-gray-300 scrollbar-track-transparent
                                  transition-all duration-300 ease-in-out"
                        style={{
                            backgroundImage: `url(${Wallpaper})`,
                            backgroundRepeat: 'repeat',
                            backgroundSize: 'auto',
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
                            {messages?.map((msg, idx) => {
                                const isSender = msg.senderId === currentUser?.id
                                return (
                                    <div
                                        key={idx}
                                        className={`animate-slideIn ${idx % 2 === 0 ? 'animate-slideInLeft' : 'animate-slideInRight'}`}
                                    >
                                        <MessageBubble
                                            message={msg.text}
                                            time={msg.time || "12:45"}
                                            isSender={isSender}
                                            isGroupChat={isGroupChat}
                                            senderName={isGroupChat && !isSender ? (msg.senderName || 'Unknown') : ''}
                                            senderAvatar={isGroupChat && !isSender ? (msg.senderAvatar || null) : null}
                                        />
                                    </div>
                                )
                            })}
                            <div ref={messagesEndRef} />
                        </div>
                    </div>
                    {/* Pass onSendMessage function to MessageInput */}
                    <MessageInput onSendMessage={onSendMessage} />
                </>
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
        </div>
    )
}

export default ChatArea
