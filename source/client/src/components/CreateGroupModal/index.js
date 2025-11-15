import React, { useState, useEffect } from 'react'
import axios from 'axios'
import Img1 from '../../assets/img1.jpg'

const CreateGroupModal = ({ isOpen, onClose, onCreateGroup }) => {
    const [groupName, setGroupName] = useState('')
    const [searchQuery, setSearchQuery] = useState('')
    const [searchResults, setSearchResults] = useState([])
    const [selectedMembers, setSelectedMembers] = useState([])

    // Tìm kiếm thành viên tương tự như personal
    useEffect(() => {
        const searchUsers = async () => {
            if (searchQuery.trim()) {
                try {
                    const response = await axios.get(`http://localhost:8080/api/v1/message/keyword/paging`, {
                        params: { keyword: searchQuery },
                        withCredentials: true
                    })

                    const content = response.data?.data?.content || response.data?.data || response.data
                    if (Array.isArray(content)) {
                        setSearchResults(content)
                    } else {
                        setSearchResults([])
                    }
                } catch (error) {
                    console.error('Search failed:', error)
                    setSearchResults([])
                }
            } else {
                setSearchResults([])
            }
        }

        const timeoutId = setTimeout(searchUsers, 200)
        return () => clearTimeout(timeoutId)
    }, [searchQuery])

    // Reset form khi đóng modal
    useEffect(() => {
        if (!isOpen) {
            setGroupName('')
            setSearchQuery('')
            setSearchResults([])
            setSelectedMembers([])
        }
    }, [isOpen])

    const handleSelectMember = (member) => {
        // Kiểm tra xem đã chọn chưa
        const isSelected = selectedMembers.some(m => m.id === member.senderId || m.id === member.id)
        if (!isSelected) {
            setSelectedMembers([...selectedMembers, {
                id: member.senderId || member.id,
                name: member.senderName || member.name,
                avatar: member.senderAvatar || member.avatar
            }])
        }
    }

    const handleRemoveMember = (memberId) => {
        setSelectedMembers(selectedMembers.filter(m => m.id !== memberId))
    }

    const handleCreate = () => {
        if (!groupName.trim()) {
            alert('Please enter group name')
            return
        }
        if (selectedMembers.length === 0) {
            alert('Please select at least one member')
            return
        }

        onCreateGroup({
            name: groupName,
            members: selectedMembers.map(m => m.id)
        })
    }

    if (!isOpen) return null

    return (
        <div className="fixed inset-0 bg-black/50 flex items-center justify-center z-50" onClick={onClose}>
            <div className="bg-white rounded-lg w-[500px] max-h-[80vh] flex flex-col" onClick={(e) => e.stopPropagation()}>
                {/* Header */}
                <div className="flex items-center justify-between p-4 border-b">
                    <h2 className="text-xl font-semibold text-gray-800">Create New Group</h2>
                    <button
                        onClick={onClose}
                        className="text-gray-400 hover:text-gray-600 text-2xl"
                    >
                        ×
                    </button>
                </div>

                {/* Content */}
                <div className="flex-1 overflow-y-auto p-4 space-y-4">
                    {/* Group Name Input */}
                    <div>
                        <label className="block text-sm font-medium text-gray-700 mb-2">
                            Group Name
                        </label>
                        <input
                            type="text"
                            value={groupName}
                            onChange={(e) => setGroupName(e.target.value)}
                            placeholder="Enter group name"
                            className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none"
                        />
                    </div>

                    {/* Search Members */}
                    <div>
                        <label className="block text-sm font-medium text-gray-700 mb-2">
                            Search Members
                        </label>
                        <div className="relative">
                            <input
                                type="text"
                                value={searchQuery}
                                onChange={(e) => setSearchQuery(e.target.value)}
                                placeholder="Search users..."
                                className="w-full px-3 py-2 pl-10 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none"
                            />
                            <svg className="w-5 h-5 text-gray-400 absolute left-3 top-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
                            </svg>
                        </div>
                    </div>

                    {/* Selected Members */}
                    {selectedMembers.length > 0 && (
                        <div>
                            <label className="block text-sm font-medium text-gray-700 mb-2">
                                Selected Members ({selectedMembers.length})
                            </label>
                            <div className="flex flex-wrap gap-2">
                                {selectedMembers.map((member) => (
                                    <div
                                        key={member.id}
                                        className="flex items-center gap-2 bg-blue-50 px-3 py-1.5 rounded-full"
                                    >
                                        <img
                                            src={member.avatar || Img1}
                                            className="w-6 h-6 rounded-full"
                                            alt=""
                                        />
                                        <span className="text-sm text-gray-700">{member.name}</span>
                                        <button
                                            onClick={() => handleRemoveMember(member.id)}
                                            className="text-gray-400 hover:text-red-500"
                                        >
                                            ×
                                        </button>
                                    </div>
                                ))}
                            </div>
                        </div>
                    )}

                    {/* Search Results */}
                    {searchQuery && (
                        <div>
                            <label className="block text-sm font-medium text-gray-700 mb-2">
                                Search Results
                            </label>
                            <div className="max-h-48 overflow-y-auto border border-gray-200 rounded-lg">
                                {searchResults.length > 0 ? (
                                    searchResults.map((user) => {
                                        const isSelected = selectedMembers.some(m => m.id === user.senderId || m.id === user.id)
                                        return (
                                            <div
                                                key={user.id || user.senderId}
                                                onClick={() => !isSelected && handleSelectMember(user)}
                                                className={`flex items-center p-3 cursor-pointer hover:bg-gray-50 ${
                                                    isSelected ? 'bg-gray-100 opacity-50 cursor-not-allowed' : ''
                                                }`}
                                            >
                                                <img
                                                    src={user.senderAvatar || user.avatar || Img1}
                                                    className="w-10 h-10 rounded-full"
                                                    alt=""
                                                />
                                                <div className="ml-3 flex-1">
                                                    <span className="font-medium text-gray-900 text-sm">
                                                        {user.senderName || user.name}
                                                    </span>
                                                </div>
                                                {isSelected && (
                                                    <span className="text-blue-500 text-sm">✓ Selected</span>
                                                )}
                                            </div>
                                        )
                                    })
                                ) : (
                                    <div className="p-4 text-center text-gray-400 text-sm">No users found</div>
                                )}
                            </div>
                        </div>
                    )}
                </div>

                {/* Footer */}
                <div className="flex items-center justify-end gap-3 p-4 border-t">
                    <button
                        onClick={onClose}
                        className="px-4 py-2 text-gray-700 bg-gray-100 rounded-lg hover:bg-gray-200 transition-colors"
                    >
                        Cancel
                    </button>
                    <button
                        onClick={handleCreate}
                        className="px-4 py-2 bg-blue-500 text-white rounded-lg hover:bg-blue-600 transition-colors"
                    >
                        Create Group
                    </button>
                </div>
            </div>
        </div>
    )
}

export default CreateGroupModal

