package FiltrosBusquedad;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import com.microsoft.playwright.Page;

import java.util.Map;

public class FiltroAnticipos {
    private Page page;

    // Constantes
    private static final String[] SELECTORES = {
            "[id=\"frmAnticipos:tablaRegistros:j_idt59\"]",  // numerico
            "[id=\"frmAnticipos:tablaRegistros:j_idt91\"]",  // Prestador
            "[id=\"frmAnticipos:tablaRegistros:j_idt102\"]"   // usuario
    };

    private static final Map<String, Integer> COLUMNAS = Map.of(
            "Tipo", 2, "Estado", 3, "Clase", 4
    );

    public FiltroAnticipos(Page page) {
        this.page = page;
    }

    public void filtroAnticipos() {
        System.out.println("Ejecutando pruebas de filtros...");
        int inicial = contarRegistros();
        System.out.println("📊 Registros iniciales: " + inicial);

        // Pruebas de filtros
        probarFiltro(SELECTORES[0], "3", "numerico");
        //probarDropdowns();
        probarFiltro(SELECTORES[1], "centro clinico del norte", "proveedor");
        probarFiltro(SELECTORES[2], "rruaflor", "usuario");

        limpiarTodos();
        System.out.println(contarRegistros() >= inicial ?
                "✅ Pruebas completadas" : "⚠️ Discrepancia en registros");
    }

    private void probarFiltro(String selector, String valor, String tipo) {
        System.out.println("🔧 " + tipo + ": " + valor);

        page.locator(selector).fill(valor);
        if ("proveedor".equals(tipo)) {
            for (int i = 0; i < 10; i++) page.locator(selector).press("ArrowRight");
        } else {
            page.locator(selector).press("Tab");
        }

        esperar();
        boolean valido = validar(valor, tipo);
        System.out.println((valido ? "✅ " : "❌ ") + tipo);

        page.locator(selector).fill("");
        esperar();
    }

    private void probarDropdowns() {
        String[][] filtros = {{"Tipo", "Individual"}, {"Estado", "Autorizado"}, {"Clase", "General"}};

        for (String[] f : filtros) {
            System.out.println("🔧 " + f[0] + ": " + f[1]);

            // Aplicar filtro
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(f[0]))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(f[2])).click();
            esperar();

            boolean valido = validarColumna(f[1], COLUMNAS.get(f[0]));
            System.out.println((valido ? "✅ " : "❌ ") + f[0]);

            // Limpiar
            page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(f[0]))
                    .locator("span").nth(2).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("--")).click();
            esperar();
        }
    }

    private boolean validar(String valor, String tipo) {
        if (contarRegistros() == 0) return false;

        var filas = page.locator("[id*='tablaRegistros'] tbody tr");
        for (int i = 0; i < Math.min(filas.count(), 5); i++) {
            var celdas = filas.nth(i).locator("td");

            switch (tipo) {
                case "numerico":
                    for (int j = 0; j < celdas.count(); j++) {
                        if (celdas.nth(j).textContent().contains(valor)) return true;
                    }
                    break;
                case "proveedor":
                    if (celdas.nth(5).textContent().toLowerCase().contains(valor.toLowerCase()))
                        return true;
                    break;
                case "usuario":
                    for (int j = 0; j < celdas.count(); j++) {
                        String texto = celdas.nth(j).textContent().trim();
                        String usuario = texto.contains("(") ?
                                texto.substring(0, texto.indexOf("(")).trim() : texto;
                        if (usuario.equalsIgnoreCase(valor)) return true;
                    }
                    break;
            }
        }
        return false;
    }

    private boolean validarColumna(String valor, int columna) {
        if (contarRegistros() == 0) return false;

        var filas = page.locator("[id*='tablaRegistros'] tbody tr");
        for (int i = 0; i < Math.min(filas.count(), 3); i++) {
            String contenido = filas.nth(i).locator("td").nth(columna).textContent().toLowerCase();
            if (!contenido.contains(valor.toLowerCase())) return false;
        }
        return true;
    }

    private void esperar() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refrescar")).click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
        page.waitForTimeout(1000);
    }
    private int contarRegistros(){
        try{
            return page.locator("text=No se encontraron registros").isVisible() ? 0 :
                    page.locator("[id*='tablaRegistros'] tbody tr").count();
        }catch (Exception e) {
            return -1;
        }
    }

    private void limpiarTodos() {
        for (String selector : SELECTORES) {
            try {
                page.locator(selector).fill("");
            } catch (Exception e) {
            }
        }
        esperar();
    }}