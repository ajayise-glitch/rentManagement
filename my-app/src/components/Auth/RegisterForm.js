import { useState } from 'react';

export default function RegisterForm({ onRegister, onSwitch }) {
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [confirm, setConfirm] = useState('');
  const [agreement, setAgreement] = useState(true);
  const [error, setError] = useState('');

  const submit = async (event) => {
    event.preventDefault();
    if (password !== confirm) {
      setError('Passwords do not match.');
      return;
    }
    if (!agreement) {
      setError('Accept terms to continue.');
      return;
    }
    const success = await onRegister({ name, email, password });
    if (!success) {
      setError('Registration failed. Try again.');
      return;
    }
    setError('');
  };

  return (
    <div className="auth-card">
      <div className="auth-header">
        <div>
          <span className="eyebrow">Owner Enrollment</span>
          <h1>Create your owner account</h1>
          <p>Manage rent, tenants, and properties from one dashboard.</p>
        </div>
      </div>
      <form className="auth-form" onSubmit={submit}>
        <label>
          Full Name
          <input value={name} onChange={(e) => setName(e.target.value)} type="text" placeholder="Ajay Kumar" required />
        </label>
        <label>
          Email address
          <input value={email} onChange={(e) => setEmail(e.target.value)} type="email" placeholder="owner@frent.com" required />
        </label>
        <label>
          Password
          <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" placeholder="Create password" required />
        </label>
        <label>
          Confirm Password
          <input value={confirm} onChange={(e) => setConfirm(e.target.value)} type="password" placeholder="Confirm password" required />
        </label>
        <label className="checkbox-row">
          <input type="checkbox" checked={agreement} onChange={(e) => setAgreement(e.target.checked)} />
          I agree to owner data privacy and terms.
        </label>
        {error && <div className="form-error">{error}</div>}
        <button className="primary-button" type="submit">Register account</button>
      </form>
      <div className="auth-footer">
        <p>Already an owner? <button type="button" className="link-button" onClick={onSwitch}>Sign in</button></p>
      </div>
    </div>
  );
}
