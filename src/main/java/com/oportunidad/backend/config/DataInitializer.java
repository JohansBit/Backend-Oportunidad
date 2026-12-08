package com.oportunidad.backend.config;

import com.oportunidad.backend.Model.OportunidadModel;
import com.oportunidad.backend.Model.UsuarioModel;
import com.oportunidad.backend.Repository.OportunidadRepository;
import com.oportunidad.backend.Repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarDatosIniciales(UsuarioRepository usuarioRepository, OportunidadRepository oportunidadRepository) {
        return args -> {
            if (usuarioRepository.count() == 0) {
                usuarioRepository.save(UsuarioModel.builder()
                        .nombre("Supervisor Comercial")
                        .correo("supervisor@duoc.cl")
                        .clave("123456")
                        .direccion("Sede Puente Alto")
                        .rol("SUPERVISOR")
                        .build());

                usuarioRepository.save(UsuarioModel.builder()
                        .nombre("Juan Ejecutivo")
                        .correo("juan@duocuc")
                        .clave("123456")
                        .direccion("Santiago")
                        .rol("EJECUTIVO")
                        .build());
            }

            if (oportunidadRepository.count() == 0) {
                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Feria Tecnológica B2B")
                        .tipo("Evento corporativo")
                        .descripcion("Activación de marca y stands corporativos en feria de software.")
                        .fuente("Código QR")
                        .prioridad("Alta")
                        .potencial("Alto")
                        .estado("Participación confirmada")
                        .observaciones("Stand principal reservado.")
                        .organizacion("TechCorp S.A.")
                        .contacto("Carlos Mena - 987654321")
                        .resultadoActivacion("Exitosa")
                        .proximasAcciones("Enviar contrato firmado")
                        .responsableNombre("Supervisor Comercial")
                        .fechaDeteccion(LocalDateTime.now().minusDays(10))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Seminario de Innovación Municipal")
                        .tipo("Actividad municipal")
                        .descripcion("Presentación de soluciones móviles para la municipalidad.")
                        .fuente("Sitio web")
                        .prioridad("Media")
                        .potencial("Medio")
                        .estado("Propuesta enviada")
                        .observaciones("Esperando revisión de presupuesto.")
                        .organizacion("Municipalidad de Puente Alto")
                        .contacto("Ana Soto - 912345678")
                        .resultadoActivacion("Pendiente")
                        .proximasAcciones("Llamar el miércoles")
                        .responsableNombre("Juan Ejecutivo")
                        .fechaDeteccion(LocalDateTime.now().minusDays(8))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Expo Logística y Retail")
                        .tipo("Feria empresarial")
                        .descripcion("Exhibición de sistema de gestión de oportunidades para retail.")
                        .fuente("Redes sociales")
                        .prioridad("Alta")
                        .potencial("Alto")
                        .estado("En evaluación")
                        .observaciones("Interés alto de gerencia de operaciones.")
                        .organizacion("Retail Group Chile")
                        .contacto("Pedro Lira - 955443322")
                        .resultadoActivacion("En proceso")
                        .proximasAcciones("Agendar reunión presencial")
                        .responsableNombre("Supervisor Comercial")
                        .fechaDeteccion(LocalDateTime.now().minusDays(5))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Jornada de Beneficios Colaboradores")
                        .tipo("Jornada de beneficios")
                        .descripcion("Convenio corporativo de software para empleados.")
                        .fuente("Contacto directo")
                        .prioridad("Baja")
                        .potencial("Bajo")
                        .estado("Contacto pendiente")
                        .observaciones("Enviar brochure informativo.")
                        .organizacion("Empresas ABC")
                        .contacto("Lucía Pérez - 911223344")
                        .resultadoActivacion("Sin iniciar")
                        .proximasAcciones("Enviar correo institucional")
                        .responsableNombre("Juan Ejecutivo")
                        .fechaDeteccion(LocalDateTime.now().minusDays(3))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Convención Anual de Ventas")
                        .tipo("Evento corporativo")
                        .descripcion("Patrocinio y presentación en convención nacional.")
                        .fuente("Código QR")
                        .prioridad("Alta")
                        .potencial("Alto")
                        .estado("Activación realizada")
                        .observaciones("Excelente recepción del público.")
                        .organizacion("Ventas Pro Chile")
                        .contacto("Marcos Rivas - 988776655")
                        .resultadoActivacion("Muy exitosa")
                        .proximasAcciones("Realizar seguimiento post-evento")
                        .responsableNombre("Supervisor Comercial")
                        .fechaDeteccion(LocalDateTime.now().minusDays(1))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Feria de Emprendimiento e Innovación")
                        .tipo("Feria institucional")
                        .descripcion("Stands de networking y pitch comercial.")
                        .fuente("Sitio web")
                        .prioridad("Media")
                        .potencial("Medio")
                        .estado("Contacto realizado")
                        .observaciones("Se conversó sobre licencias enterprise.")
                        .organizacion("Corfo / Emprende")
                        .contacto("Sofia Valdés - 977889900")
                        .resultadoActivacion("En evaluación")
                        .proximasAcciones("Enviar cotización formal")
                        .responsableNombre("Juan Ejecutivo")
                        .fechaDeteccion(LocalDateTime.now().minusHours(12))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Encuentro de Directores de TI")
                        .tipo("Feria empresarial")
                        .descripcion("Mesa redonda sobre ciberseguridad y gestión.")
                        .fuente("Contacto directo")
                        .prioridad("Alta")
                        .potencial("Alto")
                        .estado("Propuesta enviada")
                        .observaciones("Propuesta enviada al comité directivo.")
                        .organizacion("IT Leaders Chile")
                        .contacto("Esteban Tapia - 944332211")
                        .resultadoActivacion("En espera")
                        .proximasAcciones("Esperar respuesta del comité")
                        .responsableNombre("Supervisor Comercial")
                        .fechaDeteccion(LocalDateTime.now().minusHours(6))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Capacitación Interna de Colaboradores")
                        .tipo("Actividad de trabajadores")
                        .descripcion("Workshop de herramientas de productividad.")
                        .fuente("Otro")
                        .prioridad("Baja")
                        .potencial("Bajo")
                        .estado("Evento identificado")
                        .observaciones("Definir fecha de realización.")
                        .organizacion("Interno Duoc")
                        .contacto("Equipo RRHH - 933221100")
                        .resultadoActivacion("Planificando")
                        .proximasAcciones("Coordinar salas")
                        .responsableNombre("Juan Ejecutivo")
                        .fechaDeteccion(LocalDateTime.now().minusHours(3))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Activación Comercial Centro Plaza")
                        .tipo("Activación comercial")
                        .descripcion("Módulo de demostración en centro comercial.")
                        .fuente("Código QR")
                        .prioridad("Media")
                        .potencial("Medio")
                        .estado("Participación confirmada")
                        .observaciones("Permisos municipales aprobados.")
                        .organizacion("Centro Comercial Plaza")
                        .contacto("Claudia Mora - 922110099")
                        .resultadoActivacion("Listo para ejecutar")
                        .proximasAcciones("Instalación de equipos el viernes")
                        .responsableNombre("Supervisor Comercial")
                        .fechaDeteccion(LocalDateTime.now().minusHours(2))
                        .build());

                oportunidadRepository.save(OportunidadModel.builder()
                        .nombre("Feria Universitaria de Empleabilidad")
                        .tipo("Feria institucional")
                        .descripcion("Stand de captación de talento y soluciones.")
                        .fuente("Sitio web")
                        .prioridad("Baja")
                        .potencial("Medio")
                        .estado("Información incompleta")
                        .observaciones("Falta confirmar dimensiones del espacio.")
                        .organizacion("Universidad Central")
                        .contacto("Rodrigo Silva - 900112233")
                        .resultadoActivacion("Pendiente de datos")
                        .proximasAcciones("Llamar a organizadores")
                        .responsableNombre("Juan Ejecutivo")
                        .fechaDeteccion(LocalDateTime.now())
                        .build());
            }
        };
    }
}
