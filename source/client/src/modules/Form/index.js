import { useState } from "react"
import Button from "../../components/Button"
import Input from "../../components/Input"
import { useNavigate } from 'react-router-dom'
import axios from 'axios'
import { useAuth } from '../../App'

const Form = ({
    isSignInPage = true,
}) => {
    const [data, setData] = useState({
        ...(!isSignInPage && {
            fullName: ''
        }),
        username: '',
        password: ''
    })
    const navigate = useNavigate()
    const { login } = useAuth()

    const handleSubmit = async (e) => {
        e.preventDefault()
        try {
            if (isSignInPage) {
                // Sử dụng login từ context
                const success = await login(data)
                if (success) {
                    navigate('/', { replace: true })
                } else {
                    alert('Login failed')
                }
            } else {
                // Register
                const res = await axios.post(
                    `http://localhost:8080/api/v1/user/register`,
                    data,
                    { withCredentials: true }
                )
                const resData = res.data
                console.log('Response data:', resData)

                if (resData.status === 'SUCCESS') {
                    // Sau khi register thành công, tự động login
                    const loginSuccess = await login(data)
                    if (loginSuccess) {
                        navigate('/', { replace: true })
                    }
                } else {
                    console.warn('Status không phải SUCCESS:', resData.status)
                    alert(resData.message || 'Registration failed')
                }
            }
        } catch (err) {
            console.error('Error:', err)
            alert(err.response?.data?.message || err.message || 'Có lỗi xảy ra')
        }
    }
    return (
        <div className="bg-gradient-to-br from-blue-100 to-purple-200 h-screen flex items-center justify-center">
            <div className="bg-white w-[420px] min-h-[600px] shadow-2xl rounded-2xl flex flex-col justify-center items-center border border-gray-200 p-10">
                <div className="text-4xl font-extrabold mb-2 text-primary drop-shadow">Welcome {isSignInPage && 'Back'}</div>
                <div className="text-lg font-light mb-10 text-gray-600">{isSignInPage ? 'Sign in to get explored' : 'Sign up to get started'}</div>
                <form className="flex flex-col items-center w-full" onSubmit={handleSubmit}>
                    {!isSignInPage && (
                        <Input
                            label="Full name"
                            name="name"
                            placeholder="Enter your full name"
                            className="mb-6 w-[90%]"
                            value={data.fullName}
                            onChange={(e) => setData({ ...data, fullName: e.target.value })}
                        />
                    )}
                    <Input
                        label="Username"
                        type="username"
                        name="username"
                        placeholder="Enter your username"
                        className="mb-6 w-[90%]"
                        value={data.username}
                        onChange={(e) => setData({ ...data, username: e.target.value })}
                    />
                    <Input
                        label="Password"
                        type="password"
                        name="password"
                        placeholder="Enter your Password"
                        className="mb-10 w-[90%]"
                        value={data.password}
                        onChange={(e) => setData({ ...data, password: e.target.value })}
                    />
                    <Button
                        label={isSignInPage ? 'Sign in' : 'Sign up'}
                        type='submit'
                        className="w-[90%] mb-3 bg-primary hover:bg-blue-600 text-white font-semibold py-2 rounded-lg transition duration-200"
                    />
                </form>
                <div className="mt-2 text-gray-700">
                    {isSignInPage ? "Didn't have an account?" : "Already have an account?"}
                    <span
                        className="text-primary cursor-pointer underline ml-1 hover:text-blue-700 transition"
                        onClick={() => navigate(`/users/${isSignInPage ? 'sign_up' : 'sign_in'}`)}
                    >
                        {isSignInPage ? 'Sign up' : 'Sign in'}
                    </span>
                </div>
            </div>
        </div>
    )
}

export default Form