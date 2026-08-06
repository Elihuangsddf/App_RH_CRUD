import { 
  collection, doc, getDocs, addDoc, updateDoc, 
  deleteDoc, onSnapshot, query, orderBy 
} from "firebase/firestore";
import { db } from "../config/firebaseConfig";

// ─── PUESTOS ──────────────────────────────────────────

// Leer todos los puestos (una sola vez)
export async function getPuestos() {
  const snapshot = await getDocs(collection(db, "puestos"));
  return snapshot.docs.map(doc => ({
    id: doc.id,          // ← el ID es el documentId, NO un campo interno
    ...doc.data()        // nombre, descripcion, departamento
  }));
}

// Escuchar puestos en tiempo real
export function onPuestosChange(callback) {
  const q = query(collection(db, "puestos"), orderBy("nombre"));
  return onSnapshot(q, snapshot => {
    const puestos = snapshot.docs.map(doc => ({
      id: doc.id,
      ...doc.data()
    }));
    callback(puestos);
  });
}

// ─── EMPLEADOS ────────────────────────────────────────

// Escuchar empleados en tiempo real (con join de puestos)
export function onEmpleadosChange(callback) {
  const q = query(collection(db, "empleados"), orderBy("nombre"));
  return onSnapshot(q, async snapshot => {
    // Traer puestos para hacer el join
    const puestos = await getPuestos();
    const puestosMap = Object.fromEntries(puestos.map(p => [p.id, p]));

    const empleados = snapshot.docs.map(doc => ({
      id: doc.id,
      ...doc.data(),     // nombre, apellido, email, puestoId
      puesto: puestosMap[doc.data().puestoId] || null  // join
    }));
    callback(empleados);
  });
}

// ─── CRUD PUESTOS ─────────────────────────────────────

export async function addPuesto(data) {
  // data = { nombre, descripcion, departamento }
  return await addDoc(collection(db, "puestos"), data);
}

export async function updatePuesto(id, data) {
  return await updateDoc(doc(db, "puestos", id), data);
}

export async function deletePuesto(id) {
  return await deleteDoc(doc(db, "puestos", id));
}

// ─── CRUD EMPLEADOS ───────────────────────────────────

export async function addEmpleado(data) {
  // data = { nombre, apellido, email, puestoId }
  return await addDoc(collection(db, "empleados"), data);
}

export async function updateEmpleado(id, data) {
  return await updateDoc(doc(db, "empleados", id), data);
}

export async function deleteEmpleado(id) {
  return await deleteDoc(doc(db, "empleados", id));
}
