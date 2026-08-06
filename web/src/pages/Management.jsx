import React, { useState } from 'react';
import { useLanguage } from '../contexts/LanguageContext';
import Employees from './Employees';
import Positions from './Positions';

const Management = () => {
  const { t } = useLanguage();
  const [activeTab, setActiveTab] = useState('employees');

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold text-slate-800">{t('management')}</h1>
      <p className="text-slate-500">Administra la base de datos de Empleados y Puestos.</p>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
        {/* Tabs */}
        <div className="flex border-b border-slate-200 bg-slate-50">
          <button
            onClick={() => setActiveTab('employees')}
            className={`flex-1 py-4 text-sm font-medium text-center transition-colors ${
              activeTab === 'employees' 
                ? 'text-indigo-600 border-b-2 border-indigo-600 bg-white' 
                : 'text-slate-500 hover:text-slate-700 hover:bg-slate-100'
            }`}
          >
            Gestión de Empleados
          </button>
          <button
            onClick={() => setActiveTab('positions')}
            className={`flex-1 py-4 text-sm font-medium text-center transition-colors ${
              activeTab === 'positions' 
                ? 'text-indigo-600 border-b-2 border-indigo-600 bg-white' 
                : 'text-slate-500 hover:text-slate-700 hover:bg-slate-100'
            }`}
          >
            Gestión de Puestos
          </button>
        </div>

        {/* Tab Content */}
        <div className="p-6">
          {activeTab === 'employees' ? <Employees /> : <Positions />}
        </div>
      </div>
    </div>
  );
};

export default Management;
