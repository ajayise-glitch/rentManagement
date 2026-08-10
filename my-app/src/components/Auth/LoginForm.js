import { useState } from 'react';

export default function LoginForm({ onLogin, onSwitch }) {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [remember, setRemember] = useState(true);
  const [error, setError] = useState('');

  const submit = async (event) => {
    event.preventDefault();
    const success = await onLogin({ email, password });
    if (!success) {
      setError('Please verify your owner credentials.');
      return;
    }
    setError('');
  };

  return (
    <div className="auth-card">
      <div className="auth-header">
        <div>
          <span className="eyebrow">Owner Access</span>
          <h1>Login to Rent Management</h1>
          <p>Secure owner dashboard with property and rent insights.</p>
        </div>
      </div>
      <form className="auth-form" onSubmit={submit}>
        <label>
          Email address
          <input value={email} onChange={(e) => setEmail(e.target.value)} type="email" placeholder="owner@frent.com" required />
        </label>
        <label>
          Password
          <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" placeholder="Enter password" required />
        </label>
        <div className="form-row">
          <label className="checkbox-row">
            <input type="checkbox" checked={remember} onChange={(e) => setRemember(e.target.checked)} />
            Remember me
          </label>
          <button type="button" className="link-button">Forgot password?</button>
        </div>
        {error && <div className="form-error">{error}</div>}
        <button className="primary-button" type="submit">Sign in</button>
      </form>
      <div className="auth-footer">
        <p>New owner? <button type="button" className="link-button" onClick={onSwitch}>Register here</button></p>
      </div>
    </div>
  );
}
