export default function RentTable({ payments }) {
  return (
    <div className="table-panel">
      <div className="table-scroll">
        <table>
          <thead>
            <tr>
              <th>Month</th>
              <th>Tenant</th>
              <th>Property</th>
              <th>Amount</th>
              <th>Status</th>
              <th>Method</th>
            </tr>
          </thead>
          <tbody>
            {payments.map((item) => (
              <tr key={item.id} className={item.status === 'Overdue' ? 'row-overdue' : ''}>
                <td>{item.month}</td>
                <td>{item.tenantName}</td>
                <td>{item.propertyName}</td>
                <td>${item.amount}</td>
                <td>
                  <span className={`status-pill ${item.status.toLowerCase()}`}>{item.status}</span>
                </td>
                <td>{item.method}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
