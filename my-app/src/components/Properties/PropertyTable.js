export default function PropertyTable({ properties, onEdit, onDelete }) {
  return (
    <div className="table-panel">
      <div className="table-scroll">
        <table>
          <thead>
            <tr>
              <th>Property</th>
              <th>Type</th>
              <th>Address</th>
              <th>Rent</th>
              <th>Status</th>
              <th className="action-col">Actions</th>
            </tr>
          </thead>
          <tbody>
            {properties.map((item) => (
              <tr key={item.id}>
                <td>{item.name}</td>
                <td>{item.type}</td>
                <td>{item.address}</td>
                <td>${item.rent}</td>
                <td>
                  <span className={`status-pill ${item.status.toLowerCase()}`}>{item.status}</span>
                </td>
                <td className="action-col">
                  <button type="button" className="text-button" onClick={() => onEdit(item)}>
                    Edit
                  </button>
                  <button type="button" className="text-button danger" onClick={() => onDelete(item.id)}>
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
