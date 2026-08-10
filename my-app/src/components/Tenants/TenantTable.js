export default function TenantTable({ tenants, onDelete }) {
  return (
    <div className="table-panel">
      <div className="table-scroll">
        <table>
          <thead>
            <tr>
              <th>Name</th>
              <th>Phone</th>
              <th>Email</th>
              <th>ID Proof</th>
              <th>Property</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            {tenants.map((tenant) => (
              <tr key={tenant.id}>
                <td>{tenant.name}</td>
                <td>{tenant.phone}</td>
                <td>{tenant.email}</td>
                <td>{tenant.idProof}</td>
                <td>{tenant.propertyName}</td>
                <td>
                  <button type="button" className="text-button danger-button" onClick={() => onDelete?.(tenant.id)}>
                    Remove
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
