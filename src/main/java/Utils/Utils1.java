package Utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class Utils1 {


    private static Page paginaActual;


    public static void establecerPagina(Page page) {
        paginaActual = page;
    }


    public static Page obtenerPagina() {
        if (paginaActual == null) {
            throw new RuntimeException("❌ La página no ha sido inicializada. Llama a Utils.establecerPagina(page) primero.");
        }
        return paginaActual;
    }

    public static void imprimirEnConsola(String mensaje) {
        System.out.println(mensaje);
    }


    public static void seleccionarAfiliado() {
        Page page = Utils1.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils1.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tecnología");

                // 1. Localizar la tabla
                Locator tabla = page.locator("#frmAfiliadoLista\\:tablaRegistrosAfiliados_data");


                tabla.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 2. Obtener todas las filas de la tabla
                Locator filas = tabla.locator("tr");

                filas.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadFilas = filas.count();

                if (cantidadFilas > 0) {
                    // 3. Seleccionar índice aleatorio
                    int indiceAleatorio = (int) (Math.random() * cantidadFilas);

                    Utils1.imprimirEnConsola("📋 Total de tecnologías encontradas: " + cantidadFilas);
                    Utils1.imprimirEnConsola("🎲 Seleccionando tecnología en índice: " + indiceAleatorio);

                    // 4. Hacer scroll y click en la fila seleccionada
                    Locator filaSeleccionada = filas.nth(indiceAleatorio);
                    filaSeleccionada.scrollIntoViewIfNeeded();

                    String textoFila = filaSeleccionada.textContent().trim();
                    Utils1.imprimirEnConsola("📄 Tecnología seleccionada: " + textoFila);

                    filaSeleccionada.click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    Utils1.imprimirEnConsola("✅ Tecnología seleccionada exitosamente");
                    return;

                } else {
                    throw new Exception("No se encontraron filas en la tabla");
                }

            } catch (Exception e) {
                Utils1.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils1.imprimirEnConsola("❌ Error después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tecnología", e);
                }

                page.waitForTimeout(1000);
            }
        }
    }
}