export default function Sidebar({ activePage, onChange }) {
  const menu = [
    { key: 'dashboard', label: 'Dashboard', icon: '🏠' },
    { key: 'properties', label: 'Properties', icon: '🏡' },
    { key: 'tenants', label: 'Tenants', icon: '👥' },
    { key: 'rent', label: 'Rent', icon: '💳' },
    { key: 'settings', label: 'Settings', icon: '⚙️' },
  ];

  return (
    <aside className="sidebar-panel">
      <div className="brand-block">
        <div className="brand-mark">R</div>
        <div>
          <p>Rent</p>
          <span>Owner Portal</span>
        </div>
      </div>
      <nav className="sidebar-nav">
        {menu.map((item) => (
          <button
            key={item.key}
            type="button"
            className={`nav-link ${activePage === item.key ? 'active' : ''}`}
            onClick={() => onChange(item.key)}
          >
            <span className="nav-icon">{item.icon}</span>
            <span>{item.label}</span>
          </button>
        ))}
      </nav>
      <div className="sidebar-footer">
        <div className="pill">Owner view only</div>
        <p>Data private & personalized.</p>
      </div>
    </aside>
  );
}
