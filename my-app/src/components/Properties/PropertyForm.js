import { useEffect, useState } from 'react';

const initialForm = {
  name: '',
  type: 'House',
  address: '',
  rent: '',
  status: 'Occupied',
};

export default function PropertyForm({ selectedProperty, onSave }) {
  const [form, setForm] = useState(initialForm);

  useEffect(() => {
    setForm(selectedProperty || initialForm);
  }, [selectedProperty]);

  const update = (field, value) => setForm((prev) => ({ ...prev, [field]: value }));

  const submit = async (event) => {
    event.preventDefault();
    await onSave({ ...form, rent: Number(form.rent) });
    setForm(initialForm);
  };

  return (
    <div className="panel-card">
      <div className="panel-card-header">
        <div>
          <p>Property management</p>
          <h3>{selectedProperty ? 'Update property' : 'Add new property'}</h3>
        </div>
      </div>
      <form className="grid-form" onSubmit={submit}>
        <label>
          Property name
          <input
            value={form.name}
            onChange={(e) => update('name', e.target.value)}
            placeholder="Sunset Villa"
            required
          />
        </label>
        <label>
          Type
          <select value={form.type} onChange={(e) => update('type', e.target.value)}>
            <option>House</option>
            <option>Shop</option>
          </select>
        </label>
        <label>
          Address
          <input
            value={form.address}
            onChange={(e) => update('address', e.target.value)}
            placeholder="123 Main Street"
            required
          />
        </label>
        <label>
          Monthly rent
          <input
            value={form.rent}
            onChange={(e) => update('rent', e.target.value)}
            type="number"
            placeholder="2000"
            required
          />
        </label>
        <label>
          Status
          <select value={form.status} onChange={(e) => update('status', e.target.value)}>
            <option>Occupied</option>
            <option>Vacant</option>
          </select>
        </label>
        <button type="submit" className="secondary-button">
          {selectedProperty ? 'Save changes' : 'Create property'}
        </button>
      </form>
    </div>
  );
}
