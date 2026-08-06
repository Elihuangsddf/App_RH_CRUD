import React from 'react';
import { useLanguage } from '../../contexts/LanguageContext';
import { LogOut } from 'lucide-react';

const Topbar = () => {
  const { language, setLanguage, t } = useLanguage();

  return (
    <header className="bg-white border-b border-slate-200 h-16 flex items-center justify-between px-6">
      <h2 className="text-lg font-medium text-slate-800">{t('welcome')}</h2>
      
      <div className="flex items-center space-x-4">
        <select
          value={language}
          onChange={(e) => setLanguage(e.target.value)}
          className="border border-slate-300 rounded-md py-1 px-2 text-sm focus:outline-none focus:ring-2 focus:ring-indigo-500"
        >
          <option value="ES">🇪🇸 ES</option>
          <option value="EN">🇺🇸 EN</option>
        </select>

        <button className="flex items-center space-x-2 text-slate-600 hover:text-red-600 transition-colors">
          <LogOut size={18} />
          <span className="text-sm font-medium">{t('logout')}</span>
        </button>
      </div>
    </header>
  );
};

export default Topbar;
