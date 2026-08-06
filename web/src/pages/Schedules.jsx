import React, { useState, useEffect } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import { onEmpleadosChange } from '../services/hrService';
import { Loader2, Clock, CheckCircle2 } from 'lucide-react';

const Schedules = () => {
  const { t } = useLanguage();
  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(true);
  
  // Local state for schedules (Not saved to Firebase)
  const [localSchedules, setLocalSchedules] = useState({});

  useEffect(() => {
    const unsubscribe = onEmpleadosChange((data) => {
      setEmployees(data);
      setLoading(false);
    });
    return () => unsubscribe();
  }, []);

  const handleScheduleChange = (empId, field, value) => {
    setLocalSchedules(prev => ({
      ...prev,
      [empId]: {
        ...prev[empId],
        [field]: value
      }
    }));
  };

  if (loading) return <div className="p-8 flex justify-center"><Loader2 className="animate-spin text-indigo-600" size={32} /></div>;

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold text-slate-800">{t('schedules')}</h1>
      
      <div className="bg-yellow-50 border-l-4 border-yellow-400 p-4 rounded-r-lg mb-6">
        <div className="flex">
          <div className="ml-3">
            <h3 className="text-sm font-medium text-yellow-800">Asigne Horario</h3>
            
          </div>
        </div>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
        <table className="min-w-full divide-y divide-slate-200">
          <thead className="bg-slate-50">
            <tr>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Empleado</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Puesto</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Días Laborales</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider">Horario</th>
              <th className="px-6 py-3 text-center text-xs font-medium text-slate-500 uppercase tracking-wider">Estado</th>
            </tr>
          </thead>
          <tbody className="bg-white divide-y divide-slate-200">
            {employees.length === 0 ? (
              <tr><td colSpan="5" className="px-6 py-4 text-center text-slate-500">No hay empleados registrados</td></tr>
            ) : (
              employees.map((emp) => {
                const schedule = localSchedules[emp.id] || { dias: '', horas: '' };
                const isAssigned = schedule.dias !== '' && schedule.horas !== '';

                return (
                  <tr key={emp.id} className="hover:bg-slate-50">
                    <td className="px-6 py-4 whitespace-nowrap">
                      <div className="text-sm font-bold text-slate-900">{emp.nombre} {emp.apellido}</div>
                      <div className="text-xs text-slate-500">{emp.email}</div>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap">
                      <span className="bg-slate-100 text-slate-700 px-2 py-1 rounded-md text-xs font-medium">
                        {emp.puesto?.nombre || 'Sin Puesto'}
                      </span>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap">
                      <select 
                        value={schedule.dias}
                        onChange={(e) => handleScheduleChange(emp.id, 'dias', e.target.value)}
                        className="text-sm border border-slate-300 rounded-md p-1.5 focus:ring-2 focus:ring-indigo-500 outline-none w-full"
                      >
                        <option value="">Seleccionar días...</option>
                        <option value="Lunes a Viernes">Lunes a Viernes</option>
                        <option value="Lunes a Sábado">Lunes a Sábado</option>
                        <option value="Fines de Semana">Fines de Semana</option>
                        <option value="Turno Rotativo">Turno Rotativo</option>
                      </select>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap">
                      <select 
                        value={schedule.horas}
                        onChange={(e) => handleScheduleChange(emp.id, 'horas', e.target.value)}
                        className="text-sm border border-slate-300 rounded-md p-1.5 focus:ring-2 focus:ring-indigo-500 outline-none w-full"
                      >
                        <option value="">Seleccionar horas...</option>
                        <option value="09:00 AM - 05:00 PM">09:00 AM - 05:00 PM</option>
                        <option value="08:00 AM - 04:00 PM">08:00 AM - 04:00 PM</option>
                        <option value="02:00 PM - 10:00 PM">02:00 PM - 10:00 PM</option>
                        <option value="10:00 PM - 06:00 AM">10:00 PM - 06:00 AM</option>
                      </select>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap text-center">
                      {isAssigned ? (
                        <span className="inline-flex items-center text-emerald-600 bg-emerald-50 px-2 py-1 rounded-full text-xs font-bold">
                          <CheckCircle2 size={14} className="mr-1" /> Asignado
                        </span>
                      ) : (
                        <span className="inline-flex items-center text-slate-400 bg-slate-100 px-2 py-1 rounded-full text-xs font-medium">
                          <Clock size={14} className="mr-1" /> Pendiente
                        </span>
                      )}
                    </td>
                  </tr>
                );
              })
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default Schedules;
