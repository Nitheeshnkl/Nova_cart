import { Line } from 'react-chartjs-2'

export default function RevenueChart({ data = {} }) {
  const labels = Object.keys(data).sort()
  const values = labels.map(k => data[k])

  return (
    <Line
      data={{
        labels,
        datasets: [{
          label: 'Orders per Day',
          data: values,
          borderColor: '#6366f1',
          backgroundColor: 'rgba(99,102,241,0.1)',
          tension: 0.3,
          fill: true,
        }]
      }}
      options={{
        scales: {
          x: {
            ticks: { color: '#9ca3af' },
            grid: { color: '#1f2937' }
          },
          y: {
            ticks: { color: '#9ca3af' },
            grid: { color: '#1f2937' }
          }
        },
        plugins: {
          legend: { labels: { color: '#e5e7eb' } }
        }
      }}
    />
  )
}
