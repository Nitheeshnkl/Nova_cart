export function computeRevenue(orders = []) {
  return orders.reduce((sum, o) => sum + (o.totalAmount || 0), 0)
}

export function groupByStatus(orders = []) {
  return orders.reduce((acc, o) => {
    acc[o.status] = (acc[o.status] || 0) + 1
    return acc
  }, {})
}

export function groupByDay(orders = []) {
  return orders.reduce((acc, o) => {
    const day = o.createdAt?.substring(0, 10) || 'Unknown'
    acc[day] = (acc[day] || 0) + 1
    return acc
  }, {})
}
