import React from 'react';
import { NavLink } from 'react-router-dom';
import { useLanguage } from '../../contexts/LanguageContext';
import { LayoutDashboard, Users, Database, CalendarDays } from 'lucide-react';

const Sidebar = () => {
  const { t } = useLanguage();

  const navItems = [
    { to: '/', icon: <LayoutDashboard size={20} />, label: t('overview') },
    { to: '/directory', icon: <Users size={20} />, label: t('directory') },
    { to: '/management', icon: <Database size={20} />, label: t('management') },
    { to: '/schedules', icon: <CalendarDays size={20} />, label: t('schedules') }
  ];

  return (
    <div className="w-64 bg-white border-r border-slate-200 h-screen flex flex-col">
      <div className="p-6 border-b border-slate-200">
        <h1 className="text-2xl font-bold text-indigo-600">HR Portal</h1>
      </div>
      <nav className="flex-1 p-4 space-y-2">
        {navItems.map((item) => (
          <NavLink
            key={item.to}
            to={item.to}
            className={({ isActive }) =>
              `flex items-center space-x-3 px-4 py-3 rounded-lg transition-colors ${
                isActive
                  ? 'bg-indigo-50 text-indigo-600 font-medium'
                  : 'text-slate-600 hover:bg-slate-50'
              }`
            }
          >
            {item.icon}
            <span>{item.label}</span>
          </NavLink>
        ))}
      </nav>
    </div>
  );
};

export default Sidebar;
