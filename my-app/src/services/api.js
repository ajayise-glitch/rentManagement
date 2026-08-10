const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';

class ApiClient {
  constructor() {
    this.token = localStorage.getItem('authToken');
  }

  setToken(token) {
    this.token = token;
    if (token) {
      localStorage.setItem('authToken', token);
    } else {
      localStorage.removeItem('authToken');
    }
  }

  getHeaders(customHeaders = {}) {
    const headers = {
      'Content-Type': 'application/json',
      ...customHeaders,
    };

    if (this.token) {
      headers.Authorization = `Bearer ${this.token}`;
    }

    return headers;
  }

  async request(endpoint, options = {}) {
    const url = `${API_URL}${endpoint}`;
    const config = {
      ...options,
      headers: this.getHeaders(options.headers),
    };

    try {
      const response = await fetch(url, config);

      if (!response.ok) {
        if (response.status === 401) {
          this.setToken(null);
          window.location.href = '/login';
        }
        const errorText = await response.text();
        throw new Error(errorText || `${response.status} ${response.statusText}`);
      }

      if (response.status === 204) {
        return null;
      }

      return await response.json();
    } catch (error) {
      console.error(`API Error [${options.method || 'GET'} ${endpoint}]:`, error);
      throw error;
    }
  }

  async get(endpoint) {
    return this.request(endpoint, { method: 'GET' });
  }

  async post(endpoint, data) {
    return this.request(endpoint, {
      method: 'POST',
      body: JSON.stringify(data),
    });
  }

  async put(endpoint, data) {
    return this.request(endpoint, {
      method: 'PUT',
      body: JSON.stringify(data),
    });
  }

  async delete(endpoint) {
    return this.request(endpoint, { method: 'DELETE' });
  }

  // Auth APIs
  async login(email, password) {
    return this.post('/api/auth/login', { email, password });
  }

  async register(name, email, password) {
    return this.post('/api/auth/register', { name, email, password });
  }

  async getCurrentOwner() {
    return this.get('/api/auth/me');
  }

  // Property APIs
  async getProperties(page = 0, size = 10, search = null, type = null, status = null) {
    const params = new URLSearchParams({ page, size });
    if (search) params.append('search', search);
    if (type) params.append('type', type);
    if (status) params.append('status', status);
    return this.get(`/api/properties?${params.toString()}`);
  }

  async getProperty(id) {
    return this.get(`/api/properties/${id}`);
  }

  async createProperty(property) {
    return this.post('/api/properties', property);
  }

  async updateProperty(id, property) {
    return this.put(`/api/properties/${id}`, property);
  }

  async deleteProperty(id) {
    return this.delete(`/api/properties/${id}`);
  }

  // Tenant APIs
  async getTenants(search = null) {
    const params = new URLSearchParams();
    if (search) params.append('search', search);
    return this.get(`/api/tenants?${params.toString()}`);
  }

  async getTenant(id) {
    return this.get(`/api/tenants/${id}`);
  }

  async createTenant(tenant) {
    return this.post('/api/tenants', tenant);
  }

  async updateTenant(id, tenant) {
    return this.put(`/api/tenants/${id}`, tenant);
  }

  async deleteTenant(id) {
    return this.delete(`/api/tenants/${id}`);
  }

  // Payment APIs
  async getPayments(status = null, month = null, search = null) {
    const params = new URLSearchParams();
    if (status) params.append('status', status);
    if (month) params.append('month', month);
    if (search) params.append('search', search);
    return this.get(`/api/payments?${params.toString()}`);
  }

  async getPayment(id) {
    return this.get(`/api/payments/${id}`);
  }

  async createPayment(payment) {
    return this.post('/api/payments', payment);
  }

  async updatePayment(id, payment) {
    return this.put(`/api/payments/${id}`, payment);
  }

  async deletePayment(id) {
    return this.delete(`/api/payments/${id}`);
  }
}

export default new ApiClient();
