import { initializeApp } from "firebase/app";
import { getFirestore } from "firebase/firestore";

// Your web app's Firebase configuration
const firebaseConfig = {
  apiKey: "AIzaSyD_-Csq4lgH7ZjeE0DSvStf1svw_GpvsRY",
  authDomain: "elihuangper-b1223.firebaseapp.com",
  projectId: "elihuangper-b1223",
  storageBucket: "elihuangper-b1223.firebasestorage.app",
  messagingSenderId: "526971682866",
  appId: "1:526971682866:web:23346cecc2077416673c2b"
};

// Initialize Firebase
export const app = initializeApp(firebaseConfig);
export const db = getFirestore(app);
