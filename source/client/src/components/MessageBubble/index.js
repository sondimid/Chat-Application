import React from 'react'

const MessageBubble = ({
    message = '',
    isSender = false,
    time = '12:45',
    isRead = false,
}) => {
    const containerAlignClass = isSender ? 'justify-end' : 'justify-start'
    const bubbleBgClass = isSender ? 'bg-[#d9fdd3]' : 'bg-white'
    const tailClass = isSender
        ? 'w-0 h-0 border-t-[10px] border-t-transparent border-l-[10px] border-l-[#d9fdd3] border-b-[10px] border-b-transparent ml-1'
        : 'w-0 h-0 border-t-[10px] border-t-transparent border-r-[10px] border-r-white border-b-[10px] border-b-transparent mr-1'

    return (
        <div className={`flex ${containerAlignClass}`}>
            <div className="flex items-end max-w-[75%]">
                {!isSender && <span className={tailClass} />}
                <div className={`${bubbleBgClass} text-gray-900 p-2.5 rounded-lg shadow-sm`}>
                    <p className="text-[15px] leading-5">{message}</p>
                    <div className="flex items-center justify-end gap-1 mt-1 opacity-60">
                        <span className="text-[10px]">{time}</span>
                        {isSender && (
                            <span className={`text-[12px] ${isRead ? 'text-[#34b7f1]' : 'text-gray-400'}`}>✓✓</span>
                        )}
                    </div>
                </div>
                {isSender && <span className={tailClass} />}
            </div>
        </div>
    )
}

export default MessageBubble
