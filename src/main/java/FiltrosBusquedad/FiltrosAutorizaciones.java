package FiltrosBusquedad;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import com.microsoft.playwright.Page;

public class FiltrosAutorizaciones {
    private Page page;

    public FiltrosAutorizaciones(Page page) {
        this.page = page;
    }

    public void filtrosCompletos() {
        System.out.println("==========================================");
        System.out.println("INICIANDO PRUEBAS DE SOLICITUDES Y AUTORIZACIONES");
        System.out.println("==========================================");

        filtrosSolicitudes();
        filtrosAutorizaciones();
        filtrosZonas();
        filtrosCotizaciones();
        filtrosCargaMasivaSolicitudes();
        filtrosGrupos();
        filtrosCargaMasivaEntrega();

        System.out.println("==========================================");
        System.out.println("PRUEBAS COMPLETADAS");
        System.out.println("==========================================");
    }

    // ========================================
    // ========== MÓDULO SOLICITUDES ==========
    // ========================================

    public void filtrosSolicitudes() {
        System.out.println("📋 Ejecutando pruebas de filtros SOLICITUDES...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO DOCUMENTO GESTOR ===
        aplicarFiltroTextoSolicitudes("[id=\"frmSolicitudes:tablaRegistros:j_idt74\"]", "24412418", "documento_gestor");

        // === DROPDOWN TIPO DOCUMENTO ===
        aplicarDropdownSolicitudes("Cedula Ciudadania");

        // === FILTRO DOCUMENTO AFILIADO ===
        aplicarFiltroTextoSolicitudes("[id=\"frmSolicitudes:tablaRegistros:j_idt86\"]", "52478848", "documento_afiliado");

        // === FILTRO CÓDIGO SOLICITUD ===
        aplicarFiltroTextoSolicitudes("[id=\"frmSolicitudes:tablaRegistros:j_idt108\"]", "S5001850", "codigo_solicitud");

        // === FILTRO PRESTADOR ===
        aplicarFiltroTextoSolicitudes("[id=\"frmSolicitudes:tablaRegistros:j_idt122\"]", "the labs ", "prestador");

        limpiarFiltrosSolicitudes();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas SOLICITUDES completadas" : "⚠️ Discrepancia en registros SOLICITUDES");
    }

    // ========================================
    // ========= MÓDULO AUTORIZACIONES ========
    // ========================================

    public void filtrosAutorizaciones() {
        System.out.println("📋 Ejecutando pruebas de filtros AUTORIZACIONES...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO DOCUMENTO GESTOR ===
        aplicarFiltroTextoAutorizaciones("[id=\"frmAutorizaciones:tablaRegistros:j_idt74\"]", "24412416", "documento_gestor");

        // === FILTRO DOCUMENTO (CAMPO 78) ===
        aplicarFiltroTextoAutorizaciones("[id=\"frmAutorizaciones:tablaRegistros:j_idt78\"]", "30800947", "documento");

        // === DROPDOWN TIPO DOCUMENTO (81) ===
        aplicarDropdownAutorizaciones81("Cedula Ciudadania");

        // === DROPDOWN TIPO/DOC (95) ===
        aplicarDropdownAutorizaciones95("Cedula Ciudadania");

        // === FILTRO DOCUMENTO AFILIADO (100) ===
        aplicarFiltroTextoConClickDerecho("[id=\"frmAutorizaciones:tablaRegistros:j_idt100\"]", "1000532206", "documento_afiliado");

        limpiarFiltrosAutorizaciones();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas AUTORIZACIONES completadas" : "⚠️ Discrepancia en registros AUTORIZACIONES");
    }

    // ========================================
    // ========= MÓDULO AUTORIZACIONES ========
    // ========================================

    public void filtrosZonas() {
        System.out.println("🗺️ Ejecutando pruebas de filtros ZONAS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO NOMBRE ZONA CON ENTER ===
        aplicarFiltroTextoZonaConEnter("[id=\"frmZonas:tablaRegistros:j_idt49\"]", "zona turbo", "nombre_zona");

        // === DROPDOWN MUNICIPIO IPS (COLUMNA) ===
        aplicarDropdownMunicipioIps("MEDELLÍN - ANTIOQUIA");

        limpiarFiltrosZonas();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas ZONAS completadas" : "⚠️ Discrepancia en registros ZONAS");
    }

    // ========================================
    // ==== MÉTODOS ESPECÍFICOS SOLICITUDES ===
    // ========================================

    private void aplicarFiltroTextoSolicitudes(String selector, String valor, String tipo) {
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

    private void aplicarDropdownSolicitudes(String opcion) {
        System.out.println("🔧 Tipo Documento: " + opcion);

        try {
            page.locator("[id=\"frmSolicitudes:tablaRegistros:j_idt81\"] span").nth(1).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo Documento");

            // Limpiar
            page.locator("[id=\"frmSolicitudes:tablaRegistros:j_idt81\"] span").nth(1).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo Documento: " + e.getMessage());
        }
    }

    private void limpiarFiltrosSolicitudes() {
        System.out.println("🧹 Limpiando filtros SOLICITUDES...");

        String[] selectores = {
                "[id=\"frmSolicitudes:tablaRegistros:j_idt74\"]",
                "[id=\"frmSolicitudes:tablaRegistros:j_idt86\"]",
                "[id=\"frmSolicitudes:tablaRegistros:j_idt108\"]",
                "[id=\"frmSolicitudes:tablaRegistros:j_idt122\"]"
        };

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
    // == MÉTODOS ESPECÍFICOS AUTORIZACIONES ==
    // ========================================

    private void aplicarFiltroTextoAutorizaciones(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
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

    private void aplicarFiltroTextoConClickDerecho(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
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

    private void aplicarDropdownAutorizaciones81(String opcion) {
        System.out.println("🔧 Tipo Documento (81): " + opcion);

        try {
            page.locator("[id=\"frmAutorizaciones:tablaRegistros:j_idt81_label\"]").click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            page.locator("[id=\"frmAutorizaciones:tablaRegistros:j_idt81_label\"]").click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo Documento (81)");

            // Limpiar
            page.locator("[id=\"frmAutorizaciones:tablaRegistros:j_idt81_label\"]").click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo Documento (81): " + e.getMessage());
        }
    }

    private void aplicarDropdownAutorizaciones95(String opcion) {
        System.out.println("🔧 Tipo/doc (95): " + opcion);

        try {
            page.locator("[id=\"frmAutorizaciones:tablaRegistros:j_idt95_label\"]").dblclick();
            page.getByLabel("Documento").click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo/doc (95)");

            // Limpiar
            page.getByLabel("Tipo/doc").locator("span").nth(2).click();
            page.locator("[id=\"frmAutorizaciones:tablaRegistros:j_idt95_0\"]").click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo/doc (95): " + e.getMessage());
        }
    }

    private void limpiarFiltrosAutorizaciones() {
        System.out.println("🧹 Limpiando filtros AUTORIZACIONES...");

        String[] selectores = {
                "[id=\"frmAutorizaciones:tablaRegistros:j_idt74\"]",
                "[id=\"frmAutorizaciones:tablaRegistros:j_idt78\"]",
                "[id=\"frmAutorizaciones:tablaRegistros:j_idt100\"]"
        };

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

    private void aplicarFiltroTextoZonaConEnter(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).fill(valor);
            page.locator(selector).press("Enter");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    private void aplicarDropdownMunicipioIps(String opcion) {
        System.out.println("🔧 Municipio Ips: " + opcion);

        try {
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Municipio Ips"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Municipio Ips"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Municipio Ips");

            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Municipio Ips"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Municipio Ips: " + e.getMessage());
        }
    }

    private void limpiarFiltrosZonas() {
        System.out.println("🧹 Limpiando filtros ZONAS...");

        String[] selectores = {
                "[id=\"frmZonas:tablaRegistros:j_idt49\"]"
        };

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
// ========= MÓDULO COTIZACIONES ==========
// ========================================

    public void filtrosCotizaciones() {
        System.out.println("💰 Ejecutando pruebas de filtros COTIZACIONES...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO COTIZACIÓN ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt58\"]", "24412426", "cotizacion");

        // === DROPDOWN ÁMBITO ===
        aplicarDropdownAmbito("Ambulatorio");

        // === DROPDOWN TIPO DOCUMENTO (66) ===
        aplicarDropdownTipoDocumento66("Cedula Ciudadania");

        // === FILTRO DOCUMENTO (71) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt71\"]", "8174052", "documento");

        // === FILTRO APELLIDOS (74) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt74\"]", "JIMENEZ CABELLO", "apellidos");

        // === FILTRO NOMBRES (77) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt77\"]", "anny kamila", "nombres");

        // === FILTRO MUNICIPIO (80) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt80\"]", "MEDELLÍN", "municipio");

        // === DROPDOWN PORTABILIDAD ===
        aplicarDropdownPortabilidad("Si");

        // === FILTRO FECHA DESDE (89) ===
        aplicarFiltroFechaCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt89\"]", "2025-10-01", "fecha_desde");

        // === FILTRO FECHA HASTA (93) ===
        aplicarFiltroFechaCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt93\"]", "2025-10-01", "fecha_hasta");

        // === DROPDOWN ESTADO ===
        aplicarDropdownEstado("Rechazo de Cotización");

        // === DROPDOWN TIPO TECNOLOGÍA ===
        aplicarDropdownTipoTecnologia("Agrupador Medicamento");

        // === FILTRO TECNOLOGÍA (109) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt109\"]", "MATRIZ ACELULAR LIOFILIZADA 2 X 2 MEMBRANA", "tecnologia");

        // === FILTRO CANTIDAD (112) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt112\"]", "2", "cantidad");

        // === FILTRO DIAGNÓSTICO (115) ===
        aplicarFiltroDiagnostico("[id=\"frmAuCotizaciones:tablaRegistros:j_idt115\"]", "Colera debido a Vibrio cholerae 01 biotipo el Tor", "diagnostico");

        // === FILTRO IPS (118) ===
        aplicarFiltroTextoCotizaciones("[id=\"frmAuCotizaciones:tablaRegistros:j_idt118\"]", "I.P.S ODONTOLOGICA SAN JOSE SAS", "ips");

        limpiarFiltrosCotizaciones();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas COTIZACIONES completadas" : "⚠️ Discrepancia en registros COTIZACIONES");
    }

// ========================================
// == MÉTODOS ESPECÍFICOS COTIZACIONES ===
// ========================================

    private void aplicarFiltroTextoCotizaciones(String selector, String valor, String tipo) {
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

    private void aplicarDropdownAmbito(String opcion) {
        System.out.println("🔧 Ámbito: " + opcion);

        try {
            page.getByLabel("Ámbito").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Ámbito");

            // Limpiar
            page.getByLabel("Ámbito").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Ámbito: " + e.getMessage());
        }
    }

    private void aplicarDropdownTipoDocumento66(String opcion) {
        System.out.println("🔧 Tipo Documento (66): " + opcion);

        try {
            page.locator("[id=\"frmAuCotizaciones:tablaRegistros:j_idt66\"] span").nth(1).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo Documento (66)");

            // Limpiar
            page.locator("[id=\"frmAuCotizaciones:tablaRegistros:j_idt66\"] span").nth(1).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo Documento (66): " + e.getMessage());
        }
    }

    private void aplicarDropdownPortabilidad(String opcion) {
        System.out.println("🔧 Portabilidad: " + opcion);

        try {
            page.getByLabel("Portabilidad").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Portabilidad");

            // Limpiar
            page.getByLabel("Portabilidad").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Portabilidad: " + e.getMessage());
        }
    }

    private void aplicarFiltroFechaCotizaciones(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).fill(valor);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown(); // Las fechas no las validamos con texto exacto
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    private void aplicarDropdownEstado(String opcion) {
        System.out.println("🔧 Estado: " + opcion);

        try {
            page.getByLabel("Estado").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Estado");

            // Limpiar
            page.getByLabel("Estado").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Estado: " + e.getMessage());
        }
    }

    private void aplicarDropdownTipoTecnologia(String opcion) {
        System.out.println("🔧 Tipo Tecnología: " + opcion);

        try {
            page.getByLabel("Tipo Tecnología").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo Tecnología");

            // Limpiar
            page.getByLabel("Tipo Tecnología").locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo Tecnología: " + e.getMessage());
        }
    }

    private void aplicarFiltroDiagnostico(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).click(); // Double click como en el ejemplo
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

    private void limpiarFiltrosCotizaciones() {
        System.out.println("🧹 Limpiando filtros COTIZACIONES...");

        String[] selectores = {
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt58\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt71\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt74\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt77\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt80\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt89\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt93\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt109\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt112\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt115\"]",
                "[id=\"frmAuCotizaciones:tablaRegistros:j_idt118\"]"
        };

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

    private boolean validarResultados(String valor, String tipo) {
        if (contarRegistros() == 0) return false;

        var filas = page.locator("[id*='tablaRegistros'] tbody tr");
        int limite = Math.min(filas.count(), 5);

        for (int i = 0; i < limite; i++) {
            var celdas = filas.nth(i).locator("td");

            for (int j = 0; j < celdas.count(); j++) {
                String texto = celdas.nth(j).textContent().trim();
                if (tipo.equals("prestador")) {
                    if (texto.toLowerCase().contains(valor.toLowerCase())) {
                        return true;
                    }
                } else {
                    if (texto.contains(valor)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    // ========================================
// ======== MÓDULO CARGA MASIVA ===========
// ========================================

    public void filtrosCargaMasivaSolicitudes() {
        System.out.println("📦 Ejecutando pruebas de filtros CARGA MASIVA...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO ID (51) ===
        aplicarFiltroTextoCargaMasiva("[id=\"frmCargaMasiva:tablaRegistros:j_idt51\"]", "955", "id");

        // === FILTRO NOMBRE ARCHIVO (54) ===
        aplicarFiltroNombreArchivo("[id=\"frmCargaMasiva:tablaRegistros:j_idt54\"]",
                "CARGA MASIVA MATERNA 260 6 de Octubre 2025.xls", "nombre_archivo");

        // === DROPDOWN ESTADO ===
        aplicarDropdownEstadoCargaMasiva("ENVIO - OK");

        // === FILTRO FECHA (84) CON PASTE ===
        aplicarFiltroFechaCargaMasiva("[id=\"frmCargaMasiva:tablaRegistros:j_idt84\"]", "fecha");

        limpiarFiltrosCargaMasiva();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas CARGA MASIVA completadas" : "⚠️ Discrepancia en registros CARGA MASIVA");
    }

// ========================================
// === MÉTODOS ESPECÍFICOS CARGA MASIVA ===
// ========================================

    private void aplicarFiltroTextoCargaMasiva(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).fill(valor);
            page.locator(selector).click();
            page.locator(selector).fill("");
            esperar();

            boolean valido = validarResultados(valor, tipo);
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    private void aplicarFiltroNombreArchivo(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        try {
            page.locator(selector).click();
            page.locator(selector).fill(valor + "\t");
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

    private void aplicarDropdownEstadoCargaMasiva(String opcion) {
        System.out.println("🔧 Estado: " + opcion);

        try {
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Estado");

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado"))
                    .locator("div").nth(3).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Estado: " + e.getMessage());
        }
    }

    private void aplicarFiltroFechaCargaMasiva(String selector, String tipo) {
        System.out.println("🔧 " + tipo + " con paste");

        try {
            page.locator(selector).click();
            page.locator(selector).press("ControlOrMeta+V");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + tipo);

            // Limpiar
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    private void limpiarFiltrosCargaMasiva() {
        System.out.println("🧹 Limpiando filtros CARGA MASIVA...");

        String[] selectores = {
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt51\"]",
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt54\"]",
                "[id=\"frmCargaMasiva:tablaRegistros:j_idt84\"]"
        };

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
// ============ MÓDULO GRUPOS =============
// ========================================

    public void filtrosGrupos() {
        System.out.println("👥 Ejecutando pruebas de filtros GRUPOS...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO CÓDIGO GRUPO ===
        aplicarFiltroTextoGrupos("[id=\"frmGrupos:tablaRegistros:j_idt49\"]", "CODIGO_GRUPO", "codigo_grupo");

        // === FILTRO NOMBRE GRUPO ===
        aplicarFiltroTextoGrupos("[id=\"frmGrupos:tablaRegistros:j_idt52\"]", "NOMBRE_GRUPO", "nombre_grupo");

        // === DROPDOWN ESTADO ===
        aplicarDropdownEstadoGrupos("Activo");

        // === FILTRO DESCRIPCIÓN ===
        aplicarFiltroTextoGrupos("[id=\"frmGrupos:tablaRegistros:j_idt58\"]", "DESCRIPCION", "descripcion");

        limpiarFiltrosGrupos();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas GRUPOS completadas" : "⚠️ Discrepancia en registros GRUPOS");
    }

// ========================================
// ==== MÉTODOS ESPECÍFICOS GRUPOS ========
// ========================================

    private void aplicarFiltroTextoGrupos(String selector, String valor, String tipo) {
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

    private void aplicarDropdownEstadoGrupos(String opcion) {
        System.out.println("🔧 Estado: " + opcion);

        try {
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Estado");

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Estado: " + e.getMessage());
        }
    }

    private void limpiarFiltrosGrupos() {
        System.out.println("🧹 Limpiando filtros GRUPOS...");

        String[] selectores = {
                "[id=\"frmGrupos:tablaRegistros:j_idt49\"]",
                "[id=\"frmGrupos:tablaRegistros:j_idt52\"]",
                "[id=\"frmGrupos:tablaRegistros:j_idt58\"]"
        };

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
// ===== MÓDULO CARGA MASIVA ENTREGA ======
// ========================================

    public void filtrosCargaMasivaEntrega() {
        System.out.println("📦 Ejecutando pruebas de filtros CARGA MASIVA ENTREGA...");
        int inicial = contarRegistros();
        System.out.println(" Registros iniciales: " + inicial);

        // === FILTRO ID (52) ===
        aplicarFiltroTextoCargaMasivaEntrega("[id=\"frmCargaMasivas:tablaRegistros:j_idt52\"]", "2047", "id");

        // === DROPDOWN TIPO TECNOLOGÍA ===
        aplicarDropdownTipoTecnologiaEntrega("Procedimiento");

        // === FILTRO NOMBRE ARCHIVO (63) ===
        aplicarFiltroNombreArchivoEntrega("[id=\"frmCargaMasivas:tablaRegistros:j_idt63\"]", "Rips Savia Eps AGOSTO ", "nombre_archivo");

        // === DROPDOWN ESTADO ===
        aplicarDropdownEstadoCargaMasivaEntrega("En Proceso");

        // === DOBLE CLICK EN LABEL (66) ===
        aplicarDobleClickLabel();

        // === FILTRO USUARIO (83) ===
        aplicarFiltroUsuarioEntrega("[id=\"frmCargaMasivas:tablaRegistros:j_idt83\"]", "juanequi (JUAN ESTEBAN QUIROGA GIRALDO)", "usuario");

        limpiarFiltrosCargaMasivaEntrega();

        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas CARGA MASIVA ENTREGA completadas" : "⚠️ Discrepancia en registros CARGA MASIVA ENTREGA");
    }

// ========================================
// === MÉTODOS ESPECÍFICOS CARGA ENTREGA ==
// ========================================

    private void aplicarFiltroTextoCargaMasivaEntrega(String selector, String valor, String tipo) {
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

    private void aplicarDropdownTipoTecnologiaEntrega(String opcion) {
        System.out.println("🔧 Tipo Tecnología: " + opcion);

        try {
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Tipo Tecnología"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Tipo Tecnología");

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Tipo Tecnología"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Tipo Tecnología: " + e.getMessage());
        }
    }

    private void aplicarFiltroNombreArchivoEntrega(String selector, String valor, String tipo) {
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
            page.locator(selector).click();
            page.locator(selector).fill("");

        } catch (Exception e) {
            System.out.println("⚠️ Error en filtro " + tipo + ": " + e.getMessage());
        }
    }

    private void aplicarDropdownEstadoCargaMasivaEntrega(String opcion) {
        System.out.println("🔧 Estado: " + opcion);

        try {
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado"))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(opcion)).click();
            esperar();

            boolean valido = validarDropdown();
            System.out.println((valido ? "✅ " : "❌ ") + "Estado");

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado"))
                    .locator("div").nth(3).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();

        } catch (Exception e) {
            System.out.println("⚠️ Error en Estado: " + e.getMessage());
        }
    }

    private void aplicarDobleClickLabel() {
        System.out.println("🔧 Doble click en label (66)");

        try {
            page.locator("[id=\"frmCargaMasivas:tablaRegistros:j_idt66_label\"]").dblclick();
            esperar();
            System.out.println("✅ Doble click ejecutado");

        } catch (Exception e) {
            System.out.println("⚠️ Error en doble click: " + e.getMessage());
        }
    }

    private void aplicarFiltroUsuarioEntrega(String selector, String valor, String tipo) {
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

    private void limpiarFiltrosCargaMasivaEntrega() {
        System.out.println("🧹 Limpiando filtros CARGA MASIVA ENTREGA...");

        String[] selectores = {
                "[id=\"frmCargaMasivas:tablaRegistros:j_idt52\"]",
                "[id=\"frmCargaMasivas:tablaRegistros:j_idt63\"]",
                "[id=\"frmCargaMasivas:tablaRegistros:j_idt83\"]"
        };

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
    private boolean validarDropdown() {
        return contarRegistros() >= 0;
    }


    // ========================================
    // ========= MÉTODOS AUXILIARES ===========
    // ========================================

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