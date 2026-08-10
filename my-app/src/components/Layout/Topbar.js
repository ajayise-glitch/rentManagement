export default function Topbar({ owner, notificationCount, searchQuery, onSearch, theme, onToggleTheme, onLogout }) {
  return (
    <header className="topbar">
      <div className="topbar-left">
        <div>
          <p className="welcome-label">Welcome back, {owner?.name}</p>
          <h2>Owner dashboard overview</h2>
        </div>
      </div>
      <div className="topbar-right">
        <div className="search-block">
          <input
            type="search"
            value={searchQuery}
            onChange={(e) => onSearch(e.target.value)}
            placeholder="Search properties, tenants, payments"
          />
        </div>
        <button type="button" className="icon-button" onClick={onToggleTheme} title="Toggle dark mode">
          {theme === 'light' ? '🌙' : '☀️'}
        </button>
        <button type="button" className="icon-button">
          🔔
          {notificationCount > 0 && <span className="badge">{notificationCount}</span>}
        </button>
        <button type="button" className="logout-button" onClick={onLogout}>
          Sign out
        </button>
      </div>
    </header>
  );
}
