import React from 'react'
import Img1 from '../../assets/img1.jpg'

const MessageBubble = ({
    message = '',
    isSender = false,
    time = '12:45',
    isRead = false,
    isGroupChat = false,
    senderName = '',
    senderAvatar = null,
}) => {
    const containerAlignClass = isSender ? 'justify-end' : 'justify-start'
    const bubbleBgClass = isSender ? 'bg-[#d9fdd3]' : 'bg-white'
    const senderTailClass = 'w-0 h-0 border-t-[10px] border-t-transparent border-r-[10px] border-r-[#d9fdd3] border-b-[10px] border-b-transparent mr-[-4px]'
    const receiverTailClass = 'w-0 h-0 border-t-[10px] border-t-transparent border-l-[10px] border-l-white border-b-[10px] border-b-transparent ml-[-4px]'

    return (
        <div className={`flex ${containerAlignClass} w-full ${!isSender && isGroupChat ? 'items-start' : 'items-end'}`}>
            {/* Hiển thị avatar cho group chat khi không phải người gửi */}
            {!isSender && isGroupChat && (
                <div className="flex-shrink-0 mr-2 mb-1">
                    <img
                        src={senderAvatar || Img1}
                        className="w-8 h-8 rounded-full"
                        alt={senderName}
                    />
                </div>
            )}
            <div
                className={`flex flex-col max-w-[78%] ${isSender ? 'ml-auto pr-1' : 'mr-auto pl-1'}`}
            >
                {/* Hiển thị tên người gửi trong group chat khi không phải người gửi */}
                {!isSender && isGroupChat && senderName && (
                    <span className="text-xs text-gray-600 mb-1 px-1 font-medium">
                        {senderName}
                    </span>
                )}
                <div className={`flex items-end ${isSender ? 'flex-row-reverse' : 'flex-row'}`}>
                    {!isSender && <span className="tail-left" />}

                    <div className={`${bubbleBgClass} text-gray-900 px-3 py-2.5 rounded-lg shadow-sm`}>
                        <p className="text-[15px] leading-5">{message}</p>
                        <div className="flex items-center justify-end gap-1 mt-1 opacity-60">
                            <span className="text-[10px]">{time}</span>
                            {isSender && (
                                <span className={`text-[12px] ${isRead ? 'text-[#34b7f1]' : 'text-gray-400'}`}>✓✓</span>
                            )}
                        </div>
                    </div>

                    {isSender && <span className="tail-right" />}
                </div>


            </div>
        </div>
    )
}

export default MessageBubble
