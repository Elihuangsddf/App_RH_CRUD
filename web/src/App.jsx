import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { Toaster } from 'react-hot-toast';
import MainLayout from './components/layout/MainLayout';
import Overview from './pages/Overview';
import Directory from './pages/Directory';
import Management from './pages/Management';
import Schedules from './pages/Schedules';

function App() {
  return (
    <>
      <Toaster position="top-right" />
      <BrowserRouter>
        <Routes>
          <Route path="/" element={<MainLayout />}>
            <Route index element={<Overview />} />
            <Route path="directory" element={<Directory />} />
            <Route path="management" element={<Management />} />
            <Route path="schedules" element={<Schedules />} />
          </Route>
        </Routes>
      </BrowserRouter>
    </>
  );
}

export default App;
