import React, { useState, useEffect } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import { getPuestos, onEmpleadosChange, addEmpleado, updateEmpleado, deleteEmpleado } from '../services/hrService';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import toast from 'react-hot-toast';

const Employees = () => {
  const { t } = useLanguage();
  const [employees, setEmployees] = useState([]);
  const [positions, setPositions] = useState([]);
  const [loading, setLoading] = useState(true);
  
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [formData, setFormData] = useState({ nombre: '', apellido: '', email: '', puestoId: '' });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    // Load positions for the select dropdown
    getPuestos().then(pos => setPositions(pos));

    // Listen to employees in real-time
    const unsubscribe = onEmpleadosChange((data) => {
      setEmployees(data);
      setLoading(false);
    });

    return () => unsubscribe();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingId) {
        await updateEmpleado(editingId, formData);
        toast.success('Empleado actualizado correctamente');
      } else {
        await addEmpleado(formData);
        toast.success('Empleado agregado correctamente');
      }
      setIsModalOpen(false);
      setFormData({ nombre: '', apellido: '', email: '', puestoId: '' });
      setEditingId(null);
    } catch (error) {
      toast.error('Error al guardar el empleado');
    }
  };

  const handleEdit = (emp) => {
    setFormData({ nombre: emp.nombre || '', apellido: emp.apellido || '', email: emp.email || '', puestoId: emp.puestoId || '' });
    setEditingId(emp.id);
    setIsModalOpen(true);
  };

  const handleDelete = async (id) => {
    if (window.confirm('¿Seguro que deseas eliminar este empleado?')) {
      try {
        await deleteEmpleado(id);
        toast.success('Empleado eliminado');
      } catch (error) {
        toast.error('Error al eliminar el empleado');
      }
    }
  };

  if (loading) return <div className="p-8 text-center text-slate-500">Cargando datos...</div>;

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-2xl font-bold text-slate-800">{t('employees')}</h1>
        <button 
          onClick={() => { setEditingId(null); setFormData({ nombre: '', apellido: '', email: '', puestoId: '' }); setIsModalOpen(true); }}
          className="bg-indigo-600 hover:bg-indigo-700 text-white px-4 py-2 rounded-lg flex items-center space-x-2 transition-colors"
        >
          <Plus size={18} />
          <span>{t('add_employee')}</span>
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
        <table className="min-w-full divide-y divide-slate-200">
          <thead className="bg-slate-50">
            <tr>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Nombre Completo</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Email</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Puesto</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Departamento</th>
              <th className="px-6 py-3 text-right text-xs font-medium text-slate-500 uppercase tracking-wider">Acciones</th>
            </tr>
          </thead>
          <tbody className="bg-white divide-y divide-slate-200">
            {employees.length === 0 ? (
              <tr><td colSpan="5" className="px-6 py-4 text-center text-slate-500">No hay empleados registrados</td></tr>
            ) : (
              employees.map((emp) => (
                <tr key={emp.id} className="hover:bg-slate-50 transition-colors">
                  <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-slate-900">{emp.nombre} {emp.apellido}</td>
                  <td className="px-6 py-4 whitespace-nowrap text-sm text-slate-500">{emp.email}</td>
                  <td className="px-6 py-4 whitespace-nowrap text-sm text-slate-500">{emp.puesto?.nombre || 'Sin Puesto'}</td>
                  <td className="px-6 py-4 whitespace-nowrap text-sm text-slate-500">{emp.puesto?.departamento || 'N/A'}</td>
                  <td className="px-6 py-4 whitespace-nowrap text-right text-sm font-medium space-x-3">
                    <button onClick={() => handleEdit(emp)} className="text-indigo-600 hover:text-indigo-900"><Edit2 size={18} /></button>
                    <button onClick={() => handleDelete(emp.id)} className="text-red-600 hover:text-red-900"><Trash2 size={18} /></button>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>

      {isModalOpen && (
        <div className="fixed inset-0 bg-slate-900/50 flex items-center justify-center z-50">
          <div className="bg-white rounded-xl shadow-xl w-full max-w-md p-6">
            <h2 className="text-xl font-bold mb-4">{editingId ? 'Editar Empleado' : 'Nuevo Empleado'}</h2>
            <form onSubmit={handleSubmit} className="space-y-4">
              <div className="grid grid-cols-2 gap-4">
                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">Nombre</label>
                  <input required type="text" value={formData.nombre} onChange={e => setFormData({...formData, nombre: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2" />
                </div>
                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">Apellido</label>
                  <input required type="text" value={formData.apellido} onChange={e => setFormData({...formData, apellido: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2" />
                </div>
              </div>
              <div>
                <label className="block text-sm font-medium text-slate-700 mb-1">Email</label>
                <input required type="email" value={formData.email} onChange={e => setFormData({...formData, email: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2" />
              </div>
              <div>
                <label className="block text-sm font-medium text-slate-700 mb-1">Puesto</label>
                <select required value={formData.puestoId} onChange={e => setFormData({...formData, puestoId: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2">
                  <option value="">Seleccione un puesto</option>
                  {positions.map(pos => <option key={pos.id} value={pos.id}>{pos.nombre}</option>)}
                </select>
              </div>
              <div className="flex justify-end space-x-3 mt-6">
                <button type="button" onClick={() => setIsModalOpen(false)} className="px-4 py-2 text-slate-600 hover:bg-slate-100 rounded-lg">Cancelar</button>
                <button type="submit" className="bg-indigo-600 hover:bg-indigo-700 text-white px-4 py-2 rounded-lg">Guardar</button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default Employees;
