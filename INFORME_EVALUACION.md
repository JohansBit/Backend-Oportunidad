# Informe de evaluación: aplicación móvil DSY1105

**Repositorio:** JohansBit/Backend-Oportunidad  
**Fecha de revisión:** 22-11-2026  
**Tipo de proyecto revisado:** backend Spring Boot para oportunidades

## 1. Resumen ejecutivo

El repositorio contiene actualmente un backend desarrollado con Spring Boot, pero no contiene una aplicación móvil en Kotlin/Jetpack Compose ni todos los elementos requeridos para la Evaluación Parcial 4. Por lo anterior, el proyecto no debe considerarse entregable completo hasta incorporar el frontend móvil y el resto de evidencias solicitadas.

## 2. Estado real del proyecto

| Requisito | Estado detectado | Evidencia |
|---|---|---|
| Backend Spring Boot | Implementado parcialmente | Controladores, servicios y repositorios JPA |
| Base de datos activa | Implementado | H2 persistente en `./data/oportunidadesdb` |
| CRUD de oportunidades | Implementado parcialmente | GET, POST, PUT y DELETE disponibles |
| Aplicación móvil | No detectada | No hay proyecto Android/Kotlin |
| Jetpack Compose | No detectada | No hay módulos ni archivos Gradle |
| API externa con Retrofit | No detectada | No existe proyecto móvil ni cliente Retrofit |
| Pruebas unitarias >=80% | No cumplido | Solo existe una prueba de carga de contexto |
| APK firmado | No detectado | No existen archivos APK ni keystore `.jks` |
| README técnico | No existe | Falta el archivo README de entrega |
| Evidencia de Trello | No disponible | No se encuentra evidencia en el repositorio |

## 3. Pauta de evaluación

| Indicador | Ponderación | Estado estimado | Resultado máximo posible | Justificación |
|---|---:|---|---:|---|
| IE 3.1.1 App móvil, pantallas, formularios y navegación | 15% | No logrado | 0% | No existe proyecto Android ni interfaz móvil |
| IE 3.1.2 Microservicios, base de datos y endpoints | 15% | Incipiente/Aceptable | 30%-60% | Existe un backend funcional parcialmente, pero faltan validaciones y pruebas completas |
| IE 3.1.3 Integración móvil con CRUD | 15% | No logrado | 0% | No existe aplicación móvil que consume los endpoints |
| IE 3.1.4 Consumo de API externa | 15% | No logrado | 0% | No existe integración mediante Retrofit |
| IE 3.2.1 Pruebas unitarias >=80% | 15% | No logrado | 0% | Solo existe `contextLoads()`; no hay pruebas de lógica |
| IE 3.3.1 APK firmado y configuración | 10% | No logrado | 0% | No hay APK, `.jks` ni configuración de firma |
| IE 3.3.2 GitHub y Trello | 15% | Incipiente | 30% | El repositorio evidencia control de código, pero no se aportó evidencia de Trello ni distribución técnica |
| **Total estimado actual** | **100%** | **No entregado completamente** | — | — |

## 4. Análisis del backend

### Endpoints propios identificados

| Método | Endpoint | Función |
|---|---|---|
| GET | `/api/oportunidades` | Lista todas las oportunidades |
| GET | `/api/oportunidades/{id}` | Busca una oportunidad por ID |
| POST | `/api/oportunidades` | Crea una oportunidad |
| PUT | `/api/oportunidades/{id}?solicitanteId={id}` | Actualiza una oportunidad |
| DELETE | `/api/oportunidades/{id}?solicitanteId={id}` | Elimina una oportunidad |
| GET | `/api/usuarios` | Lista usuarios |
| POST | `/api/usuarios/registro` | Registra un usuario |
| POST | `/api/usuarios/login` | Autentica un usuario |
| PUT | `/api/usuarios/{id}/rol?nuevoRol={rol}&adminId={id}` | Cambia el rol de un usuario |

### Aspectos positivos

- El backend usa Spring Boot y JPA.
- La base H2 está configurada.
- Se implementan operaciones de crear, listar, actualizar y eliminar oportunidades.
- Existe control básico de autorización para actualizar responsables y eliminar.
- Los controladores permiten solicitudes desde cualquier origen con CORS.
- Se corrigió un import incorrecto en `OportunidadController`.

### Observaciones técnicas pendientes

- Agregar validaciones con Jakarta Validation, como `@NotBlank`, `@NotNull` y `@Valid`.
- Centralizar el manejo de errores para evitar respuestas inconsistentes.
- Revisar campos requeridos y no aceptar datos incompletos.
- Añadir pruebas del servicio y del controlador, incluyendo casos de éxito y autorización.
- Verificar que una actualización no permita sobrescribir identificadores o datos internos fuera del alcance.
- Documentar los modelos JSON utilizados por el frontend.

## 5. Requisitos de la aplicación móvil pendientes

El proyecto móvil debe incluir:

- Pantallas visuales completas desarrolladas con Jetpack Compose.
- Navegación funcional entre inicio, listado, detalle, creación y edición.
- Formularios con validaciones visuales y mensajes de error.
- Operaciones CRUD mediante Retrofit:
  - obtener lista;
  - obtener detalle;
  - crear;
  - actualizar;
  - eliminar.
- Estados de carga, éxito y error.
- Gestión de configuración de red y base URL del backend.
- Uso de un emulador o dispositivo físico para demostración.

## 6. API externa

El proyecto todavía no consume una API externa. Debe incorporarse una API pública o autorizada y mostrar su información en una pantalla o flujo de la app sin interferir con las operaciones locales.

Elementos obligatorios:

- Cliente Retrofit configurado.
- DTO o modelos de respuesta.
- Llamada asíncrona desde ViewModel o Repository.
- Manejo de errores y estado de carga.
- Presentación visual de los datos obtenidos.

## 7. Plan mínimo para completar la entrega

1. Crear el proyecto Android con Kotlin y Jetpack Compose.
2. Diseñar las pantallas y definir la navegación.
3. Añadir Retrofit y los modelos correspondientes al backend.
4. Integrar las operaciones CRUD del microservicio.
5. Incorporar la API externa y mostrar sus datos.
6. Completar pruebas unitarias de ViewModel y Repository hasta superar el 80% de lógica.
7. Implementar validaciones y manejo de errores.
8. Configurar una firma `.jks` en Gradle y generar el APK firmado.
9. Evidenciar commits individuales y tareas distribuidas en Trello.
10. Crear el README final con las instrucciones y capturas solicitadas.

## 8. Entrega requerida

### En el repositorio público

- Código fuente del backend.
- Código fuente de la app móvil.
- Archivo APK firmado.
- Keystore `.jks`.
- Configuración técnica de firma en Gradle.
- Evidencias de Trello.
- README con:
  - nombre del proyecto;
  - integrantes;
  - funcionalidades;
  - endpoints propios;
  - endpoint de la API externa;
  - pasos de ejecución;
  - ubicación de APK y keystore;
  - capturas técnicas.

### En AVA

- Activación individual con nombre, apellido y número de equipo.
- Nombre de la aplicación o contexto.
- Código fuente desarrollado.
- APK y elementos solicitados.
- Entrega realizada por un integrante del equipo dentro del plazo.

## 9. Conclusión

Actualmente existe una base backend utilizable, pero faltan la aplicación móvil, la integración con esa app, la API externa, las pruebas del 80%, el APK firmado, el README y la evidencia colaborativa completa. La defensa solo debe realizarse después de que el proyecto pueda ejecutarse sin errores y demuestre el flujo completo desde Android hasta Spring Boot.
