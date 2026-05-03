import { Doughnut } from 'react-chartjs-2'

export default function OrderStatusChart({ data = {} }) {
  const labels = Object.keys(data)
  const values = Object.values(data)

  if (labels.length === 0)
    return <p className="text-gray-500 text-sm">No order data yet</p>

  return (
    <Doughnut
      data={{
        labels,
        datasets: [{
          data: values,
          backgroundColor: [
            '#6366f1', '#22d3ee', '#f59e0b', '#ef4444', '#10b981'
          ],
        }]
      }}
      options={{
        plugins: {
          legend: { labels: { color: '#e5e7eb' } }
        }
      }}
    />
  )
}
