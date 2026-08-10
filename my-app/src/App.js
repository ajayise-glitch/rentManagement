import { useMemo, useState } from 'react';
import { OwnerProvider, useOwner } from './context/OwnerContext';
import LoginForm from './components/Auth/LoginForm';
import RegisterForm from './components/Auth/RegisterForm';
import Sidebar from './components/Layout/Sidebar';
import Topbar from './components/Layout/Topbar';
import OverviewCard from './components/Dashboard/OverviewCard';
import TrendChart from './components/Dashboard/TrendChart';
import PropertyForm from './components/Properties/PropertyForm';
import PropertyTable from './components/Properties/PropertyTable';
import TenantForm from './components/Tenants/TenantForm';
import TenantTable from './components/Tenants/TenantTable';
import RentForm from './components/Rent/RentForm';
import RentTable from './components/Rent/RentTable';
import './App.css';

function AppContent() {
  const {
    owner,
    login,
    register,
    logout,
    theme,
    toggleTheme,
    properties,
    addProperty,
    updateProperty,
    deleteProperty,
    tenants,
    addTenant,
    deleteTenant,
    payments,
    addPayment,
    alerts,
    summary,
  } = useOwner();

  const [authView, setAuthView] = useState('login');
  const [activePage, setActivePage] = useState('dashboard');
  const [searchText, setSearchText] = useState('');
  const [selectedProperty, setSelectedProperty] = useState(null);

  const filteredProperties = useMemo(() => {
    const query = searchText.toLowerCase();
    return properties.filter((item) =>
      [item.name, item.type, item.address, item.status].some((value) => value.toLowerCase().includes(query)),
    );
  }, [properties, searchText]);

  const filteredTenants = useMemo(() => {
    const query = searchText.toLowerCase();
    return tenants.filter((item) =>
      [item.name, item.email, item.phone, item.propertyName].some((value) => value.toLowerCase().includes(query)),
    );
  }, [searchText, tenants]);

  const filteredPayments = useMemo(() => {
    const query = searchText.toLowerCase();
    return payments.filter((item) =>
      [item.tenantName, item.propertyName, item.month, item.status].some((value) => value.toLowerCase().includes(query)),
    );
  }, [payments, searchText]);

  const dashboardTrends = useMemo(
    () => [
      { label: 'Jan', value: 18 },
      { label: 'Feb', value: 22 },
      { label: 'Mar', value: 24 },
      { label: 'Apr', value: 21 },
      { label: 'May', value: 26 },
      { label: 'Jun', value: 28 },
    ],
    [],
  );

  const handleLogin = async (credentials) => await login(credentials);
  const handleRegister = async (profile) => await register(profile);

  const handlePropertySave = async (property) => {
    if (property.id) {
      await updateProperty(property);
    } else {
      await addProperty(property);
    }
    setSelectedProperty(null);
  };

  const handleTenantDelete = async (tenantId) => {
    const confirmed = window.confirm('Remove this tenant? This will also delete any related rent entries.');
    if (confirmed) {
      await deleteTenant(tenantId);
    }
  };

  const pageContent = () => {
    switch (activePage) {
      case 'properties':
        return (
          <div className="page-panel">
            <div className="panel-grid">
              <PropertyForm selectedProperty={selectedProperty} onSave={handlePropertySave} />
              <div className="panel-card full-width-card">
                <div className="panel-card-header">
                  <div>
                    <p>Properties</p>
                    <h3>Manage your portfolio</h3>
                  </div>
                </div>
                <div className="table-search">
                  <input
                    type="search"
                    value={searchText}
                    onChange={(e) => setSearchText(e.target.value)}
                    placeholder="Search properties"
                  />
                </div>
                <PropertyTable
                  properties={filteredProperties}
                  onEdit={(item) => setSelectedProperty(item)}
                  onDelete={deleteProperty}
                />
              </div>
            </div>
          </div>
        );
      case 'tenants':
        return (
          <div className="page-panel">
            <div className="panel-grid">
              <TenantForm properties={properties} onSave={addTenant} />
              <div className="panel-card full-width-card">
                <div className="panel-card-header">
                  <div>
                    <p>Tenant roster</p>
                    <h3>All active tenants</h3>
                  </div>
                </div>
                <div className="table-search">
                  <input
                    type="search"
                    value={searchText}
                    onChange={(e) => setSearchText(e.target.value)}
                    placeholder="Search tenants"
                  />
                </div>
                <TenantTable tenants={filteredTenants} onDelete={handleTenantDelete} />
              </div>
            </div>
          </div>
        );
      case 'rent':
        return (
          <div className="page-panel">
            <div className="panel-grid">
              <RentForm tenants={tenants} onSave={addPayment} />
              <div className="panel-card full-width-card">
                <div className="panel-card-header">
                  <div>
                    <p>Rent history</p>
                    <h3>Monthly payments & overdue items</h3>
                  </div>
                </div>
                <div className="table-search">
                  <input
                    type="search"
                    value={searchText}
                    onChange={(e) => setSearchText(e.target.value)}
                    placeholder="Search rent history"
                  />
                </div>
                <RentTable payments={filteredPayments} />
              </div>
            </div>
          </div>
        );
      case 'settings':
        return (
          <div className="page-panel settings-grid">
            <div className="panel-card">
              <div className="panel-card-header">
                <div>
                  <p>Account</p>
                  <h3>Owner profile</h3>
                </div>
              </div>
              <div className="profile-details">
                <p><strong>Name:</strong> {owner.name}</p>
                <p><strong>Email:</strong> {owner.email}</p>
                <p><strong>Company:</strong> {owner.company}</p>
                <p><strong>Privacy:</strong> All data belongs to logged-in owner only.</p>
              </div>
            </div>
            <div className="panel-card">
              <div className="panel-card-header">
                <div>
                  <p>Notifications</p>
                  <h3>Rent due alerts</h3>
                </div>
              </div>
              <ul className="notification-list">
                {alerts.map((item) => (
                  <li key={item.id} className="notification-item">
                    <span>{item.title}</span>
                    <span className="pill small">{item.type}</span>
                  </li>
                ))}
              </ul>
            </div>
          </div>
        );
      default:
        return (
          <div className="dashboard-main">
            <div className="panel-grid dashboard-grid">
              <OverviewCard title="Total Properties" value={summary.totalProperties} label="Houses & shops" accent="accent-blue" />
              <OverviewCard title="Total Tenants" value={summary.totalTenants} label="Active leases" accent="accent-purple" />
              <OverviewCard title="Monthly Revenue" value={`$${summary.monthlyRevenue}`} label="Current cycle" accent="accent-green" />
              <OverviewCard title="Pending Payments" value={summary.pendingPayments} label="Needs attention" accent="accent-orange" />
            </div>
            <TrendChart trends={dashboardTrends} />
          </div>
        );
    }
  };

  if (!owner) {
    return (
      <div className="auth-root">
        <div className="auth-surface">
          {authView === 'login' ? (
            <LoginForm onLogin={handleLogin} onSwitch={() => setAuthView('register')} />
          ) : (
            <RegisterForm onRegister={handleRegister} onSwitch={() => setAuthView('login')} />
          )}
        </div>
      </div>
    );
  }

  return (
    <div className={`app-shell ${theme}`}>
      <Sidebar activePage={activePage} onChange={setActivePage} />
      <div className="content-area">
        <Topbar
          owner={owner}
          notificationCount={alerts.length}
          searchQuery={searchText}
          onSearch={setSearchText}
          theme={theme}
          onToggleTheme={toggleTheme}
          onLogout={logout}
        />
        <main className="content-body">{pageContent()}</main>
      </div>
    </div>
  );
}

function App() {
  return (
    <OwnerProvider>
      <AppContent />
    </OwnerProvider>
  );
}

export default App;
