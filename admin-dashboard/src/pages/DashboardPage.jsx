import { useEffect, useState } from 'react'
import { getOrders } from '../api/orderService'
import { getProducts } from '../api/productService'
import { computeRevenue, groupByStatus, groupByDay } from '../api/analyticsService'
import StatCard from '../components/cards/StatCard'
import OrderStatusChart from '../components/charts/OrderStatusChart'
import RevenueChart from '../components/charts/RevenueChart'
import Spinner from '../components/ui/Spinner'

export default function DashboardPage() {
  const [orders, setOrders] = useState([])
  const [products, setProducts] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    Promise.allSettled([
      getOrders().then(r => setOrders(r.data.data || [])),
      getProducts().then(r => setProducts(r.data.data?.content || []))
    ]).finally(() => setLoading(false))
  }, [])

  if (loading) return <Spinner />

  return (
    <div className="p-6 space-y-6">
      <h2 className="text-xl font-bold text-white">Overview</h2>
      <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
        <StatCard title="Total Revenue" value={`$${computeRevenue(orders).toLocaleString()}`} />
        <StatCard title="Total Orders" value={orders.length} />
        <StatCard title="Total Products" value={products.length} />
      </div>
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        <div className="bg-gray-900 rounded-xl p-5 border border-gray-800">
          <h3 className="text-white font-semibold mb-4">Orders by Status</h3>
          <OrderStatusChart data={groupByStatus(orders)} />
        </div>
        <div className="bg-gray-900 rounded-xl p-5 border border-gray-800">
          <h3 className="text-white font-semibold mb-4">Daily Order Volume</h3>
          <RevenueChart data={groupByDay(orders)} />
        </div>
      </div>
    </div>
  )
}
