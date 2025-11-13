import React from 'react'

const MessageBubble = ({
    message = '',
    isSender = false,
    time = '12:45',
    isRead = false,
}) => {
    const containerAlignClass = isSender ? 'justify-end' : 'justify-start'
    const bubbleBgClass = isSender ? 'bg-[#d9fdd3]' : 'bg-white'
    const senderTailClass = 'w-0 h-0 border-t-[10px] border-t-transparent border-l-[10px] border-l-[#d9fdd3] border-b-[10px] border-b-transparent ml-[-4px]'
    const receiverTailClass = 'w-0 h-0 border-t-[10px] border-t-transparent border-r-[10px] border-r-white border-b-[10px] border-b-transparent mr-[-4px]'

    return (
        <div className={`flex ${containerAlignClass} w-full`}>
            <div
                className={`flex items-end max-w-[78%] ${isSender ? 'ml-auto pr-1' : 'mr-auto pl-1'}`}
            >
                {!isSender && <span className={receiverTailClass} />}
                <div className={`${bubbleBgClass} text-gray-900 px-3 py-2.5 rounded-lg shadow-sm`}>
                    <p className="text-[15px] leading-5">{message}</p>
                    <div className="flex items-center justify-end gap-1 mt-1 opacity-60">
                        <span className="text-[10px]">{time}</span>
                        {isSender && (
                            <span className={`text-[12px] ${isRead ? 'text-[#34b7f1]' : 'text-gray-400'}`}>✓✓</span>
                        )}
                    </div>
                </div>
                {isSender && <span className={senderTailClass} />}
            </div>
        </div>
    )
}

export default MessageBubble
