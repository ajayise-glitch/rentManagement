export const initialOwner = {
  id: 'owner-01',
  name: 'Ajay',
  email: 'ajay@owner.com',
  company: 'Frent Property Management',
  phone: '+1 (206) 555-0125',
};

export const initialProperties = [
  {
    id: 'prop-01',
    ownerId: 'owner-01',
    name: 'Sunset Villa',
    type: 'House',
    address: '312 Palm Street, Seattle, WA',
    rent: 2400,
    status: 'Occupied',
  },
  {
    id: 'prop-02',
    ownerId: 'owner-01',
    name: 'Maple Market',
    type: 'Shop',
    address: '125 Maple Avenue, Bellevue, WA',
    rent: 3200,
    status: 'Vacant',
  },
  {
    id: 'prop-03',
    ownerId: 'owner-01',
    name: 'Harbor House',
    type: 'House',
    address: '890 Bay Road, Tacoma, WA',
    rent: 2100,
    status: 'Occupied',
  },
];

export const initialTenants = [
  {
    id: 'tenant-01',
    ownerId: 'owner-01',
    name: 'Maya Patel',
    phone: '+1 (206) 555-0144',
    email: 'maya.patel@example.com',
    idProof: 'DL 12345 67890',
    propertyId: 'prop-01',
    propertyName: 'Sunset Villa',
  },
  {
    id: 'tenant-02',
    ownerId: 'owner-01',
    name: 'Rohan Verma',
    phone: '+1 (206) 555-0184',
    email: 'rohan.verma@example.com',
    idProof: 'Passport A1234567',
    propertyId: 'prop-03',
    propertyName: 'Harbor House',
  },
];

export const initialPayments = [
  {
    id: 'pay-01',
    ownerId: 'owner-01',
    tenantId: 'tenant-01',
    tenantName: 'Maya Patel',
    propertyId: 'prop-01',
    propertyName: 'Sunset Villa',
    month: 'May 2026',
    amount: 2400,
    status: 'Paid',
    method: 'Credit Card',
  },
  {
    id: 'pay-02',
    ownerId: 'owner-01',
    tenantId: 'tenant-02',
    tenantName: 'Rohan Verma',
    propertyId: 'prop-03',
    propertyName: 'Harbor House',
    month: 'May 2026',
    amount: 2100,
    status: 'Pending',
    method: 'Bank Transfer',
  },
  {
    id: 'pay-03',
    ownerId: 'owner-01',
    tenantId: 'tenant-01',
    tenantName: 'Maya Patel',
    propertyId: 'prop-01',
    propertyName: 'Sunset Villa',
    month: 'June 2026',
    amount: 2400,
    status: 'Overdue',
    method: 'Cash',
  },
];

export const rentTrends = [
  { label: 'Jan', value: 18 },
  { label: 'Feb', value: 22 },
  { label: 'Mar', value: 24 },
  { label: 'Apr', value: 21 },
  { label: 'May', value: 26 },
  { label: 'Jun', value: 28 },
];

export const notifications = [
  {
    id: 'note-01',
    title: '2 overdue payments pending',
    type: 'alert',
  },
  {
    id: 'note-02',
    title: 'New tenant request for Harbor House',
    type: 'info',
  },
];
