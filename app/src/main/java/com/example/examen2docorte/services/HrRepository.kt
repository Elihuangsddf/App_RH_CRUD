package com.example.examen2docorte.services

import com.example.examen2docorte.models.Empleado
import com.example.examen2docorte.models.Puesto
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.launch

// =====================================================================
// HrRepository — Capa de servicios conectada a Firebase Firestore
// Colecciones:
//   /puestos   → documentos de Puesto
//   /empleados → documentos de Empleado
// =====================================================================

class HrRepository {

    private val db: FirebaseFirestore = Firebase.firestore
    private val puestosRef = db.collection("puestos")
    private val empleadosRef = db.collection("empleados")

    // ─── Datos iniciales mock de Puestos (se usan como fallback si Firestore está vacío) ───
    private val mockPuestos = listOf(
        Puesto("1", "Desarrollador Android", "Desarrollo de apps móviles Android", "Tecnología"),
        Puesto("2", "Analista de RH", "Gestión del talento y reclutamiento", "Recursos Humanos"),
        Puesto("3", "Gerente de Proyectos", "Coordinación de proyectos estratégicos", "Dirección"),
        Puesto("4", "Diseñador UI/UX", "Diseño de interfaces modernas", "Tecnología"),
        Puesto("5", "Contador General", "Control y registro contable", "Finanzas")
    )

    // ─────────────────────────────────────────────────────────
    // PUESTOS — Flow y CRUD
    // ─────────────────────────────────────────────────────────

    /** Obtiene los puestos como una lista única (usado para inicializar Empleados) */
    suspend fun getPuestos(): Result<List<Puesto>> {
        return try {
            val snapshot = puestosRef.get().await()
            if (snapshot.isEmpty) {
                Result.success(emptyList())
            } else {
                val puestos = snapshot.documents.mapNotNull { doc ->
                    Puesto(
                        id = doc.id,
                        nombre = doc.getString("nombre") ?: "",
                        descripcion = doc.getString("descripcion") ?: "",
                        departamento = doc.getString("departamento") ?: ""
                    )
                }
                Result.success(puestos)
            }
        } catch (e: Exception) {
            Result.success(emptyList())
        }
    }

    /** Escucha los cambios en Puestos en tiempo real */
    fun getPuestosFlow(): Flow<Result<List<Puesto>>> = callbackFlow {
        val listener = puestosRef
            .orderBy("nombre")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }
                if (snapshot == null || snapshot.isEmpty) {
                    trySend(Result.success(emptyList()))
                    return@addSnapshotListener
                }
                
                val puestos = snapshot.documents.mapNotNull { doc ->
                    Puesto(
                        id = doc.id,
                        nombre = doc.getString("nombre") ?: "",
                        descripcion = doc.getString("descripcion") ?: "",
                        departamento = doc.getString("departamento") ?: ""
                    )
                }
                trySend(Result.success(puestos))
            }
        awaitClose { listener.remove() }
    }

    suspend fun addPuesto(puesto: Puesto): Result<Unit> {
        return try {
            val data = mapOf(
                "nombre" to puesto.nombre,
                "descripcion" to puesto.descripcion,
                "departamento" to puesto.departamento
            )
            puestosRef.add(data).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updatePuesto(puesto: Puesto): Result<Unit> {
        return try {
            val data = mapOf(
                "nombre" to puesto.nombre,
                "descripcion" to puesto.descripcion,
                "departamento" to puesto.departamento
            )
            puestosRef.document(puesto.id).update(data).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deletePuesto(puestoId: String): Result<Unit> {
        return try {
            puestosRef.document(puestoId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ─────────────────────────────────────────────────────────
    // EMPLEADOS — Flow y CRUD
    // ─────────────────────────────────────────────────────────

    fun getEmpleadosFlow(): Flow<Result<List<Empleado>>> = callbackFlow {
        // En cada cambio de empleados, volver a leer los puestos para hacer el join.
        // Como alternativa a combine(), esto es simple y efectivo para la escala actual.
        val listener = empleadosRef
            .orderBy("nombre")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }
                
                // Lanzar corrutina para esperar a obtener los puestos más recientes
                launch {
                    val puestos = try {
                        getPuestos().getOrDefault(mockPuestos)
                    } catch (e: Exception) {
                        mockPuestos
                    }
                    val puestosMap = puestos.associateBy { it.id }

                    val empleados = snapshot?.documents?.mapNotNull { doc ->
                        val puestoId = doc.getString("puestoId") ?: ""
                        Empleado(
                            id = doc.id,
                            nombre = doc.getString("nombre") ?: "",
                            apellido = doc.getString("apellido") ?: "",
                            email = doc.getString("email") ?: "",
                            puestoId = puestoId,
                            puesto = puestosMap[puestoId]
                        )
                    } ?: emptyList()
                    trySend(Result.success(empleados))
                }
            }
        awaitClose { listener.remove() }
    }

    suspend fun addEmpleado(empleado: Empleado): Result<Unit> {
        return try {
            val data = mapOf(
                "nombre" to empleado.nombre,
                "apellido" to empleado.apellido,
                "email" to empleado.email,
                "puestoId" to empleado.puestoId
            )
            empleadosRef.add(data).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateEmpleado(empleado: Empleado): Result<Unit> {
        return try {
            val data = mapOf(
                "nombre" to empleado.nombre,
                "apellido" to empleado.apellido,
                "email" to empleado.email,
                "puestoId" to empleado.puestoId
            )
            empleadosRef.document(empleado.id).update(data).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteEmpleado(empleadoId: String): Result<Unit> {
        return try {
            empleadosRef.document(empleadoId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
