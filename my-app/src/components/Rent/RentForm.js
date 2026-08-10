import { useState } from 'react';

const initialForm = {
  tenantId: '',
  month: '',
  amount: '',
  status: 'Paid',
  method: 'Credit Card',
};

export default function RentForm({ tenants, onSave }) {
  const [form, setForm] = useState(initialForm);

  const update = (field, value) => setForm((prev) => ({ ...prev, [field]: value }));

  const submit = async (event) => {
    event.preventDefault();
    await onSave({
      tenantId: form.tenantId,
      month: form.month,
      amount: Number(form.amount),
      status: form.status,
      method: form.method,
    });
    setForm(initialForm);
  };

  return (
    <div className="panel-card">
      <div className="panel-card-header">
        <div>
          <p>Rent tracking</p>
          <h3>Log payment details</h3>
        </div>
      </div>
      <form className="grid-form" onSubmit={submit}>
        <label>
          Tenant
          <select value={form.tenantId} onChange={(e) => update('tenantId', e.target.value)} required>
            <option value="">Select tenant</option>
            {tenants.map((tenant) => (
              <option key={tenant.id} value={tenant.id}>
                {tenant.name}
              </option>
            ))}
          </select>
        </label>
        <label>
          Billing month
          <input
            value={form.month}
            onChange={(e) => update('month', e.target.value)}
            placeholder="June 2026"
            required
          />
        </label>
        <label>
          Amount paid
          <input
            value={form.amount}
            onChange={(e) => update('amount', e.target.value)}
            type="number"
            placeholder="2300"
            required
          />
        </label>
        <label>
          Status
          <select value={form.status} onChange={(e) => update('status', e.target.value)}>
            <option>Paid</option>
            <option>Pending</option>
            <option>Overdue</option>
          </select>
        </label>
        <label>
          Payment method
          <select value={form.method} onChange={(e) => update('method', e.target.value)}>
            <option>Credit Card</option>
            <option>Bank Transfer</option>
            <option>Cash</option>
          </select>
        </label>
        <button type="submit" className="secondary-button">
          Record payment
        </button>
      </form>
    </div>
  );
}
