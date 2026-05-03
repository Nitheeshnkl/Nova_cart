import { useEffect, useState } from 'react'
import { getProducts } from '../api/productService'
import Spinner from '../components/ui/Spinner'

export default function ProductsPage() {
  const [products, setProducts] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    getProducts()
      .then(r => setProducts(r.data.data?.content || []))
      .catch(() => setProducts([]))
      .finally(() => setLoading(false))
  }, [])

  if (loading) return <Spinner />

  return (
    <div className="p-6 space-y-4">
      <h2 className="text-xl font-bold text-white">Products</h2>
      <div className="bg-gray-900 rounded-xl border border-gray-800 overflow-hidden">
        <table className="w-full text-sm">
          <thead>
            <tr className="border-b border-gray-800">
              <th className="text-left text-gray-400 font-medium px-5 py-3">Name</th>
              <th className="text-left text-gray-400 font-medium px-5 py-3">Price</th>
              <th className="text-left text-gray-400 font-medium px-5 py-3">Category</th>
            </tr>
          </thead>
          <tbody>
            {products.length === 0 ? (
              <tr>
                <td colSpan={3} className="text-center text-gray-500 py-8">No products found</td>
              </tr>
            ) : products.map(p => (
              <tr key={p.id} className="border-b border-gray-800 hover:bg-gray-800/50">
                <td className="px-5 py-3 text-white">{p.name}</td>
                <td className="px-5 py-3 text-gray-300">${(p.price || 0).toLocaleString()}</td>
                <td className="px-5 py-3 text-gray-400">{p.categoryName || '—'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}
