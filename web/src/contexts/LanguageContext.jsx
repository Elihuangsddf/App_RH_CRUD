import React, { createContext, useContext, useState } from 'react';

const LanguageContext = createContext();

const translations = {
  ES: {
    overview: 'Resumen General',
    directory: 'Directorio',
    management: 'Gestión (CRUD)',
    schedules: 'Horarios',
    login: 'Iniciar Sesión',
    logout: 'Cerrar Sesión',
    welcome: 'Bienvenido al Portal de RH'
  },
  EN: {
    overview: 'Overview',
    directory: 'Directory',
    management: 'Management (CRUD)',
    schedules: 'Schedules',
    login: 'Login',
    logout: 'Logout',
    welcome: 'Welcome to HR Portal'
  }
};

export const LanguageProvider = ({ children }) => {
  const [language, setLanguage] = useState('ES');

  const t = (key) => translations[language][key] || key;

  return (
    <LanguageContext.Provider value={{ language, setLanguage, t }}>
      {children}
    </LanguageContext.Provider>
  );
};

export const useLanguage = () => useContext(LanguageContext);
