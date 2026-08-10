import { createContext, useContext, useEffect, useMemo, useState } from 'react';
import api from '../services/api';

const OwnerContext = createContext(null);

const initialNotifications = [
  { id: 'note-01', title: '2 overdue payments pending', type: 'alert' },
  { id: 'note-02', title: 'New tenant request for Harbor House', type: 'info' },
];

export const OwnerProvider = ({ children }) => {
  const [owner, setOwner] = useState(null);
  const [token, setToken] = useState(() => localStorage.getItem('authToken'));
  const [properties, setProperties] = useState([]);
  const [tenants, setTenants] = useState([]);
  const [payments, setPayments] = useState([]);
  const [theme, setTheme] = useState('light');
  const [alerts] = useState(initialNotifications);

  useEffect(() => {
    if (token) {
      api.setToken(token);
    }
  }, [token]);

  const loadData = async () => {
    if (!token) return;

    try {
      const [ownerData, propertyPage, tenantList, paymentList] = await Promise.all([
        api.getCurrentOwner(),
        api.getProperties(0, 100),
        api.getTenants(),
        api.getPayments(),
      ]);

      setOwner(ownerData);
      setProperties(propertyPage?.content ?? []);
      setTenants(tenantList ?? []);
      setPayments(paymentList ?? []);
    } catch (error) {
      console.error('Unable to load data from backend:', error);
      if (error.message.includes('401')) {
        logout();
      }
    }
  };

  const login = async ({ email, password }) => {
    try {
      const data = await api.login(email, password);
      setOwner(data.owner);
      setToken(data.token);
      api.setToken(data.token);
      await loadData();
      return true;
    } catch (error) {
      console.error('Login failed:', error);
      throw error;
    }
  };

  const register = async ({ name, email, password }) => {
    try {
      const data = await api.register(name, email, password);
      setOwner(data.owner);
      setToken(data.token);
      api.setToken(data.token);
      await loadData();
      return true;
    } catch (error) {
      console.error('Registration failed:', error);
      throw error;
    }
  };

  const logout = () => {
    setOwner(null);
    setToken(null);
    setProperties([]);
    setTenants([]);
    setPayments([]);
    api.setToken(null);
  };

  useEffect(() => {
    if (token) {
      loadData();
    }
  }, [token]);

  const addProperty = async (property) => {
    try {
      const saved = await api.createProperty(property);
      setProperties((state) => [...state, saved]);
      return saved;
    } catch (error) {
      console.error('Failed to add property:', error);
      throw error;
    }
  };

  const updateProperty = async (updated) => {
    try {
      const saved = await api.updateProperty(updated.id, updated);
      setProperties((state) => state.map((item) => (item.id === saved.id ? saved : item)));
      return saved;
    } catch (error) {
      console.error('Failed to update property:', error);
      throw error;
    }
  };

  const deleteProperty = async (id) => {
    try {
      await api.deleteProperty(id);
      setProperties((state) => state.filter((item) => item.id !== id));
      setTenants((state) => state.filter((tenant) => tenant.propertyId !== id));
      setPayments((state) => state.filter((payment) => payment.propertyId !== id));
    } catch (error) {
      console.error('Failed to delete property:', error);
      throw error;
    }
  };

  const addTenant = async (tenant) => {
    try {
      const payload = {
        name: tenant.name,
        phone: tenant.phone,
        email: tenant.email,
        idProof: tenant.idProof,
        propertyId: tenant.propertyId,
      };
      const saved = await api.createTenant(payload);
      setTenants((state) => [...state, saved]);
      return saved;
    } catch (error) {
      console.error('Failed to add tenant:', error);
      throw error;
    }
  };

  const deleteTenant = async (id) => {
    try {
      await api.deleteTenant(id);
      setTenants((state) => state.filter((tenant) => tenant.id !== id));
      setPayments((state) => state.filter((payment) => payment.tenantId !== id));
    } catch (error) {
      console.error('Failed to delete tenant:', error);
      throw error;
    }
  };

  const addPayment = async (payment) => {
    try {
      const payload = {
        tenantId: payment.tenantId,
        month: payment.month,
        amount: payment.amount,
        status: payment.status,
        method: payment.method,
      };
      const saved = await api.createPayment(payload);
      setPayments((state) => [...state, saved]);
      return saved;
    } catch (error) {
      console.error('Failed to add payment:', error);
      throw error;
    }
  };

  const toggleTheme = () => setTheme((current) => (current === 'light' ? 'dark' : 'light'));

  const summary = useMemo(() => {
    const totalRevenue = payments.filter((item) => item.status === 'Paid').reduce((sum, item) => sum + item.amount, 0);
    const pendingPayments = payments.filter((item) => item.status !== 'Paid').length;
    const monthlyRevenue = payments
      .filter((item) => item.month.includes('Jun') || item.month.includes('May'))
      .reduce((sum, item) => sum + item.amount, 0);

    return {
      totalProperties: properties.length,
      totalTenants: tenants.length,
      monthlyRevenue,
      pendingPayments,
      totalRevenue,
    };
  }, [payments, properties.length, tenants.length]);

  return (
    <OwnerContext.Provider
      value={{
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
      }}
    >
      {children}
    </OwnerContext.Provider>
  );
};

export const useOwner = () => useContext(OwnerContext);
