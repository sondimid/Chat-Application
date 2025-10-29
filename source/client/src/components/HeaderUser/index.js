import React from 'react'
import Img1 from '../../assets/img1.jpg'

const HeaderUser = ({ user, onClick }) => {
    const avatarSrc = user?.avatar || user?.photo || Img1
    const displayName = user?.fullName || user?.username || 'User'

    return (
        // compact fixed card at top-right, limited width so it doesn't fill the screen
        <div
            className="fixed top-4 right-6 z-50 flex items-center space-x-4 bg-white/95 backdrop-blur-md px-4 py-2 rounded-full shadow-lg border border-gray-100 max-w-[420px]"
            onClick={onClick}
            role="button"
            aria-label="User menu"
        >
            {/* Left: small app logo + title (kept inside the card, won't stretch) */}
            <div className="flex items-center space-x-3">
                <div className="w-10 h-10 rounded-lg overflow-hidden bg-primary flex items-center justify-center text-white font-bold text-lg">
                    A
                </div>
                <div className="hidden sm:flex flex-col">
                    <span className="text-sm font-semibold">App Messenger</span>
                    <span className="text-xs text-gray-500">Kết nối mọi người</span>
                </div>
            </div>

            {/* Right: user card */}
            <div className="ml-4 flex items-center space-x-3">
                <div className="text-right hidden sm:flex flex-col">
                    <span className="text-sm font-semibold">{displayName}</span>
                    <span className="text-xs text-gray-500">Online</span>
                </div>
                <img src={avatarSrc} alt="avatar" className="w-14 h-14 rounded-full object-cover border-2 border-primary shadow-sm" />
            </div>
        </div>
    )
}

export default HeaderUser
