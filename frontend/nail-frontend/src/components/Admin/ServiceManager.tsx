import { useState } from 'react';
import {
  useAdminServices,
  useCreateService,
  useUpdateService,
  useDeleteService,
  type AdminService,
} from '../../api/hooks';

type FormState = Omit<AdminService, 'id'>;

const emptyForm: FormState = {
  name: '',
  description: '',
  durationMinutes: 60,
  priceCents: 3000,
  active: true,
};

export default function ServiceManager() {
  const { data, isLoading, error, refetch } = useAdminServices();
  const createMut = useCreateService();
  const updateMut = useUpdateService();
  const deleteMut = useDeleteService();

  const [editingId, setEditingId] = useState<number | null>(null);
  const [form, setForm] = useState<FormState>(emptyForm);

  const startCreate = () => {
    setEditingId(null);
    setForm(emptyForm);
  };

  const startEdit = (s: AdminService) => {
    setEditingId(s.id);
    setForm({
      name: s.name,
      description: s.description ?? '',
      durationMinutes: s.durationMinutes,
      priceCents: s.priceCents,
      active: s.active,
    });
  };

  const onChange = (field: keyof FormState, value: string | boolean | number) => {
    setForm((prev) => ({ ...prev, [field]: value }));
  };

  const onSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (editingId === null) {
      await createMut.mutateAsync(form);
    } else {
      await updateMut.mutateAsync({ id: editingId, data: form });
    }
    await refetch();
    setEditingId(null);
    setForm(emptyForm);
  };

  const onDelete = async (id: number) => {
    if (!confirm('Delete this service?')) return;
    await deleteMut.mutateAsync(id);
    await refetch();
  };

  if (isLoading) return <p>Loading services...</p>;
  if (error) return <p style={{ color: 'red' }}>Failed to load services.</p>;

  return (
    <div style={{ marginTop: '2rem' }}>
      <h2>Manage Services</h2>

      {/* List */}
      {data && data.length > 0 ? (
        <table border={1} cellPadding={6} cellSpacing={0}>
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Duration (min)</th>
              <th>Price (₹)</th>
              <th>Active</th>
              <th />
            </tr>
          </thead>
          <tbody>
            {data.map((s) => (
              <tr key={s.id}>
                <td>{s.id}</td>
                <td>{s.name}</td>
                <td>{s.durationMinutes}</td>
                <td>{(s.priceCents / 100).toFixed(2)}</td>
                <td>{s.active ? 'Yes' : 'No'}</td>
                <td>
                  <button onClick={() => startEdit(s)}>Edit</button>{' '}
                  <button onClick={() => onDelete(s.id)}>Delete</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      ) : (
        <p>No services defined yet.</p>
      )}

      {/* Form */}
      <div style={{ marginTop: '1.5rem' }}>
        <h3>{editingId === null ? 'Add new service' : `Edit service #${editingId}`}</h3>
        <form onSubmit={onSubmit} className="space-y-2">
          <div>
            <label>
              Name:{' '}
              <input
                value={form.name}
                onChange={(e) => onChange('name', e.target.value)}
                required
              />
            </label>
          </div>

          <div>
            <label>
              Description:{' '}
              <input
                value={form.description}
                onChange={(e) => onChange('description', e.target.value)}
              />
            </label>
          </div>

          <div>
            <label>
              Duration (minutes):{' '}
              <input
                type="number"
                value={form.durationMinutes}
                onChange={(e) =>
                  onChange('durationMinutes', parseInt(e.target.value, 10) || 0)
                }
                min={1}
              />
            </label>
          </div>

          <div>
            <label>
              Price (₹):{' '}
              <input
                type="number"
                value={form.priceCents / 100}
                onChange={(e) =>
                  onChange(
                    'priceCents',
                    Math.round(parseFloat(e.target.value || '0') * 100)
                  )
                }
                step="0.01"
                min={0}
              />
            </label>
          </div>

          <div>
            <label>
              Active:{' '}
              <input
                type="checkbox"
                checked={form.active}
                onChange={(e) => onChange('active', e.target.checked)}
              />
            </label>
          </div>

          <div style={{ marginTop: '0.5rem' }}>
            <button type="submit">
              {editingId === null ? 'Create service' : 'Save changes'}
            </button>{' '}
            {editingId !== null && (
              <button type="button" onClick={startCreate}>
                Cancel
              </button>
            )}
          </div>
        </form>
      </div>
    </div>
  );
}
