export default function StatCard({ title, value }) {
  return (
    <div className="bg-gray-900 rounded-xl p-5 border border-gray-800">
      <p className="text-gray-400 text-sm">{title}</p>
      <p className="text-3xl font-bold text-white mt-1">
        {value ?? '—'}
      </p>
    </div>
  )
}
