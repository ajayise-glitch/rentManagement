import { useState } from 'react';

const initialForm = {
  name: '',
  phone: '',
  email: '',
  idProof: '',
  propertyId: '',
};

export default function TenantForm({ properties, onSave }) {
  const [form, setForm] = useState(initialForm);

  const update = (field, value) => setForm((prev) => ({ ...prev, [field]: value }));

  const submit = async (event) => {
    event.preventDefault();
    await onSave({
      name: form.name,
      phone: form.phone,
      email: form.email,
      idProof: form.idProof,
      propertyId: form.propertyId,
    });
    setForm(initialForm);
  };

  return (
    <div className="panel-card">
      <div className="panel-card-header">
        <div>
          <p>Tenant registration</p>
          <h3>Add a new tenant</h3>
        </div>
      </div>
      <form className="grid-form" onSubmit={submit}>
        <label>
          Full name
          <input
            value={form.name}
            onChange={(e) => update('name', e.target.value)}
            placeholder="Ayesha Sharma"
            required
          />
        </label>
        <label>
          Phone
          <input
            value={form.phone}
            onChange={(e) => update('phone', e.target.value)}
            placeholder="+1 206 555 0199"
            required
          />
        </label>
        <label>
          Email
          <input
            value={form.email}
            onChange={(e) => update('email', e.target.value)}
            type="email"
            placeholder="ayesha@example.com"
            required
          />
        </label>
        <label>
          ID proof
          <input
            value={form.idProof}
            onChange={(e) => update('idProof', e.target.value)}
            placeholder="Passport or license"
            required
          />
        </label>
        <label>
          Assigned property
          <select value={form.propertyId} onChange={(e) => update('propertyId', e.target.value)} required>
            <option value="">Choose property</option>
            {properties.map((property) => (
              <option key={property.id} value={property.id}>
                {property.name}
              </option>
            ))}
          </select>
        </label>
        <button type="submit" className="secondary-button">
          Add tenant
        </button>
      </form>
    </div>
  );
}
