import React, { useState, useEffect } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import { onPuestosChange, addPuesto, updatePuesto, deletePuesto } from '../services/hrService';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import toast from 'react-hot-toast';

const Positions = () => {
  const { t } = useLanguage();
  const [positions, setPositions] = useState([]);
  const [loading, setLoading] = useState(true);
  
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [formData, setFormData] = useState({ nombre: '', descripcion: '', departamento: '' });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    const unsubscribe = onPuestosChange((data) => {
      setPositions(data);
      setLoading(false);
    });
    return () => unsubscribe();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingId) {
        await updatePuesto(editingId, formData);
        toast.success('Puesto actualizado correctamente');
      } else {
        await addPuesto(formData);
        toast.success('Puesto agregado correctamente');
      }
      setIsModalOpen(false);
      setFormData({ nombre: '', descripcion: '', departamento: '' });
      setEditingId(null);
    } catch (error) {
      toast.error('Error al guardar el puesto');
    }
  };

  const handleEdit = (pos) => {
    setFormData({ nombre: pos.nombre || '', descripcion: pos.descripcion || '', departamento: pos.departamento || '' });
    setEditingId(pos.id);
    setIsModalOpen(true);
  };

  const handleDelete = async (id) => {
    if (window.confirm('¿Seguro que deseas eliminar este puesto?')) {
      try {
        await deletePuesto(id);
        toast.success('Puesto eliminado');
      } catch (error) {
        toast.error('Error al eliminar el puesto');
      }
    }
  };

  if (loading) return <div className="p-8 text-center text-slate-500">Cargando datos...</div>;

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-2xl font-bold text-slate-800">{t('positions')}</h1>
        <button 
          onClick={() => { setEditingId(null); setFormData({ nombre: '', descripcion: '', departamento: '' }); setIsModalOpen(true); }}
          className="bg-indigo-600 hover:bg-indigo-700 text-white px-4 py-2 rounded-lg flex items-center space-x-2 transition-colors"
        >
          <Plus size={18} />
          <span>+ Nuevo Puesto</span>
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {positions.length === 0 ? (
          <div className="col-span-full text-center py-8 text-slate-500">No hay puestos registrados</div>
        ) : (
          positions.map((pos) => (
            <div key={pos.id} className="bg-white p-6 rounded-xl shadow-sm border border-slate-200">
              <div className="flex justify-between items-start mb-2">
                <h3 className="text-lg font-bold text-slate-800">{pos.nombre}</h3>
                <span className="inline-block bg-slate-100 text-slate-600 text-xs px-2 py-1 rounded-full">{pos.departamento}</span>
              </div>
              <p className="text-sm text-slate-600 mb-4">{pos.descripcion}</p>
              <div className="flex justify-end space-x-3 border-t border-slate-100 pt-4">
                <button onClick={() => handleEdit(pos)} className="text-indigo-600 hover:text-indigo-900"><Edit2 size={18} /></button>
                <button onClick={() => handleDelete(pos.id)} className="text-red-600 hover:text-red-900"><Trash2 size={18} /></button>
              </div>
            </div>
          ))
        )}
      </div>

      {isModalOpen && (
        <div className="fixed inset-0 bg-slate-900/50 flex items-center justify-center z-50">
          <div className="bg-white rounded-xl shadow-xl w-full max-w-md p-6">
            <h2 className="text-xl font-bold mb-4">{editingId ? 'Editar Puesto' : 'Nuevo Puesto'}</h2>
            <form onSubmit={handleSubmit} className="space-y-4">
              <div>
                <label className="block text-sm font-medium text-slate-700 mb-1">Nombre del Puesto</label>
                <input required type="text" value={formData.nombre} onChange={e => setFormData({...formData, nombre: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2" />
              </div>
              <div>
                <label className="block text-sm font-medium text-slate-700 mb-1">Departamento</label>
                <input required type="text" value={formData.departamento} onChange={e => setFormData({...formData, departamento: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2" />
              </div>
              <div>
                <label className="block text-sm font-medium text-slate-700 mb-1">Descripción</label>
                <textarea required rows="3" value={formData.descripcion} onChange={e => setFormData({...formData, descripcion: e.target.value})} className="w-full border border-slate-300 rounded-lg px-3 py-2"></textarea>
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

export default Positions;
