import React, { useState, useEffect } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import { onEmpleadosChange, onPuestosChange } from '../services/hrService';
import { Users, Briefcase, Loader2 } from 'lucide-react';

const Dashboard = () => {
  const { t } = useLanguage();
  const [stats, setStats] = useState({ employees: 0, positions: 0 });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    let empCount = 0;
    let posCount = 0;
    let empsLoaded = false;
    let posLoaded = false;

    const checkLoading = () => {
      if (empsLoaded && posLoaded) setLoading(false);
    };

    const unsubEmp = onEmpleadosChange((data) => {
      empCount = data.length;
      setStats(prev => ({ ...prev, employees: empCount }));
      empsLoaded = true;
      checkLoading();
    });

    const unsubPos = onPuestosChange((data) => {
      posCount = data.length;
      setStats(prev => ({ ...prev, positions: posCount }));
      posLoaded = true;
      checkLoading();
    });

    return () => {
      unsubEmp();
      unsubPos();
    };
  }, []);

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold text-slate-800">{t('dashboard')}</h1>
      
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {/* KPI Card 1 */}
        <div className="bg-white p-6 rounded-xl shadow-sm border border-slate-100 flex items-center space-x-4">
          <div className="p-3 bg-indigo-50 text-indigo-600 rounded-lg">
            <Users size={24} />
          </div>
          <div>
            <p className="text-sm font-medium text-slate-500">{t('total_employees')}</p>
            <div className="text-2xl font-bold text-slate-800 flex items-center">
              {loading ? <Loader2 className="animate-spin text-slate-400 mt-1" size={20} /> : stats.employees}
            </div>
          </div>
        </div>

        {/* KPI Card 2 */}
        <div className="bg-white p-6 rounded-xl shadow-sm border border-slate-100 flex items-center space-x-4">
          <div className="p-3 bg-indigo-50 text-indigo-600 rounded-lg">
            <Briefcase size={24} />
          </div>
          <div>
            <p className="text-sm font-medium text-slate-500">{t('total_positions')}</p>
            <div className="text-2xl font-bold text-slate-800 flex items-center">
              {loading ? <Loader2 className="animate-spin text-slate-400 mt-1" size={20} /> : stats.positions}
            </div>
          </div>
        </div>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-100 p-6 mt-8">
        <h2 className="text-lg font-medium text-slate-800 mb-4">Actividad Reciente</h2>
        <div className="text-slate-500 flex items-center justify-center h-32 bg-slate-50 rounded-lg border border-dashed border-slate-200">
          No hay actividad reciente registrada.
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
