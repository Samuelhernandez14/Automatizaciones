import Login.Login;

import Module.Aseguramiento.Afiliados;
import Module.Aseguramiento.Portabilidad;
import Module.Autorizaciones.*;
import Module.Anticipos.*;
import Module.CuentasMedicas.*;
import Module.Seguridad.Perfiles;
import Module.Seguridad.Roles;
import Module.Seguridad.Usuarios;
import Module.Tutelas.*;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestModularUnificado {

    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;
    static Map<String, List<Map<String, List<String>>>> modulosSeleccionados;
    static List<Modulo> todosLosModulos;

    // ==================== CLASES INTERNAS PARA EL SELECTOR ====================

    private static class Accion {
        String nombre;
        JCheckBox checkbox;

        public Accion(String nombre) {
            this.nombre = nombre;
            this.checkbox = new JCheckBox("        * " + nombre);
            this.checkbox.setFont(new Font("Arial", Font.PLAIN, 11));
            this.checkbox.setBackground(Color.WHITE);
            this.checkbox.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
    }

    private static class SubModulo {
        String nombre;
        JCheckBox checkbox;
        List<Accion> acciones;

        public SubModulo(String nombre, String... nombresAcciones) {
            this.nombre = nombre;
            this.checkbox = new JCheckBox("   - " + nombre);
            this.checkbox.setFont(new Font("Arial", Font.PLAIN, 12));
            this.checkbox.setBackground(Color.WHITE);
            this.checkbox.setAlignmentX(Component.LEFT_ALIGNMENT);

            this.acciones = new ArrayList<>();
            for (String nombreAccion : nombresAcciones) {
                acciones.add(new Accion(nombreAccion));
            }
        }
    }

    private static class Modulo {
        String nombre;
        JCheckBox checkbox;
        List<SubModulo> subModulos;

        public Modulo(String nombre) {
            this.nombre = nombre;
            this.checkbox = new JCheckBox(" »  " + nombre.toUpperCase());
            this.checkbox.setFont(new Font("Arial", Font.BOLD, 14));
            this.checkbox.setBackground(new Color(230, 240, 255));
            this.checkbox.setAlignmentX(Component.LEFT_ALIGNMENT);
            this.checkbox.setOpaque(true);

            this.subModulos = new ArrayList<>();
        }

        public void agregarSubModulo(SubModulo subModulo) {
            this.subModulos.add(subModulo);
        }
    }

    // ==================== SELECTOR DE MÓDULOS ====================

    public static Map<String, List<Map<String, List<String>>>> mostrarSelectorModulos(
            Component parent, String titulo, List<Modulo> modulos) {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtBusqueda = new JTextField();
        txtBusqueda.setBorder(BorderFactory.createTitledBorder("🔍 Buscar:"));
        panelPrincipal.add(txtBusqueda, BorderLayout.NORTH);

        JPanel panelCheckboxes = new JPanel();
        panelCheckboxes.setLayout(new BoxLayout(panelCheckboxes, BoxLayout.Y_AXIS));
        panelCheckboxes.setBackground(Color.WHITE);

        List<Component> todosComponentes = new ArrayList<>();

        for (Modulo modulo : modulos) {
            panelCheckboxes.add(modulo.checkbox);
            panelCheckboxes.add(Box.createVerticalStrut(3));
            todosComponentes.add(modulo.checkbox);

            modulo.checkbox.addItemListener(e -> {
                boolean seleccionado = modulo.checkbox.isSelected();
                for (SubModulo sub : modulo.subModulos) {
                    sub.checkbox.setSelected(seleccionado);
                    for (Accion accion : sub.acciones) {
                        accion.checkbox.setSelected(seleccionado);
                    }
                }
            });

            for (SubModulo subModulo : modulo.subModulos) {
                panelCheckboxes.add(subModulo.checkbox);
                panelCheckboxes.add(Box.createVerticalStrut(2));
                todosComponentes.add(subModulo.checkbox);

                subModulo.checkbox.addItemListener(e -> {
                    boolean seleccionado = subModulo.checkbox.isSelected();
                    for (Accion accion : subModulo.acciones) {
                        accion.checkbox.setSelected(seleccionado);
                    }
                });

                for (Accion accion : subModulo.acciones) {
                    panelCheckboxes.add(accion.checkbox);
                    panelCheckboxes.add(Box.createVerticalStrut(1));
                    todosComponentes.add(accion.checkbox);
                }

                panelCheckboxes.add(Box.createVerticalStrut(5));
            }

            JSeparator separador = new JSeparator();
            separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
            panelCheckboxes.add(separador);
            panelCheckboxes.add(Box.createVerticalStrut(8));
        }

        JScrollPane scrollPane = new JScrollPane(panelCheckboxes);
        scrollPane.setPreferredSize(new Dimension(650, 500));
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSeleccionarTodo = new JButton("Seleccionar Todo");
        JButton btnDeseleccionarTodo = new JButton("Deseleccionar Todo");

        btnSeleccionarTodo.addActionListener(e -> {
            for (Modulo m : modulos) {
                m.checkbox.setSelected(true);
            }
        });

        btnDeseleccionarTodo.addActionListener(e -> {
            for (Modulo m : modulos) {
                m.checkbox.setSelected(false);
            }
        });

        panelBotones.add(btnSeleccionarTodo);
        panelBotones.add(btnDeseleccionarTodo);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        txtBusqueda.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent evt) {
                String busqueda = txtBusqueda.getText().toLowerCase().trim();

                if (busqueda.isEmpty()) {
                    todosComponentes.forEach(c -> c.setVisible(true));
                } else {
                    for (Modulo modulo : modulos) {
                        boolean moduloCoincide = modulo.nombre.toLowerCase().contains(busqueda);
                        modulo.checkbox.setVisible(moduloCoincide);

                        for (SubModulo sub : modulo.subModulos) {
                            boolean subCoincide = sub.nombre.toLowerCase().contains(busqueda);
                            sub.checkbox.setVisible(moduloCoincide || subCoincide);

                            for (Accion accion : sub.acciones) {
                                boolean accionCoincide = accion.nombre.toLowerCase().contains(busqueda);
                                accion.checkbox.setVisible(moduloCoincide || subCoincide || accionCoincide);
                            }
                        }
                    }
                }

                panelCheckboxes.revalidate();
                panelCheckboxes.repaint();
            }
        });

        int resultado = JOptionPane.showConfirmDialog(
                parent,
                panelPrincipal,
                titulo,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (resultado == JOptionPane.OK_OPTION) {
            Map<String, List<Map<String, List<String>>>> selecciones = new LinkedHashMap<>();

            for (Modulo modulo : modulos) {
                List<Map<String, List<String>>> subModulosSeleccionados = new ArrayList<>();

                for (SubModulo sub : modulo.subModulos) {
                    List<String> accionesSeleccionadas = new ArrayList<>();

                    for (Accion accion : sub.acciones) {
                        if (accion.checkbox.isSelected()) {
                            accionesSeleccionadas.add(accion.nombre);
                        }
                    }

                    if (!accionesSeleccionadas.isEmpty()) {
                        Map<String, List<String>> subModuloMap = new HashMap<>();
                        subModuloMap.put(sub.nombre, accionesSeleccionadas);
                        subModulosSeleccionados.add(subModuloMap);
                    }
                }

                if (!subModulosSeleccionados.isEmpty()) {
                    selecciones.put(modulo.nombre, subModulosSeleccionados);
                }
            }

            return selecciones;
        }

        return null;
    }

    // ==================== METODO PARA IMPRIMIR SELECCIONES ====================

    private static void imprimirEstadoSelecciones(
            Map<String, List<Map<String, List<String>>>> modulosSeleccionados,
            List<Modulo> todosLosModulos) {

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  ESTADO DE SELECCIONES (true/false)       ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        for (Modulo modulo : todosLosModulos) {
            boolean moduloSeleccionado = modulosSeleccionados.containsKey(modulo.nombre);
            System.out.println("■ " + modulo.nombre.toUpperCase() + ": " + moduloSeleccionado);

            for (SubModulo subModulo : modulo.subModulos) {
                boolean subModuloSeleccionado = false;

                if (moduloSeleccionado) {
                    List<Map<String, List<String>>> subModulos = modulosSeleccionados.get(modulo.nombre);
                    for (Map<String, List<String>> sub : subModulos) {
                        if (sub.containsKey(subModulo.nombre)) {
                            subModuloSeleccionado = true;
                            break;
                        }
                    }
                }

                System.out.println("    ▸ " + subModulo.nombre + ": " + subModuloSeleccionado);

                for (Accion accion : subModulo.acciones) {
                    boolean accionSeleccionada = false;

                    if (subModuloSeleccionado) {
                        List<Map<String, List<String>>> subModulos = modulosSeleccionados.get(modulo.nombre);
                        for (Map<String, List<String>> sub : subModulos) {
                            if (sub.containsKey(subModulo.nombre)) {
                                List<String> acciones = sub.get(subModulo.nombre);
                                accionSeleccionada = acciones.contains(accion.nombre);
                                break;
                            }
                        }
                    }

                    System.out.println("        • " + accion.nombre + ": " + accionSeleccionada);
                }
            }
            System.out.println();
        }
    }

    // ==================== CONFIGURACIÓN ====================

    @BeforeAll
    static void configurarPlaywright() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  SELECTOR DE MÓDULOS - AUTOMATIZACIÓN     ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        todosLosModulos = new ArrayList<>();

        // MÓDULO: AUTORIZACIONES
        Modulo moduloAutorizaciones = new Modulo("Autorizaciones");
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Solicitudes",
                "Filtros", "Crear", "Ver", "Auditar", "Borrar", "Imprimir", "Ver Bitácoras"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Autorizaciones",
                "Filtros", "Ver", "Imprimir", "Ver Bitácoras"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Cotizaciones",
                "Filtros", "Ver Solicitud", "Gestionar", "Rechazar", "Ver Bitácoras"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Carga Masiva Solicitudes",
                "Filtros", "Ver", "Ver Sucesos", "Descargar Archivos"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Zonas",
                "Filtros", "Crear", "Ver", "Editar"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Grupos",
                "Filtros", "Crear", "Ver", "Editar", "Borrar", "Reasignar"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Impresión Autorizaciones",
                "Filtros", "Exportar", "Ver"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Validar Cobro Afiliados",
                "Búsqueda Afiliado", "Búsqueda Tecnología"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Carga Masiva Entrega",
                "Filtros", "Crear", "Ver Sucesos", "Descargar Archivos"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Seguimiento",
                "Filtros", "Ver", "Gestionar", "Ver Solicitud"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Topes Afiliados",
                "Filtros", "Crear", "Ver"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Carga Entrega Sin Autorizaciones",
                "Filtros", "Crear Adjunto", "Ver Sucesos", "Descargar Archivos", "Auditoría"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Carga Masiva Sin Autorizaciones",
                "Filtros", "Crear", "Ver Sucesos", "Descargar Archivos"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Sin Autorizaciones",
                "Filtros", "Crear", "Ver", "Editar", "Gestionar Entregas", "Anular Sin Autorizaciones", "Ver Bitácoras"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Carga Anulación Autorizaciones",
                "Filtros", "Crear Adjunto", "Ver Sucesos", "Descargar Archivos"));
        moduloAutorizaciones.agregarSubModulo(new SubModulo("Carga Anulación Solicitudes",
                "Filtros", "Crear Adjunto", "Ver Sucesos", "Descargar Archivos"));
        todosLosModulos.add(moduloAutorizaciones);

        // MÓDULO: ANTICIPOS
        Modulo moduloAnticipos = new Modulo("Anticipos");
        moduloAnticipos.agregarSubModulo(new SubModulo("Anticipos",
                "Filtros", "Crear", "Ver", "Gestionar", "Descargar Archivos", "Devolver", "Autorizar", "Cancelar"));
        todosLosModulos.add(moduloAnticipos);

        // MÓDULO: GESTIÓN DEL RIESGO
        Modulo moduloGestionRiesgo = new Modulo("Gestión del Riesgo");
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Programas",
                "Filtros", "Crear", "Ver", "Editar", "Borrar", "Gestionar Tecnología", "Gestionar Tecnología Carga Masiva Archivos"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Afiliados",
                "Filtros", "Crear", "Ver", "Editar", "Borrar", "Adjuntos", "Gestiones", "Cambio Programa"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Carga Masiva",
                "Filtros", "Crear Adjuntos", "Descargar Archivo Original", "Descargar Resultados"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Direccionados",
                "Filtros", "Ver", "Gestionar", "Imprimir", "Registrar Atención"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Sugeridos",
                "Filtros", "Ver Hospitalización", "Marcar", "Rechazar", "Ver Auditoría"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Carga Masiva Gestiones",
                "Filtros", "Crear", "Ver Adjuntos", "Gestionar", "Descargar Archivo Original", "Descargar Archivo Resultado", "Autorizar", "Cancelar"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Variables Específicas",
                "Filtros", "Crear", "Ver", "Editar", "Borrar"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Carga Masiva Variables",
                "Filtros", "Generar Certificado", "Crear Adjuntos", "Descargar Archivo Original", "Descargar Archivo Resultado"));
        moduloGestionRiesgo.agregarSubModulo(new SubModulo("Control Cierres",
                "Filtros", "Crear", "Ver", "Editar"));
        todosLosModulos.add(moduloGestionRiesgo);

        // MÓDULO: ASEGURAMIENTO
        Modulo moduloAseguramiento = new Modulo("Aseguramiento");
        moduloAseguramiento.agregarSubModulo(new SubModulo("Afiliados",
                "Filtros", "Crear", "Ver", "Editar", "Borrar", "Adjuntos", "Histórico", "Reportes", "Certificado"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Portabilidad",
                "Filtros", "Crear", "Ver", "Gestionar", "Borrar", "Imprimir"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Consultar Afiliado",
                "Buscar"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Reportes",
                "Filtros", "Crear", "Descargar"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Cargas Masivas",
                "Filtros", "Crear", "Descargar"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Validación Masiva Afiliados",
                "Filtros", "Crear", "Descargar"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Certificado de Aseguramiento",
                "Filtros", "Imprimir"));
        moduloAseguramiento.agregarSubModulo(new SubModulo("Anexo 1",
                "Filtros", "Crear", "Imprimir", "Ver", "Gestionar"));
        todosLosModulos.add(moduloAseguramiento);


// ==================== MÓDULO: TUTELAS ====================
        Modulo moduloTutelas = new Modulo("Tutelas");
        moduloTutelas.agregarSubModulo(new SubModulo("Tutelas",
                "Crear", "Editar", "Poder", "Eliminar","Gestionar","Estado"));
        moduloTutelas.agregarSubModulo(new SubModulo("Juzgados",
                "Crear", "Eliminar"));
        moduloTutelas.agregarSubModulo(new SubModulo("Gestion Item",
                "GestionItem"));
        moduloTutelas.agregarSubModulo(new SubModulo("Personal",
                "Crear", "Eliminar"));
        moduloTutelas.agregarSubModulo(new SubModulo("Representantes",
                "Crear","Editar"));
        moduloTutelas.agregarSubModulo(new SubModulo("Grupos",
                "Filtros", "Ver"));
        todosLosModulos.add(moduloTutelas);





        // MÓDULO: CUENTAS MÉDICAS
        Modulo moduloCuentasMedicas = new Modulo("Cuentas Médicas");
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Grupos y Usuarios",
                "Filtros", "Crear", "Ver", "Editar"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Facturas",
                "Filtros", "Ver", "Ver"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Facturas Usuario",
                "Buscar"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Respuesta Glosa Masiva",
                "Filtros", "Ver", "Gestionar"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Auditoría",
                "Filtros", "Descargar", "Ver", "Auditar", "Marcar Glosa"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Auditoría Masiva",
                "Filtros", "Ver", "Auditar", "Devolución"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Control Auditoría Masiva",
                "Filtros", "Ver"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Respuesta Glosas",
                "Filtros", "Descargar", "Ver", "Gestionar", "Bloquear"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Conciliaciones",
                "Filtros", "Conciliar", "Desbloquear", "Descargar", "Ver", "Conciliar"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Carga Masiva Conciliaciones",
                "Filtros", "Cargar", "Descargar", "Ver"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Reasignar",
                "Filtros", "Asignar", "Descargar", "Ver"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Reintento Envío SAP",
                "Filtros", "Auditoría", "Ver", "Reintentar Envío"));
        moduloCuentasMedicas.agregarSubModulo(new SubModulo("Marcación Masiva IPS",
                "Filtros", "Crear", "Descargar"));
        todosLosModulos.add(moduloCuentasMedicas);

        // MÓDULO: CONTRATACIÓN JURÍDICA
        Modulo moduloContratacionJuridica = new Modulo("Contratación Jurídica");
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Procesos",
                "Filtros", "Crear", "Ver", "Editar", "Documentos", "Estados", "Campos"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Plantillas",
                "Filtros", "Crear", "Ver", "Editar", "Duplicar"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Grupos",
                "Filtros", "Crear", "Ver", "Editar"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Terceros",
                "Filtros", "Crear"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Comités",
                "Filtros", "Crear", "Ver", "Editar", "Gestionar"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Expedientes",
                "Filtros", "Crear", "Ver", "Trazabilidad", "Documentos", "Responsables", "Eventos"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Contratos",
                "Filtros", "Crear"));
        moduloContratacionJuridica.agregarSubModulo(new SubModulo("Tareas",
                "Filtros"));
        todosLosModulos.add(moduloContratacionJuridica);

        // ==================== MÓDULO: SEGURIDAD ====================
        Modulo moduloSeguridad = new Modulo("Seguridad");
        moduloSeguridad.agregarSubModulo(new SubModulo("Usuarios",
                "Crear", "Editar", "Restaurar Contraseña", "Borrar"));
        moduloSeguridad.agregarSubModulo(new SubModulo("Perfiles",
                "Crear", "Editar", "Eliminar", "Buscar"));
        moduloSeguridad.agregarSubModulo(new SubModulo("Roles",
                "Filtros", "Crear", "Editar", "Eliminar", "Buscar"));
        todosLosModulos.add(moduloSeguridad);

        // Mostrar selector
        modulosSeleccionados = mostrarSelectorModulos(null, "Seleccionar Módulos", todosLosModulos);

        if (modulosSeleccionados == null || modulosSeleccionados.isEmpty()) {
            System.out.println("❌ No se seleccionaron módulos. Cancelando...");
            System.exit(0);
        }

        // Imprimir estado de selecciones (true/false)
        imprimirEstadoSelecciones(modulosSeleccionados, todosLosModulos);

        // Mostrar resumen
        System.out.println("\n✅ MÓDULOS SELECCIONADOS:\n");
        for (Map.Entry<String, List<Map<String, List<String>>>> modulo : modulosSeleccionados.entrySet()) {
            System.out.println("■ " + modulo.getKey().toUpperCase());
            for (Map<String, List<String>> subModulo : modulo.getValue()) {
                for (Map.Entry<String, List<String>> sub : subModulo.entrySet()) {
                    System.out.println("  ▸ " + sub.getKey() + " (" + sub.getValue().size() + " acciones)");
                }
            }
        }

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(500));
    }

    @BeforeEach
    void crearContextoYPagina() {
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    void cerrarContexto() {
        if (context != null) {
            context.close();
        }
    }

    @AfterAll
    static void cerrarPlaywright() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
        System.out.println("\n✅ Automatización completada");
    }

    // ==================== TESTS ====================

    @Test
    @Order(1)
    void testAutorizaciones() {
        if (!modulosSeleccionados.containsKey("Autorizaciones")) {
            System.out.println("⏭️ Módulo 'Autorizaciones' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: AUTORIZACIONES               ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Autorizaciones");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Solicitudes":
                            login.navegarAModulo("Autorizaciones", "Gestión de solicitudes y");
                            new Solicitudes(page).ejecutar(acciones);
                            break;
                        case "Autorizaciones":
                            login.navegarAModulo("Autorizaciones", "Autorizaciones");
                            new Autorizaciones(page).ejecutar(acciones);
                            break;
                        case "Cotizaciones":
                            login.navegarAModulo("Autorizaciones", "Cotizaciones");
                            new Cotizacion(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva Solicitudes":
                            login.navegarAModulo("Autorizaciones", "Carga masiva de solicitudes");
                            new CargaMasivaSolicitudes(page).ejecutar(acciones);
                            break;
                        case "Zonas":
                            login.navegarAModulo("Autorizaciones", "Zonas");
                            new Zonas(page).ejecutar(acciones);
                            break;
                        case "Grupos":
                            login.navegarAModulo("Autorizaciones", "Grupos");
                            new Grupos(page).ejecutar(acciones);
                            break;
                        case "Impresión Autorizaciones":
                            login.navegarAModulo("Autorizaciones", "Impresión de autorizaciones");
                            new ImpresionAutorizaciones(page).ejecutar(acciones);
                            break;
                        case "Validar Cobro Afiliados":
                            login.navegarAModulo("Autorizaciones", "Validar cobro afiliados");
                            new ValidarCobroAfiliado(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva Entrega":
                            login.navegarAModulo("Autorizaciones", "Carga masiva de entregas");
                            new CargaMasivaEntrega(page).ejecutar(acciones);
                            break;
                        case "Seguimiento":
                            login.navegarAModulo("Autorizaciones", "Seguimiento");
                            new Seguimientos(page).ejecutar(acciones);
                            break;
                        case "Topes Afiliados":
                            login.navegarAModulo("Autorizaciones", "Topes afiliados");
                            new TopesAfiliados(page).ejecutar(acciones);
                            break;
                        case "Carga Entrega Sin Autorizaciones":
                            login.navegarAModulo("Autorizaciones", "Carga de entregas sin autorizaciones");
                            new CargaEntregaSinAutorizaciones(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva Sin Autorizaciones":
                            login.navegarAModulo("Autorizaciones", "Carga masiva sin autorizaciones");
                            new CargaMasivaSinAutorizaciones(page).ejecutar(acciones);
                            break;
                        case "Sin Autorizaciones":
                            login.navegarAModulo("Autorizaciones", "Sin autorizaciones");
                            new SinAutorizaciones(page).ejecutar(acciones);
                            break;
                        case "Carga Anulación Autorizaciones":
                            login.navegarAModulo("Autorizaciones", "Carga anulación autorizaciones");
                            new CargaAnulacionAutorizaciones(page).ejecutar(acciones);
                            break;
                        case "Carga Anulación Solicitudes":
                            login.navegarAModulo("Autorizaciones", "Carga anulación solicitudes");
                            new CargaAnulacionSolicitudes(page).ejecutar(acciones);
                            break;
                    }
                }
            }

            System.out.println("\n✅ Autorizaciones completadas");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Order(2)
    void testAnticipos() {
        if (!modulosSeleccionados.containsKey("Anticipos")) {
            System.out.println("⏭️ Módulo 'Anticipos' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: ANTICIPOS                    ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();
            login.navegarAModulo("Anticipos", "Anticipos");

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Anticipos");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);
                    new Anticipos(page).ejecutar(acciones);
                }
            }

            System.out.println("✅ Anticipos completados");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Order(3)
    void testGestionDelRiesgo() {
        if (!modulosSeleccionados.containsKey("Gestión del Riesgo")) {
            System.out.println("⏭️ Módulo 'Gestión del Riesgo' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      EJECUTANDO: GESTIÓN DEL RIESGO          ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Gestión del Riesgo");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Programas":
                            login.navegarAModulo("Gestión del Riesgo", "Programas");
                            //new Programas(page).ejecutar(acciones);
                            break;
                        case "Afiliados":
                            login.navegarAModulo("Gestión del Riesgo", "Afiliados");
                            new Afiliados(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva":
                            login.navegarAModulo("Gestión del Riesgo", "Carga masiva");
                            //new CargaMasivaGestionRiesgo(page).ejecutar(acciones);
                            break;
                        case "Direccionados":
                            login.navegarAModulo("Gestión del Riesgo", "Direccionados");
                            //new Direccionados(page).ejecutar(acciones);
                            break;
                        case "Sugeridos":
                            login.navegarAModulo("Gestión del Riesgo", "Sugeridos");
                            //new Sugeridos(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva Gestiones":
                            login.navegarAModulo("Gestión del Riesgo", "Carga masiva gestiones");
                            //new CargaMasivaGestiones(page).ejecutar(acciones);
                            break;
                        case "Variables Específicas":
                            login.navegarAModulo("Gestión del Riesgo", "Variables específicas");
                            //new VariablesEspecificas(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva Variables":
                            login.navegarAModulo("Gestión del Riesgo", "Carga masiva variables");
                            //new CargaMasivaVariables(page).ejecutar(acciones);
                            break;
                        case "Control Cierres":
                            login.navegarAModulo("Gestión del Riesgo", "Control cierres");
                            //new ControlCierres(page).ejecutar(acciones);
                            break;
                    }
                }
            }

            System.out.println("\n✅ Gestión del Riesgo completada");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Order(4)
    void testAseguramiento() {
        if (!modulosSeleccionados.containsKey("Aseguramiento")) {
            System.out.println("⏭️ Módulo 'Aseguramiento' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: ASEGURAMIENTO                ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Aseguramiento");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Afiliados":
                            login.navegarAModulo("Aseguramiento", "Afiliados");
                            new Afiliados(page).ejecutar(acciones);
                            break;
                        case "Portabilidad":
                            login.navegarAModulo("Aseguramiento", "Portabilidad");
                            new Portabilidad(page).ejecutar(acciones);
                            break;
                        case "Consultar Afiliado":
                            login.navegarAModulo("Aseguramiento", "Consultar afiliado");
                            //new ConsultarAfiliado(page).ejecutar(acciones);
                            break;
                        case "Reportes":
                            login.navegarAModulo("Aseguramiento", "Reportes");
                            //new ReportesAseguramiento(page).ejecutar(acciones);
                            break;
                        case "Cargas Masivas":
                            login.navegarAModulo("Aseguramiento", "Cargas masivas");
                            //new CargasMasivasAseguramiento(page).ejecutar(acciones);
                            break;
                        case "Validación Masiva Afiliados":
                            login.navegarAModulo("Aseguramiento", "Validación masiva afiliados");
                            //new ValidacionMasivaAfiliados(page).ejecutar(acciones);
                            break;
                        case "Certificado de Aseguramiento":
                            login.navegarAModulo("Aseguramiento", "Certificado de aseguramiento");
                            //new CertificadoAseguramiento(page).ejecutar(acciones);
                            break;
                        case "Anexo 1":
                            login.navegarAModulo("Aseguramiento", "Anexo 1");
                            //new Anexo1(page).ejecutar(acciones);
                            break;
                    }
                }
            }

            System.out.println("\n✅ Aseguramiento completado");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Order(5)
    void testCuentasMedicas() {
        if (!modulosSeleccionados.containsKey("Cuentas Médicas")) {
            System.out.println("⏭️ Módulo 'Cuentas Médicas' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: CUENTAS MÉDICAS              ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Cuentas Médicas");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Grupos y Usuarios":
                            login.navegarAModulo("Cuentas Médicas", "Grupos y usuarios");
                            //new GruposYUsuarios(page).ejecutar(acciones);
                            break;
                        case "Facturas":
                            login.navegarAModulo("Cuentas Médicas", "Facturas");
                            //new Facturas(page).ejecutar(acciones);
                            break;
                        case "Facturas Usuario":
                            login.navegarAModulo("Cuentas Médicas", "Facturas usuario");
                            //new FacturasUsuario(page).ejecutar(acciones);
                            break;
                        case "Respuesta Glosa Masiva":
                            login.navegarAModulo("Cuentas Médicas", "Respuesta glosa masiva");
                            //new RespuestaGlosaMasiva(page).ejecutar(acciones);
                            break;
                        case "Auditoría":
                            login.navegarAModulo("Cuentas Médicas", "Auditoría");
                            new Auditoria(page).ejecutar(acciones);
                            break;
                        case "Auditoría Masiva":
                            login.navegarAModulo("Cuentas Médicas", "Auditoría masiva");
                            //new AuditoriaMasiva(page).ejecutar(acciones);
                            break;
                        case "Control Auditoría Masiva":
                            login.navegarAModulo("Cuentas Médicas", "Control auditoría masiva");
                            //new ControlAuditoriaMasiva(page).ejecutar(acciones);
                            break;
                        case "Respuesta Glosas":
                            login.navegarAModulo("Cuentas Médicas", "Respuesta glosas");
                            //new RespuestaGlosas(page).ejecutar(acciones);
                            break;
                        case "Conciliaciones":
                            login.navegarAModulo("Cuentas Médicas", "Conciliaciones");
                            //new Conciliaciones(page).ejecutar(acciones);
                            break;
                        case "Carga Masiva Conciliaciones":
                            login.navegarAModulo("Cuentas Médicas", "Carga masiva conciliaciones");
                            //new CargaMasivaConciliaciones(page).ejecutar(acciones);
                            break;
                        case "Reasignar":
                            login.navegarAModulo("Cuentas Médicas", "Reasignar");
                            //new Reasignar(page).ejecutar(acciones);
                            break;
                        case "Reintento Envío SAP":
                            login.navegarAModulo("Cuentas Médicas", "Reintento envío SAP");
                            //new ReintentoEnvioSAP(page).ejecutar(acciones);
                            break;
                        case "Marcación Masiva IPS":
                            login.navegarAModulo("Cuentas Médicas", "Marcación masiva IPS");
                            //new MarcacionMasivaIPS(page).ejecutar(acciones);
                            break;
                    }
                }
            }

            System.out.println("\n✅ Cuentas Médicas completadas");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Order(6)
    void testContratacionJuridica() {
        if (!modulosSeleccionados.containsKey("Contratación Jurídica")) {
            System.out.println("⏭️ Módulo 'Contratación Jurídica' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: CONTRATACIÓN JURÍDICA        ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Contratación Jurídica");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Procesos":
                            login.navegarAModulo("Contratación Jurídica", "Procesos");
                            //new Procesos(page).ejecutar(acciones);
                            break;
                        case "Plantillas":
                            login.navegarAModulo("Contratación Jurídica", "Plantillas");
                            //new Plantillas(page).ejecutar(acciones);
                            break;
                        case "Grupos":
                            login.navegarAModulo("Contratación Jurídica", "Grupos");
                            //new GruposContratacion(page).ejecutar(acciones);
                            break;
                        case "Terceros":
                            login.navegarAModulo("Contratación Jurídica", "Terceros");
                            //new Terceros(page).ejecutar(acciones);
                            break;
                        case "Comités":
                            login.navegarAModulo("Contratación Jurídica", "Comités");
                            //new Comites(page).ejecutar(acciones);
                            break;
                        case "Expedientes":
                            login.navegarAModulo("Contratación Jurídica", "Expedientes");
                            //new Expedientes(page).ejecutar(acciones);
                            break;
                        case "Contratos":
                            login.navegarAModulo("Contratación Jurídica", "Contratos");
                            //new Contratos(page).ejecutar(acciones);
                            break;
                        case "Tareas":
                            login.navegarAModulo("Contratación Jurídica", "Tareas");
                            //new Tareas(page).ejecutar(acciones);
                            break;
                    }
                }
            }

            System.out.println("\n✅ Contratación Jurídica completada");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }
    }

    // ==================== TEST SEGURIDAD (NUEVO) ====================
    @Test
    @Order(7)
    void testSeguridad() {
        if (!modulosSeleccionados.containsKey("Seguridad")) {
            System.out.println("⏭️ Módulo 'Seguridad' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: SEGURIDAD                    ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin2();

            List<Map<String, List<String>>> subModulos = modulosSeleccionados.get("Seguridad");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Usuarios":
                            login.navegarAModulo("Seguridad", "Administración de Usuarios");
                            new Usuarios(page).ejecutar(acciones);
                            break;
                        case "Perfiles":
                            login.navegarAModulo("Seguridad", "Perfiles");
                            new Perfiles(page).ejecutar(acciones);
                            break;
                        case "Roles":
                            login.navegarAModulo("Seguridad", "Roles");
                            new Roles(page).ejecutar(acciones);
                            break;
                        default:
                            System.out.println("  ⚠ Submódulo no reconocido: " + nombreSubModulo);
                    }
                }
            }

            System.out.println("\n✅ Seguridad completada");

        } catch (Exception e) {
            System.err.println("❌ Error en Seguridad: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    // ==================== TEST TUTELAS ====================
    @Test
    @Order(8) // Ajusta el número según el orden que quieras
    void testTutelas() {
        if (!TestModularUnificado.modulosSeleccionados.containsKey("Tutelas")) {
            System.out.println("⏭️ Módulo 'Tutelas' no seleccionado");
            Assumptions.assumeTrue(false);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  EJECUTANDO: TUTELAS                      ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            Login login = new Login(page);
            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin2();

            List<Map<String, List<String>>> subModulos = TestModularUnificado.modulosSeleccionados.get("Tutelas");

            for (Map<String, List<String>> subModulo : subModulos) {
                for (Map.Entry<String, List<String>> entry : subModulo.entrySet()) {
                    String nombreSubModulo = entry.getKey();
                    List<String> acciones = entry.getValue();

                    System.out.println("▸ " + nombreSubModulo);

                    switch (nombreSubModulo) {
                        case "Tutelas":
                            login.navegarAModulo("Tutelas", "Tutelas");
                            new Tutelas(page).ejecutar(acciones);
                            break;
                        case "Juzgados":
                            login.navegarAModulo("Tutelas", "Juzgados");
                            new Juzgados(page).ejecutar(acciones);
                            break;
                        case "Personal":
                            login.navegarAModulo("Tutelas", "Personal");
                            new Personal(page).ejecutar(acciones);
                            break;
                        case "Representantes":
                            login.navegarAModulo("Tutelas", "Representantes");
                            new Representantes(page).ejecutar(acciones);
                            break;
                        case "Gestion Item":
                            login.navegarAModulo("Tutelas", "Gestion Items");
                            new GestionItem(page).ejecutar(acciones);
                            break;
                        default:
                            System.out.println("  ⚠ Submódulo no reconocido: " + nombreSubModulo);
                    }
                }
            }

            System.out.println("\n✅ Tutelas completado");

        } catch (Exception e) {
            System.err.println("❌ Error en Tutelas: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}


