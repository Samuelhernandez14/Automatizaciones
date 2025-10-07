import Login.Login;

import Module.Autorizaciones.*;
import Module.Anticipos.*;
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
    // [Mantener las clases Accion, SubModulo, Modulo como están]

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
    // [Mantener método mostrarSelectorModulos como está]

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
    // [Mantener método imprimirEstadoSelecciones como está]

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
}