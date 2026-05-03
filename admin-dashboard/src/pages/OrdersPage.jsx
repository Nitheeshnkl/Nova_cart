import { useEffect, useState } from 'react'
import { getOrders } from '../api/orderService'
import Spinner from '../components/ui/Spinner'

const STATUS_COLORS = {
  PENDING: 'text-yellow-400',
  CONFIRMED: 'text-blue-400',
  SHIPPED: 'text-cyan-400',
  DELIVERED: 'text-green-400',
  CANCELLED: 'text-red-400',
}

export default function OrdersPage() {
  const [orders, setOrders] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    getOrders()
      .then(r => setOrders(r.data.data || []))
      .catch(() => setOrders([]))
      .finally(() => setLoading(false))
  }, [])

  if (loading) return <Spinner />

  return (
    <div className="p-6 space-y-4">
      <h2 className="text-xl font-bold text-white">Orders</h2>
      <div className="bg-gray-900 rounded-xl border border-gray-800 overflow-hidden">
        <table className="w-full text-sm">
          <thead>
            <tr className="border-b border-gray-800">
              <th className="text-left text-gray-400 font-medium px-5 py-3">Order ID</th>
              <th className="text-left text-gray-400 font-medium px-5 py-3">Status</th>
              <th className="text-left text-gray-400 font-medium px-5 py-3">Amount</th>
              <th className="text-left text-gray-400 font-medium px-5 py-3">Date</th>
            </tr>
          </thead>
          <tbody>
            {orders.length === 0 ? (
              <tr>
                <td colSpan={4} className="text-center text-gray-500 py-8">No orders found</td>
              </tr>
            ) : orders.map(o => (
              <tr key={o.id} className="border-b border-gray-800 hover:bg-gray-800/50">
                <td className="px-5 py-3 text-gray-300 font-mono">#{o.id}</td>
                <td className={`px-5 py-3 font-medium ${STATUS_COLORS[o.status] || 'text-gray-400'}`}>
                  {o.status || '—'}
                </td>
                <td className="px-5 py-3 text-white">${(o.totalAmount || 0).toLocaleString()}</td>
                <td className="px-5 py-3 text-gray-400">
                  {o.createdAt ? new Date(o.createdAt).toLocaleDateString() : '—'}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}
