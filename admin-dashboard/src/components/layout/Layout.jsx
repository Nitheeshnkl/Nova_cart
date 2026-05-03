import { Outlet, Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../../context/AuthContext'
import { logout as logoutApi } from '../../api/authService'

export default function Layout() {
  const { user, logout } = useAuth()
  const navigate = useNavigate()

  const handleLogout = async () => {
    try { await logoutApi() } catch { /* ignore */ }
    logout()
    navigate('/login')
  }

  return (
    <div className="min-h-screen bg-gray-950 flex">
      <aside className="w-56 bg-gray-900 border-r border-gray-800 flex flex-col p-4">
        <h1 className="text-white font-bold text-lg mb-8">NovaCart</h1>
        <nav className="flex-1 space-y-1">
          <Link
            to="/"
            className="block px-3 py-2 rounded-lg text-gray-300 hover:bg-gray-800 hover:text-white text-sm"
          >
            Dashboard
          </Link>
          <Link
            to="/products"
            className="block px-3 py-2 rounded-lg text-gray-300 hover:bg-gray-800 hover:text-white text-sm"
          >
            Products
          </Link>
          <Link
            to="/orders"
            className="block px-3 py-2 rounded-lg text-gray-300 hover:bg-gray-800 hover:text-white text-sm"
          >
            Orders
          </Link>
        </nav>
        <div className="border-t border-gray-800 pt-4 mt-4">
          <p className="text-gray-500 text-xs mb-3 truncate">{user?.name || user?.username || 'Admin'}</p>
          <button
            onClick={handleLogout}
            className="w-full text-left px-3 py-2 rounded-lg text-red-400 hover:bg-gray-800 text-sm"
          >
            Logout
          </button>
        </div>
      </aside>
      <main className="flex-1 overflow-auto">
        <Outlet />
      </main>
    </div>
  )
}
