import React from 'react'
import Img1 from '../../assets/img1.jpg'

const RightSidebar = ({ users = [] }) => {
    return (
        <aside className="w-80 bg-white h-screen border-l border-gray-200 p-4 overflow-auto">
            <div className="flex items-center justify-between mb-4">
                <h3 className="font-semibold text-gray-700">Recently Contacted</h3>
                <button className="text-gray-500">✖</button>
            </div>

            <div className="space-y-3">
                {users.length > 0 ? users.map((u, idx) => (
                    <div key={u.id || idx} className="flex items-center space-x-3 p-2 rounded-md hover:bg-gray-50 cursor-pointer">
                        <img src={u.avatar || Img1} alt="a" className="w-10 h-10 rounded-full object-cover" />
                        <div className="flex-1 min-w-0">
                            <div className="font-medium text-sm text-gray-800 truncate">{u.fullName || u.username}</div>
                            <div className="text-xs text-gray-500 truncate">{u.email}</div>
                        </div>
                        <div className="text-xs text-gray-400">09:14 AM</div>
                    </div>
                )) : <div className="text-sm text-gray-500">No contacts</div>}
            </div>
        </aside>
    )
}

export default RightSidebar
