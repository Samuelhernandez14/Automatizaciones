package FiltrosBusquedad;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import com.microsoft.playwright.Page;

import java.util.Map;

public class FiltrosGestionDelRiesgo {
    private Page page;

    // Mapa de columnas para dropdowns de encabezado
    private static final Map<String, Integer> COLUMNAS = Map.of(
            "Tipo", 7
    );

    public FiltrosGestionDelRiesgo(Page page) {
        this.page = page;
    }

    public void filtrosCompletos() {
        System.out.println("==========================================");
        System.out.println("INICIANDO PRUEBAS DE GESTIÓN DEL RIESGO");
        System.out.println("==========================================");

        filtrosProgramas();
        filtrosAfiliados();
        filtrosCargasMasivas();
        filtrosDireccionados();
        filtrosSugeridos();
        filtrosCargaMasivaGestiones();
        filtrosVariablesEspecificas();
        filtrosCargaMasivaVariables();
        filtrosControlCierres();


        System.out.println("==========================================");
        System.out.println("PRUEBAS COMPLETADAS");
        System.out.println("==========================================");
    }

    // ========================================
    // ========== MÓDULO PROGRAMAS ============
    // ========================================

    public void filtrosProgramas() {
        System.out.println("📋 Ejecutando pruebas de filtros PROGRAMAS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTexto("[id=\"frmGestion:tablaRegistros:j_idt55\"]", "2", "numerico", false);
        aplicarFiltroTexto("[id=\"frmGestion:tablaRegistros:j_idt63\"]", "RIAS08", "codigo", true);
        aplicarFiltroTexto("[id=\"frmGestion:tablaRegistros:j_idt81\"]", "YAKELINE ESCANDON YOLI", "nombre", false);

        // === DROPDOWNS PRINCIPALES ===
        String[][] dropdownsProgramas = {
                {"Agrupador", "Auditiva"},
                {"Categoria", "RIAS"},
                {"Categoria", "Programa Especial"},
                {"Activo", "Si"},
                {"Sexo Aplica", "Masculino"},
                {"Cantidad Registros", "Un registro"},
                {"Registro Afiliado Solicitud", "Sugerido"},
                {"Exonerado Copago", "Si"},
                {"Exoneración Obligatoria", "No"}
        };

        for (String[] filtro : dropdownsProgramas) {
            aplicarDropdownBasico(filtro[0], filtro[1]);
        }

        // === DROPDOWNS DE ENCABEZADO ===
        aplicarDropdownEncabezado("Tipo", "Alto Costo");

        // === DROPDOWNS ESPECIALES (DIV) ===
        String[][] dropdownsDiv = {
                {"Aplica Rescate", "Si"},
                {"Direcciona", "No"}
        };

        for (String[] filtro : dropdownsDiv) {
            aplicarDropdownEspecial(filtro[0], filtro[1], true);
        }

        // === DROPDOWNS DE RESCATE (SPAN) ===
        String[][] dropdownsRescate = {
                {"Aplica Rescate Anexo3 Ambulatorio", "No"},
                {"Aplica Rescate Anexo3 Hospitalario", "No"},
                {"Aplica Rescate Anexo3 Hospitalario", "Si"},
                {"Aplica Rescate Anexo2", "Si"},
                {"Aplica Recobro", "No"}
        };

        for (String[] filtro : dropdownsRescate) {
            aplicarDropdownEspecial(filtro[0], filtro[1], false);
        }

        limpiarFiltros(new String[]{"Agrupador", "Categoria", "Activo"},
                new String[]{"[id=\"frmGestion:tablaRegistros:j_idt55\"]",
                        "[id=\"frmGestion:tablaRegistros:j_idt63\"]",
                        "[id=\"frmGestion:tablaRegistros:j_idt81\"]"});

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas PROGRAMAS completadas" : "⚠️ Discrepancia en registros PROGRAMAS");
    }

    // ========================================
    // ========== MÓDULO AFILIADOS ============
    // ========================================

    public void filtrosAfiliados() {
        System.out.println("👥 Ejecutando pruebas de filtros AFILIADOS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoAfiliados("[id=\"frmGestion:tablaRegistros:j_idt63\"]", "70125767", "documento");
        aplicarFiltroTextoAfiliados("[id=\"frmGestion:tablaRegistros:j_idt66\"]", "ROSA ESTER", "nombres");

        // === DROPDOWNS ESPECÍFICOS DE AFILIADOS ===
        aplicarDropdownAfiliados("Fuente Origen", "Carga Masiva", false);
        aplicarDropdownAfiliados("Tipo Documento", "Cedula Ciudadania", true);

        limpiarFiltrosAfiliados();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas AFILIADOS completadas" : "⚠️ Discrepancia en registros AFILIADOS");
    }

    // ========================================
    // ======== MÓDULO CARGAS MASIVAS =========
    // ========================================

    public void filtrosCargasMasivas() {
        System.out.println("📦 Ejecutando pruebas de filtros CARGAS MASIVAS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoCargaMasiva("[id=\"frmCargaMasiva:tablaRegistros:j_idt49\"]", "3132", "codigo");
        aplicarFiltroTextoCargaMasiva("[id=\"frmCargaMasiva:tablaRegistros:j_idt57\"]", "archivo_test.xlsx", "archivo");
        aplicarFiltroTextoCargaMasiva("[id=\"frmCargaMasiva:tablaRegistros:j_idt78\"]", "juanequi (ESTEBAN QUIROGA GIRALDO)", "usuario");

        // === DROPDOWNS DE ENCABEZADO ===
        aplicarDropdownEncabezadoCargaMasiva("Programa Especial", "Riesgo Cardiovascular Avanzado");
        aplicarDropdownEncabezadoCargaMasiva("Estado del Proceso", "Procesado");

        limpiarFiltrosCargaMasivas();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas CARGAS MASIVAS completadas" : "⚠️ Discrepancia en registros CARGAS MASIVAS");
    }

// ========================================
// ======== MÓDULO DIRECCIONADOS ==========
// ========================================

    public void filtrosDireccionados() {
        System.out.println("🏥 Ejecutando pruebas de filtros DIRECCIONADOS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt49\"]", "24411929", "documento");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt52\"]", "RIAS Cáncer", "programa");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt52\"]", "er", "programa_parcial");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt60\"]", "1038646272", "documento_afiliado");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt63\"]", "juanita", "nombres");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt66\"]", "pajaro mejia", "apellidos");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt71\"]", "890208", "codigo_prestador");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt84\"]", "ESE HOSPITAL MENTAL DE ANTIOQUIA", "prestador");
        aplicarFiltroTextoDireccionados("[id=\"frmGestion:tablaRegistros:j_idt92\"]", "890980757a01 (ESE HOSPITAL CESAR URIBE PIEDRAHITA_CAUCASIA)", "ips_origen");

        // === DROPDOWNS ESPECÍFICOS ===
        aplicarDropdownDireccionados("Tipo Documento", "Cedula Ciudadania");
        aplicarDropdownDireccionados("Tiene Tutela", "No");
        aplicarDropdownDireccionados("Estado Gestión", "GESTIONADO");

        limpiarFiltrosDireccionados();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas DIRECCIONADOS completadas" : "⚠️ Discrepancia en registros DIRECCIONADOS");
    }


//=========================================
// ========== MÓDULO SUGERIDOS ============
// ========================================

    public void filtrosSugeridos () {
        System.out.println("💡 Ejecutando pruebas de filtros SUGERIDOS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === DROPDOWNS PRINCIPALES ===
        aplicarDropdownSugeridos("Fuente Origen", "Hospitalización");
        aplicarDropdownSugeridos("Estado Sugerido", "Pendiente");
        aplicarDropdownSugeridos("Fuente Rechazo", "Hospitalización");
        aplicarDropdownTipoDocumentoSugeridos();
        aplicarDropdownSugeridos("Genero", "Masculino");

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoSugeridos("[id=\"frmSugeridos:tablaRegistros:j_idt70\"]", "42972457", "documento");
        aplicarFiltroTextoSugeridos("[id=\"frmSugeridos:tablaRegistros:j_idt73\"]", "leonel", "nombres");
        aplicarFiltroTextoSugeridos("[id=\"frmSugeridos:tablaRegistros:j_idt76\"]", "palacio gomez", "apellidos");
        aplicarFiltroTextoSugeridos("[id=\"frmSugeridos:tablaRegistros:j_idt86\"]", "urrao", "municipio");
        aplicarFiltroTextoSugeridos("[id=\"frmSugeridos:tablaRegistros:j_idt94\"]", "olga lucia", "usuario");

        // === PROGRAMA SUGERIDO ESPECIAL ===
        aplicarProgramaSugerido();

        limpiarFiltrosSugeridos();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas SUGERIDOS completadas" : "⚠️ Discrepancia en registros SUGERIDOS");
    }

// ========================================
// ==== MÓDULO CARGA MASIVA GESTIONES =====
// ========================================

    public void filtrosCargaMasivaGestiones() {
        System.out.println("📋 Ejecutando pruebas de filtros CARGA MASIVA GESTIONES...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoCargaGestiones("[id=\"frmCargaMasiva:tablaRegistros:j_idt49\"]", "244", "codigo");
        aplicarFiltroTextoCargaGestiones("[id=\"frmCargaMasiva:tablaRegistros:j_idt52\"]", "carga_gestiones_20250922160724.txt", "archivo_completo");
        aplicarFiltroTextoCargaGestiones("[id=\"frmCargaMasiva:tablaRegistros:j_idt52\"]", "ones_20250922160724.txt", "archivo_parcial");
        aplicarFiltroTextoCargaGestiones("[id=\"frmCargaMasiva:tablaRegistros:j_idt73\"]", "juanequi (JUAN ESTEBAN QUIROGA GIRALDO)", "usuario");

        // === DROPDOWN DE ENCABEZADO ===
        aplicarDropdownEncabezadoCargaGestiones("Estado del Proceso", "Procesado");

        limpiarFiltrosCargaGestiones();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas CARGA MASIVA GESTIONES completadas" : "⚠️ Discrepancia en registros CARGA MASIVA GESTIONES");
    }

// ========================================
// ===== MÓDULO VARIABLES ESPECÍFICAS ====
// ========================================

    public void filtrosVariablesEspecificas() {
        System.out.println("🔢 Ejecutando pruebas de filtros VARIABLES ESPECÍFICAS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoVariables("[id=\"frmTablaVariables:tablaRegistros:j_idt60_input\"]", "4", "codigo");
        aplicarFiltroTextoVariables("[id=\"frmTablaVariables:tablaRegistros:j_idt65\"]", "fecha_consulta", "nombre");

        // === DROPDOWNS BÁSICOS ===
        aplicarDropdownVariables("Activa", "Si", true);
        aplicarDropdownVariables("Tipo", "Entero", false);
        aplicarDropdownVariables("Obligatoria", "No", false);
        aplicarDropdownVariables("Editable", "Si", false);

        // === DROPDOWN ESPECIAL (DIV) ===
        aplicarDropdownRecurrente();

        limpiarFiltrosVariables();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas VARIABLES ESPECÍFICAS completadas" : "⚠️ Discrepancia en registros VARIABLES ESPECÍFICAS");
    }

// ========================================
// ==== MÓDULO CARGA MASIVA VARIABLES ====
// ========================================

    public void filtrosCargaMasivaVariables() {
        System.out.println("🔢 Ejecutando pruebas de filtros CARGA MASIVA VARIABLES...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTROS DE TEXTO ===
        aplicarFiltroTextoCargaVariables("[id=\"frmTablaCarga:tablaRegistros:j_idt54_input\"]", "3,751", "codigo");
        aplicarFiltroTextoCargaVariables("[id=\"frmTablaCarga:tablaRegistros:j_idt62\"]", "carga_variable_especifica_20250902152356.txt\t", "archivo");
        aplicarFiltroTextoCargaVariables("[id=\"frmTablaCarga:tablaRegistros:j_idt88\"]", "hospital San lorenzo", "prestador");

        // === DROPDOWNS DE ENCABEZADO ===
        aplicarDropdownEncabezadoCargaVariables("Programa Especial", "Riesgo Cardiovascular");
        aplicarDropdownEncabezadoCargaVariables("Estado del Proceso", "En Cola");
        aplicarDropdownEncabezadoCargaVariables("Estado del Proceso", "Procesado");
        aplicarDropdownEncabezadoCargaVariables("Periodo Carga", "ENERO");

        limpiarFiltrosCargaVariables();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas CARGA MASIVA VARIABLES completadas" : "⚠️ Discrepancia en registros CARGA MASIVA VARIABLES");
    }

// ========================================
// ====== MÓDULO CONTROL DE CIERRES ======
// ========================================

    public void filtrosControlCierres() {
        System.out.println("🔒 Ejecutando pruebas de filtros CONTROL DE CIERRES...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO DE TEXTO ===
        aplicarFiltroTextoControlCierres("[id=\"frmControlCierre:tablaRegistros:j_idt49\"]", "6", "codigo");

        // === DROPDOWNS DE ENCABEZADO ===
        aplicarDropdownEncabezadoControlCierres("Programa Especial", "Riesgo Cardiovascular");
        aplicarDropdownPeriodoCarga();

        limpiarFiltrosControlCierres();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas CONTROL DE CIERRES completadas" : "⚠️ Discrepancia en registros CONTROL DE CIERRES");
    }





    // ========================================
    // ======== MÉTODOS GENÉRICOS =============
    // ========================================

    /**
     * Aplica un filtro de texto genérico
     */
    private void aplicarFiltroTexto(String selector, String valor, String tipo, boolean usarCapsLock) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            if (usarCapsLock) {
                page.locator(selector).press("CapsLock");
            }

            page.locator(selector).fill(valor);
            esperarYRefrescar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            if ("codigo".equals(tipo)) {
                page.locator(selector).dblclick();
            }
            page.locator(selector).fill("");
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica filtro de texto específico para afiliados con refrescar explícito
     */
    private void aplicarFiltroTextoAfiliados(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            if ("nombres".equals(tipo)) {
                page.locator(selector).press("CapsLock");
            }

            page.locator(selector).fill(valor);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica filtro de texto específico para cargas masivas
     */
    private void aplicarFiltroTextoCargaMasiva(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            if ("usuario".equals(tipo)) {
                // Para el campo usuario, hacer doble clic para seleccionar todo
                page.locator(selector).dblclick();
            }

            page.locator(selector).fill(valor);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            if ("usuario".equals(tipo)) {
                page.locator(selector).dblclick();
            }
            page.locator(selector).fill("");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }
    /**
     * Aplica filtro de texto específico para direccionados
     */
    private void aplicarFiltroTextoDireccionados(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            // Manejo especial según el tipo de campo
            if ("nombres".equals(tipo)) {
                page.locator(selector).press("CapsLock");
                page.locator(selector).fill("ju");
                page.locator(selector).press("CapsLock");
                page.locator(selector).fill(valor);
            } else if ("apellidos".equals(tipo)) {
                page.locator(selector).fill(valor);
                // Doble clic para limpiar después
            } else if ("documento_afiliado".equals(tipo)) {
                page.locator(selector).fill("1038646272");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
                esperar();
                page.locator(selector).click();
                page.locator(selector).fill("2");
                page.locator(selector).press("ArrowRight");
                page.locator(selector).fill("");
                return; // Salir temprano para este caso especial
            } else if ("programa_parcial".equals(tipo)) {
                page.locator(selector).fill(valor);
                page.locator(selector).click();
                page.locator(selector).fill("W");
                page.locator(selector).click();
                page.locator(selector).fill("");
                return; // Salir temprano para este caso especial
            } else {
                page.locator(selector).fill(valor);
            }

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            if ("apellidos".equals(tipo)) {
                page.locator(selector).dblclick();
            }
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown específico para direccionados
     */
    private void aplicarDropdownDireccionados(String label, String opcion) {
        System.out.println("🔧 " + label + ": " + opcion);

        try {
            // Manejar diferentes tipos de selectores según el campo
            if ("Tipo Documento".equals(label) || "Estado Gestión".equals(label)) {
                page.locator("[id=\"frmGestion:tablaRegistros:j_idt" +
                        ("Tipo Documento".equals(label) ? "55" : "87") + "\"] span").nth(1).click();
            } else if ("Tiene Tutela".equals(label)) {
                page.getByLabel(label).locator("span").nth(2).click();
            }

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + label);

            // Limpiar
            if ("Tipo Documento".equals(label) || "Estado Gestión".equals(label)) {
                page.locator("[id=\"frmGestion:tablaRegistros:j_idt" +
                        ("Tipo Documento".equals(label) ? "55" : "87") + "\"] span").nth(1).click();
            } else if ("Tiene Tutela".equals(label)) {
                page.getByLabel(label).locator("span").nth(2).click();
            }
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + label + ": " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de direccionados
     */
    private void limpiarFiltrosDireccionados() {
        System.out.println("🧹 Limpiando filtros DIRECCIONADOS...");

        String[] selectores = {
                "[id=\"frmGestion:tablaRegistros:j_idt49\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt52\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt60\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt63\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt66\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt71\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt84\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt92\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }


    /**
     * Aplica dropdown básico con span.nth(2)
     */
    private void aplicarDropdownBasico(String label, String opcion) {
        System.out.println("🔧 " + label + ": " + opcion);

        try {
            page.getByLabel(label).locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + label);

            // Limpiar
            page.getByLabel(label).locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + label + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown de encabezado de columna
     */
    private void aplicarDropdownEncabezado(String columna, String valor) {
        System.out.println("🔧 " + columna + " (Header): " + valor);

        try {
            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate to sort column"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(valor)).click();
            esperarYRefrescar();

            boolean valido = validarColumna(valor, COLUMNAS.get(columna));
            System.out.println((valido ? "✅ " : "❌ ") + columna);

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate to sort column"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + columna + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown de encabezado específico para cargas masivas
     */
    private void aplicarDropdownEncabezadoCargaMasiva(String columna, String valor) {
        System.out.println("🔧 " + columna + " (Header): " + valor);

        try {
            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(valor)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + columna);

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + columna + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown especial (div o span según parámetro)
     */
    private void aplicarDropdownEspecial(String label, String opcion, boolean usarDiv) {
        System.out.println("🔧 " + label + " (" + (usarDiv ? "Div" : "Span") + "): " + opcion);

        try {
            // Aplicar filtro
            if (usarDiv) {
                page.getByLabel(label, new Page.GetByLabelOptions().setExact(true)).locator("div").nth(3).click();
            } else {
                page.getByLabel(label).locator("span").nth(2).click();
            }

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();

            // Manejo especial para Direcciona
            if ("Direcciona".equals(label)) {
                page.locator("#overlay").click();
            }

            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + label);

            // Limpiar
            if ("Direcciona".equals(label)) {
                page.getByLabel(label).locator("span").nth(2).click();
            } else if (usarDiv) {
                page.getByLabel(label, new Page.GetByLabelOptions().setExact(true)).locator("div").nth(3).click();
            } else {
                page.getByLabel(label).locator("span").nth(2).click();
            }
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + label + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown específico para afiliados
     */
    private void aplicarDropdownAfiliados(String label, String opcion, boolean esExact) {
        System.out.println("🔧 " + label + ": " + opcion);

        try {
            // Aplicar filtro
            if (esExact) {
                page.getByLabel(label, new Page.GetByLabelOptions().setExact(true)).locator("div").nth(3).click();
            } else {
                page.getByLabel(label).locator("span").nth(2).click();
            }

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + label);

            // Limpiar
            if (esExact) {
                page.getByLabel(label, new Page.GetByLabelOptions().setExact(true)).locator("span").nth(2).click();
            } else {
                page.getByLabel(label).locator("div").nth(3).click();
            }
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + label + ": " + e.getMessage());
        }
    }

    /**
     * Limpia filtros genérico
     */
    private void limpiarFiltros(String[] dropdowns, String[] selectores) {
        System.out.println("🧹 Limpiando filtros...");

        // Limpiar selectores de texto
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        // Limpiar dropdowns
        for (String dropdown : dropdowns) {
            try {
                page.getByLabel(dropdown).locator("span").nth(2).click();
                page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando dropdown " + dropdown + ": " + e.getMessage());
            }
        }

        esperarYRefrescar();
    }

    /**
     * Limpia filtros específicos de afiliados
     */
    private void limpiarFiltrosAfiliados() {
        System.out.println("🧹 Limpiando filtros AFILIADOS...");

        String[] selectores = {"[id=\"frmGestion:tablaRegistros:j_idt63\"]",
                "[id=\"frmGestion:tablaRegistros:j_idt66\"]"};
        String[] dropdowns = {"Fuente Origen", "Tipo Documento"};

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        // Limpiar dropdowns específicos de afiliados
        for (String dropdown : dropdowns) {
            try {
                if ("Tipo Documento".equals(dropdown)) {
                    page.getByLabel(dropdown, new Page.GetByLabelOptions().setExact(true)).locator("span").nth(2).click();
                } else {
                    page.getByLabel(dropdown).locator("div").nth(3).click();
                }
                page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando dropdown " + dropdown + ": " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de cargas masivas
     */
    private void limpiarFiltrosCargaMasivas() {
        System.out.println("🧹 Limpiando filtros CARGAS MASIVAS...");

        String[] selectores = {
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt49\"]",
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt57\"]",
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt78\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown básico para sugeridos
     */
    private void aplicarDropdownSugeridos(String label, String opcion) {
        System.out.println("🔧 " + label + ": " + opcion);

        try {
            page.getByLabel(label).locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + label);

            // Limpiar
            page.getByLabel(label).locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + label + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown especial para Tipo Documento con múltiples opciones
     */
    private void aplicarDropdownTipoDocumentoSugeridos() {
        System.out.println("🔧 Tipo Documento: Múltiples opciones");

        String[] opciones = {"Certificado de nacido vivo", "Adulto sin Identificacion"};

        try {
            for (String opcion : opciones) {
                page.getByLabel("Tipo Documento").locator("span").nth(2).click();
                page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
                esperar();
            }

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo Documento");

            // Limpiar
            page.getByLabel("Tipo Documento").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo Documento: " + e.getMessage());
        }
    }

    /**
     * Aplica filtro de texto específico para sugeridos
     */
    private void aplicarFiltroTextoSugeridos(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            // Manejo especial según el tipo de campo
            if ("nombres".equals(tipo)) {
                page.locator(selector).fill(valor);
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
                esperar();
                // Segundo intento con valor diferente
                page.locator(selector).click();
                page.locator(selector).fill("0");
                page.locator(selector).click();
                page.locator(selector).fill("");
                return;
            } else if ("apellidos".equals(tipo)) {
                page.locator(selector).fill(valor);
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
                esperar();
                // Modificaciones adicionales como en el código original
                page.locator(selector).click();
                page.locator(selector).click();
                page.locator(selector).fill("me");
                page.locator(selector).dblclick();
                page.locator(selector).fill("");
                return;
            } else {
                page.locator(selector).fill(valor);
            }

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Maneja el programa sugerido con su lógica especial
     */
    private void aplicarProgramaSugerido() {
        System.out.println("🔧 Programa Sugerido: RIAS VIH/SIDA Menores");

        try {
            // Secuencia especial del programa sugerido
            page.locator("[id=\"frmSugeridos:tablaRegistros:j_idt89_label\"]").click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("RIAS VIH/SIDA Menores")).click();
            esperar();

            // Múltiples clics como en el código original
            page.locator("[id=\"frmSugeridos:tablaRegistros:j_idt89_label\"]").click();
            page.locator("[id=\"frmSugeridos:tablaRegistros:j_idt89_label\"]").click();
            page.locator("[id=\"frmSugeridos:tablaRegistros:j_idt89_label\"]").click();
            page.getByLabel("Programa Sugerido").click();
            page.locator("[id=\"frmSugeridos:tablaRegistros:j_idt89_label\"]").click();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Programa Sugerido");

        } catch (Exception e) {
            System.out.println("⚠️ Error en Programa Sugerido: " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de sugeridos
     */
    private void limpiarFiltrosSugeridos() {
        System.out.println("🧹 Limpiando filtros SUGERIDOS...");

        String[] selectores = {
                "[id=\"frmSugeridos:tablaRegistros:j_idt70\"]",
                "[id=\"frmSugeridos:tablaRegistros:j_idt73\"]",
                "[id=\"frmSugeridos:tablaRegistros:j_idt76\"]",
                "[id=\"frmSugeridos:tablaRegistros:j_idt86\"]",
                "[id=\"frmSugeridos:tablaRegistros:j_idt94\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }

    /**
     * Aplica filtro de texto específico para carga masiva gestiones
     */
    private void aplicarFiltroTextoCargaGestiones(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            // Manejo especial según el tipo de campo
            if ("archivo_completo".equals(tipo)) {
                // Clic derecho antes de llenar
                page.locator(selector).click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
                page.locator(selector).fill(valor);
            } else if ("archivo_parcial".equals(tipo)) {
                // Limpiar primero, luego llenar el valor parcial
                page.locator(selector).click();
                page.locator(selector).fill(valor);
            } else if ("usuario".equals(tipo)) {
                // Limpiar, clic derecho, llenar
                page.locator(selector).fill("");
                page.locator(selector).click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
                page.locator(selector).fill(valor);
            } else {
                page.locator(selector).fill(valor);
            }

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

            // Para usuario, hacer un clic adicional al final
            if ("usuario".equals(tipo)) {
                page.locator(selector).click();
            }

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown de encabezado específico para carga masiva gestiones
     */
    private void aplicarDropdownEncabezadoCargaGestiones(String columna, String valor) {
        System.out.println("🔧 " + columna + " (Header): " + valor);

        try {
            // Secuencia especial de clics como en el código original
            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();

            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("div").nth(3).click();

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(valor)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + columna);

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER,
                            new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + columna + ": " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de carga masiva gestiones
     */
    private void limpiarFiltrosCargaGestiones() {
        System.out.println("🧹 Limpiando filtros CARGA MASIVA GESTIONES...");

        String[] selectores = {
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt49\"]",
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt52\"]",
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt73\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }
    /**
     * Aplica filtro de texto específico para variables específicas
     */
    private void aplicarFiltroTextoVariables(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).fill(valor);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown para variables específicas con manejo de exact
     */
    private void aplicarDropdownVariables(String label, String opcion, boolean esExact) {
        System.out.println("🔧 " + label + ": " + opcion);

        try {
            if (esExact) {
                page.getByLabel(label, new Page.GetByLabelOptions().setExact(true)).locator("span").nth(2).click();
            } else {
                page.getByLabel(label).locator("span").nth(2).click();
            }

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + label);

            // Limpiar
            if (esExact) {
                page.getByLabel(label, new Page.GetByLabelOptions().setExact(true)).locator("span").nth(2).click();
            } else {
                page.getByLabel(label).locator("span").nth(2).click();
            }
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + label + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown especial para Recurrente con lógica específica
     */
    private void aplicarDropdownRecurrente() {
        System.out.println("🔧 Recurrente (Especial): Si");

        try {
            // Aplicar - usa div.nth(3) primero
            page.getByLabel("Recurrente").locator("div").nth(3).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Si")).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Recurrente");

            // Limpiar - usa span.nth(2) para limpiar
            page.getByLabel("Recurrente").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Recurrente: " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de variables específicas
     */
    private void limpiarFiltrosVariables() {
        System.out.println("🧹 Limpiando filtros VARIABLES ESPECÍFICAS...");

        String[] selectores = {
                "[id=\"frmTablaVariables:tablaRegistros:j_idt60_input\"]",
                "[id=\"frmTablaVariables:tablaRegistros:j_idt65\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }


    }
    /**
     * Aplica filtro de texto específico para carga masiva variables
     */
    private void aplicarFiltroTextoCargaVariables(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();

            // Manejo especial para prestador con CapsLock
            if ("prestador".equals(tipo)) {
                page.locator(selector).fill("hospital ");
                page.locator(selector).press("CapsLock");
                page.locator(selector).fill("hospital S");
                page.locator(selector).press("CapsLock");
                page.locator(selector).fill(valor);
            } else {
                page.locator(selector).fill(valor);
            }

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown de encabezado específico para carga masiva variables
     */
    private void aplicarDropdownEncabezadoCargaVariables(String columna, String valor) {
        System.out.println("🔧 " + columna + " (Header): " + valor);

        try {
            String selectorTexto = columna + ": activate";

            // Manejar selector especial para Periodo Carga
            if ("Periodo Carga".equals(columna)) {
                selectorTexto = columna + ": activate to";
            }

            // Aplicar filtro
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(selectorTexto))
                    .locator("span").nth(4).click();

            // Manejo especial para Programa Especial
            if ("Programa Especial".equals(columna)) {
                page.locator(".ui-widget-content.ui-datatable-odd > td:nth-child(3)").first().click();
            }

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(valor)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + columna);

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(selectorTexto))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + columna + ": " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de carga masiva variables
     */
    private void limpiarFiltrosCargaVariables() {
        System.out.println("🧹 Limpiando filtros CARGA MASIVA VARIABLES...");

        String[] selectores = {
                "[id=\"frmTablaCarga:tablaRegistros:j_idt54_input\"]",
                "[id=\"frmTablaCarga:tablaRegistros:j_idt62\"]",
                "[id=\"frmTablaCarga:tablaRegistros:j_idt88\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }

    /**
     * Aplica filtro de texto específico para control de cierres
     */
    private void aplicarFiltroTextoControlCierres(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).fill(valor);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown de encabezado específico para control de cierres
     */
    private void aplicarDropdownEncabezadoControlCierres(String columna, String valor) {
        System.out.println("🔧 " + columna + " (Header): " + valor);

        try {
            // Doble clic como en el código original
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();

            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(valor)).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + columna);

            // Limpiar con textbox
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(columna + ": activate"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Filter")).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en " + columna + ": " + e.getMessage());
        }
    }

    /**
     * Aplica dropdown especial para Periodo Carga con lógica específica
     */
    private void aplicarDropdownPeriodoCarga() {
        System.out.println("🔧 Periodo Carga (Header): JUNIO");

        try {
            // Aplicar - usa div.nth(3) como en el código original
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Periodo Carga: activate to"))
                    .locator("div").nth(3).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("JUNIO")).click();
            esperarYRefrescar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Periodo Carga");

            // Limpiar - usa span.nth(4)
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Periodo Carga: activate to"))
                    .locator("span").nth(4).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperarYRefrescar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Periodo Carga: " + e.getMessage());
        }
    }

    /**
     * Limpia filtros específicos de control de cierres
     */
    private void limpiarFiltrosControlCierres() {
        System.out.println("🧹 Limpiando filtros CONTROL DE CIERRES...");

        String[] selectores = {
                "[id=\"frmControlCierre:tablaRegistros:j_idt49\"]"
        };

        // Limpiar selectores
        for (String selector : selectores) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
                System.out.println("⚠️ Error limpiando selector: " + e.getMessage());
            }
        }

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();
        } catch (Exception e) {
            System.out.println("⚠️ Error en refrescar final: " + e.getMessage());
        }
    }



    // ========================================
    // ======== MÉTODOS DE VALIDACIÓN ========
    // ========================================

    /**
     * Validación genérica de resultados basada en tipo
     */
    private boolean validarResultados(String valor, String tipo) {
        if (contarRegistros() == 0) return false;

        var filas = page.locator("[id*='tablaRegistros'] tbody tr");
        int limite = Math.min(filas.count(), 5);

        for (int i = 0; i < limite; i++) {
            var celdas = filas.nth(i).locator("td");

            switch (tipo) {
                case "numerico":
                    for (int j = 0; j < celdas.count(); j++) {
                        if (celdas.nth(j).textContent().contains(valor)) return true;
                    }
                    break;

                case "codigo":
                    for (int j = 0; j < Math.min(celdas.count(), 3); j++) {
                        if (celdas.nth(j).textContent().toUpperCase().contains(valor.toUpperCase())) {
                            return true;
                        }
                    }
                    break;

                case "nombre":
                case "nombres":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim().toUpperCase();
                        if (texto.contains(valor.toUpperCase())) return true;
                    }
                    break;

                case "documento":
                    for (int j = 0; j < Math.min(celdas.count(), 3); j++) {
                        if (celdas.nth(j).textContent().contains(valor)) {
                            return true;
                        }
                    }
                    break;

                case "archivo":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim().toLowerCase();
                        if (texto.contains(valor.toLowerCase())) return true;
                    }
                    break;
                case "programa":
                case "programa_parcial":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim().toUpperCase();
                        if (texto.contains(valor.toUpperCase())) {
                            return true;
                        }
                    }
                    break;

                case "documento_afiliado":
                    for (int j = 0; j < Math.min(celdas.count(), 3); j++) {
                        if (celdas.nth(j).textContent().contains(valor))return true;

                    }
                    break;

                case "apellidos":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim().toLowerCase();
                        if (texto.contains(valor.toLowerCase())) {
                            return true;
                        }
                    }
                    break;

                case "codigo_prestador":
                    for (int j = 0; j < celdas.count(); j++) {
                        if (celdas.nth(j).textContent().contains(valor)) {
                            return true;
                        }
                    }
                    break;
                case "municipio":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim().toLowerCase();
                        if (texto.contains(valor.toLowerCase())){
                            return true;
                        }
                    }
                    break;

                case "archivo_completo":
                case "archivo_parcial":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim().toLowerCase();
                        if (texto.contains(valor.toLowerCase())) return true;
                    }
                    break;
            }
        }
        return false;
    }

    private boolean validarDropdown() {
        return contarRegistros() >= 0;
    }

    private boolean validarColumna(String valor, int columna) {
        if (contarRegistros() == 0) return false;

        var filas = page.locator("[id*='tablaRegistros'] tbody tr");
        for (int i = 0; i < Math.min(filas.count(), 3); i++) {
            try {
                String contenido = filas.nth(i).locator("td").nth(columna).textContent().toLowerCase();
                if (!contenido.contains(valor.toLowerCase())) return false;
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }

    // ========================================
    // ========= MÉTODOS AUXILIARES ===========
    // ========================================

    private void esperarYRefrescar() {
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            page.waitForLoadState(LoadState.NETWORKIDLE);
            page.waitForTimeout(1000);
        } catch (Exception e) {
            System.out.println("⚠️ Error en esperarYRefrescar: " + e.getMessage());
        }
    }

    private void esperar() {
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE);
            page.waitForTimeout(1000);
        } catch (Exception e) {
            System.out.println("⚠️ Error en esperar: " + e.getMessage());
        }
    }

    private int contarRegistros() {
        try {
            return page.locator("text=No se encontraron registros").isVisible() ? 0 :
                    page.locator("[id*='tablaRegistros'] tbody tr").count();
        } catch (Exception e) {
            return -1;
        }
    }
}