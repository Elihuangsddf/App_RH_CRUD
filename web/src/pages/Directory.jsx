import React, { useState, useEffect } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import { onPuestosChange, onEmpleadosChange } from '../services/hrService';
import { Loader2, Users } from 'lucide-react';

const Directory = () => {
  const { t } = useLanguage();
  const [positions, setPositions] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    let posLoaded = false;
    let empLoaded = false;

    const checkLoading = () => {
      if (posLoaded && empLoaded) setLoading(false);
    };

    const unsubPos = onPuestosChange(data => { setPositions(data); posLoaded = true; checkLoading(); });
    const unsubEmp = onEmpleadosChange(data => { setEmployees(data); empLoaded = true; checkLoading(); });

    return () => { unsubPos(); unsubEmp(); };
  }, []);

  if (loading) {
    return <div className="p-8 flex justify-center"><Loader2 className="animate-spin text-indigo-600" size={32} /></div>;
  }

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold text-slate-800">{t('directory')}</h1>
      <p className="text-slate-500 mb-6">Relación de puestos, su descripción y los trabajadores asignados a cada uno.</p>

      <div className="space-y-6">
        {positions.length === 0 ? (
          <div className="text-center text-slate-500 bg-white p-8 rounded-xl border border-slate-200">No hay puestos registrados.</div>
        ) : (
          positions.map((pos) => {
            const posEmployees = employees.filter(e => e.puestoId === pos.id);
            
            return (
              <div key={pos.id} className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
                <div className="bg-slate-50 border-b border-slate-200 px-6 py-4">
                  <div className="flex justify-between items-start">
                    <div>
                      <h2 className="text-lg font-bold text-slate-800">{pos.nombre}</h2>
                      <p className="text-sm text-slate-600 mt-1">{pos.descripcion}</p>
                    </div>
                    <span className="bg-white border border-slate-200 text-slate-600 text-xs px-3 py-1 rounded-full shadow-sm font-medium">
                      {pos.departamento}
                    </span>
                  </div>
                </div>
                
                <div className="p-6">
                  <div className="flex items-center space-x-2 mb-4 text-slate-700 font-medium">
                    <Users size={18} className="text-indigo-600" />
                    <h3>Trabajadores ({posEmployees.length})</h3>
                  </div>
                  
                  {posEmployees.length === 0 ? (
                    <p className="text-sm text-slate-400 italic">No hay empleados en este puesto.</p>
                  ) : (
                    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                      {posEmployees.map(emp => (
                        <div key={emp.id} className="flex items-center space-x-3 p-3 bg-white border border-slate-100 rounded-lg shadow-sm">
                          <div className="w-10 h-10 rounded-full bg-indigo-100 flex items-center justify-center text-indigo-700 font-bold">
                            {emp.nombre.charAt(0)}{emp.apellido.charAt(0)}
                          </div>
                          <div>
                            <p className="text-sm font-bold text-slate-800">{emp.nombre} {emp.apellido}</p>
                            <p className="text-xs text-slate-500">{emp.email}</p>
                          </div>
                        </div>
                      ))}
                    </div>
                  )}
                </div>
              </div>
            );
          })
        )}
      </div>
    </div>
  );
};

export default Directory;
