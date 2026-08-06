import React, { useState, useEffect } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import { onEmpleadosChange } from '../services/hrService';
import { Loader2 } from 'lucide-react';

const Overview = () => {
  const { t } = useLanguage();
  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const unsubscribe = onEmpleadosChange((data) => {
      setEmployees(data);
      setLoading(false);
    });
    return () => unsubscribe();
  }, []);

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold text-slate-800">{t('overview')}</h1>
      
      <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
        <div className="px-6 py-4 border-b border-slate-200 bg-slate-50">
          <h2 className="text-lg font-medium text-slate-800">Resumen de Personal Activo</h2>
          <p className="text-sm text-slate-500">Vista general de empleados, sus puestos y departamento asignado.</p>
        </div>

        {loading ? (
          <div className="p-8 flex justify-center"><Loader2 className="animate-spin text-indigo-600" size={32} /></div>
        ) : (
          <div className="overflow-x-auto">
            <table className="min-w-full divide-y divide-slate-200">
              <thead className="bg-slate-50">
                <tr>
                  <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Empleado</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Email</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Puesto</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Departamento (RH)</th>
                </tr>
              </thead>
              <tbody className="bg-white divide-y divide-slate-200">
                {employees.length === 0 ? (
                  <tr><td colSpan="4" className="px-6 py-4 text-center text-slate-500">No hay información disponible</td></tr>
                ) : (
                  employees.map((emp) => (
                    <tr key={emp.id} className="hover:bg-slate-50">
                      <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-slate-900">
                        {emp.nombre} {emp.apellido}
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-slate-500">{emp.email}</td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-slate-700">
                        <span className="bg-indigo-50 text-indigo-700 px-2 py-1 rounded-md text-xs font-medium">
                          {emp.puesto?.nombre || 'Sin Puesto'}
                        </span>
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-slate-500">
                        {emp.puesto?.departamento || 'No Asignado'}
                      </td>
                    </tr>
                  ))
                )}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
};

export default Overview;
