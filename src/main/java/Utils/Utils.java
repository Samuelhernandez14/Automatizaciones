package Utils;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.Random;
import java.util.regex.Pattern;

public class Utils {
    // Variables del sistema
    private static final String BASE_URL = "http://10.250.3.66:8080/savia/";
    private static final String USUARIO = "abedoyam";
    private static final String CONTRASENA = "31ca3jqC";

    // Variables para navegador
    private static Browser browser;
    private static BrowserContext context;
    public static Page page;

    // Configurar navegador para ver en tiempo real
    public static void configurarNavegador() {
        Playwright playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)  // Para ver el navegador
                .setSlowMo(1000));   // Ralentizar acciones para observar

        context = browser.newContext();
        page = context.newPage();
    }

    // Obtener página actual
    public static Page obtenerPagina() {
        return page;
    }

    // Navegar a URL base
    public static void navegarAUrl() {
        page.navigate(BASE_URL);
    }

    // Obtener credenciales
    public static String obtenerUsuario() {
        return USUARIO;
    }

    public static String obtenerContrasena() {
        return CONTRASENA;
    }

    // Cerrar navegador
    public static void cerrarNavegador() {
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
    }

    // Método para hacer clic en elementos por role y nombre
    public static void hacerClicPorRole(AriaRole role, String nombre) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(nombre)).click();
    }

    // Método para llenar campos de texto
    public static void llenarCampoTexto(String nombre, String valor) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(nombre)).fill(valor);
    }

    // Método para hacer clic en campos de texto
    public static void hacerClicEnCampoTexto(String nombre) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(nombre)).click();
    }



    // Método para hacer clic por título
    public static void hacerClicPorTitulo(String titulo) {
        page.getByTitle(titulo).click();
    }

    // Método para hacer clic en elementos con label y locator específico
    public static void hacerClicEnElementoConFiltro(String label, String texto) {
        page.getByLabel(label).locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^" + texto + "$"))).click();
    }

    // Método para hacer clic usando un selector específico
    public static void hacerClicPorSelector(String selector) {
        page.locator(selector).click();
    }

    // Método para hacer clic en elementos con label exacto y filtro de texto
    public static void hacerClicEnElementoConLabelExacto(String label, String texto) {
        page.getByLabel(label, new Page.GetByLabelOptions().setExact(true))
                .locator("div")
                .filter(new Locator.FilterOptions().setHasText(Pattern.compile("^" + texto + "$")))
                .click();
    }

    // Método para hacer clic en columnheader (encabezado de columna)
    public static void hacerClicEnColumnHeader(String nombre) {
        page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(nombre)).click();
    }

    // Método para hacer clic en botón por name
    public static void hacerClicPorName(String name) {
        page.locator("button[name=\"" + name + "\"]").click();
    }

    // Método para hacer clic en botón de confirmación específico por ID
    public static void hacerClicEnBotonConfirmacionPorId(String id) {
        page.locator("[id='" + id + "']").click();
    }




    // Método combinado: escribir texto y presionar Enter
    public static void escribirTextoYPresionarEnter(String id, String texto) {
        page.locator("[id='" + id + "']").fill(texto);
        page.locator("[id='" + id + "']").press("Enter");
    }


    // Método para obtener texto usando selector de atributo id
    public static String obtenerTextoPorIdAtributo(String id) {
        return page.locator("[id='" + id + "']").textContent();
    }

    // Método para imprimir en consola
    public static void imprimirEnConsola(String mensaje) {
        System.out.println(mensaje);
    }

    // Método para obtener los datos de la primera fila dinámicamente
    public static String[] obtenerPrimeraFilaDeGridCells() {
        try {
            Locator gridcells = page.getByRole(AriaRole.GRIDCELL);

            if (gridcells.count() >= 4) {
                return new String[]{
                        gridcells.nth(0).textContent().trim(), // Nombre
                        gridcells.nth(1).textContent().trim(), // Descripción
                        gridcells.nth(2).textContent().trim(), // Activo
                        gridcells.nth(3).textContent().trim()  // Fecha
                };
            } else {
                Utils.imprimirEnConsola("⚠️ Se encontraron menos de 4 GridCells: " + gridcells.count());
                return new String[0];
            }

        } catch (Exception e) {
            Utils.imprimirEnConsola("Error al obtener GridCells: " + e.getMessage());
            return new String[0];
        }
    }

    // Método para hacer clic usando selector CSS con nth()
    public static void hacerClicPorSelectorConNth(String selector, int indice) {
        page.locator(selector).nth(indice).click();
    }

    // Método para seleccionar un perfil por nombre en listitem
    public static void seleccionarPerfilEnListitem(String nombrePerfil) {
        page.getByRole(AriaRole.LISTITEM, new Page.GetByRoleOptions().setName(nombrePerfil))
                .locator("span").click();
    }

    // Método específico para seleccionar el perfil "Perfil para adjunta anexos en"
    public static void seleccionarPerfilAdjuntaAnexos() {
        seleccionarPerfilEnListitem("Perfil para adjunta anexos en");
    }

    // Método específico para seleccionar el perfil "Perfil para la acción generar" (con div en lugar de span)
    public static void seleccionarPerfilAccionGenerar() {
        page.getByRole(AriaRole.LISTITEM, new Page.GetByRoleOptions().setName("Perfil para la acción generar"))
                .locator("div").first().click();
    }

    public static void seleccionarTipoDocumentoDinamico() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tipo de documento");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                        new Page.GetByRoleOptions().setName("Tipo Documento*"));
                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrear\\:tipoDocumento_panel");
                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    int indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                    String tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();

                    Utils.imprimirEnConsola("📄 Seleccionando tipo de documento: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Tipo de documento seleccionado exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tipo de documento después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tipo de documento", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void seleccionarCargo() {
        try {
            // Esperar a que el dropdown se abra y las opciones sean visibles
            Utils.obtenerPagina().locator("#frmCrear\\:cargo_items").waitFor();

            // Obtener todas las opciones de cargo (li elements dentro del ul)
            Locator opciones = Utils.obtenerPagina().locator("#frmCrear\\:cargo_items li");
            int cantidadOpciones = opciones.count();

            if (cantidadOpciones > 0) {
                // Seleccionar un índice aleatorio
                int indiceAleatorio = (int) (Math.random() * cantidadOpciones);

                // Obtener el texto de la opción seleccionada para logging
                String cargoSeleccionado = opciones.nth(indiceAleatorio).textContent().trim();
                Utils.imprimirEnConsola("👨‍💼 Seleccionando cargo: " + cargoSeleccionado);

                // Hacer clic en la opción seleccionada
                opciones.nth(indiceAleatorio).click();
            } else {
                Utils.imprimirEnConsola("❌ No se encontraron opciones de cargo");
            }

        } catch (Exception e) {
            Utils.imprimirEnConsola("Error al seleccionar cargo: " + e.getMessage());
            e.printStackTrace();
        }
    }



    public static void seleccionarArea() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar medida provisional");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Area*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrear\\:area_items");


                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }



    public static void seleccionarRolPlaywright() {
        try {
            // Hacer clic para abrir el dropdown
            Utils.obtenerPagina().locator("[id=\"frmCrear:roles_label\"]").click();

            // Esperar un momento
            Thread.sleep(1000);

            // Seleccionar la opción específica que detectó Playwright
            Utils.obtenerPagina().getByRole(AriaRole.LISTITEM,
                            new Page.GetByRoleOptions().setName("Aseguramiento Analista: Gesti"))
                    .locator("span").click();

            Utils.imprimirEnConsola("✅ Rol seleccionado: Aseguramiento Analista: Gesti");

        } catch (Exception e) {
            Utils.imprimirEnConsola("❌ Error al seleccionar rol: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public static void hacerScrollHastaFechaNotificación() {
        try {
            page.locator("text=Fecha Notificación").scrollIntoViewIfNeeded();
            Utils.imprimirEnConsola("📜 Scroll hasta Fecha Notificación");
            Thread.sleep(300);
        } catch (Exception e) {
            Utils.imprimirEnConsola("❌ Error al hacer scroll: " + e.getMessage());
            e.printStackTrace();
        }
    }




    public static void seleccionarMedida() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar medida provisional");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Medida Provisional*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrear\\:medidaProvisional_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void seleccionarTipoJuzgado() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar medida provisional");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Juzgado*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrear\\:juzgado_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void seleccionarProceso() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar medida provisional");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Proceso*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmEditarEstadoAdicional\\:proceso_items");


                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }



    public static void hacerScrollHastaModificar() {
        try {
            Locator botonModificar = page.locator("#frmEditarEstadoAdicional\\:j_idt594");

            botonModificar.scrollIntoViewIfNeeded();
            Utils.imprimirEnConsola("📜 Scroll hasta botón Modificar");

            Thread.sleep(800);

            // Intentar hacer clic 3 veces con pausas
            for (int i = 1; i <= 1; i++) {
                botonModificar.click(new Locator.ClickOptions().setForce(true));
                Utils.imprimirEnConsola("✅ Clic en botón Modificar (intento " + i + ")");
                Thread.sleep(500);
            }

        } catch (Exception e) {
            Utils.imprimirEnConsola("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }



    public static void seleccionarAbogado() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tipo de documento");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Abogado*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearDocumentoPoder\\:abogado_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando tipo de documento: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Tipo de documento seleccionado exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tipo de documento después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tipo de documento", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }






    //prestadores
    public static void seleccionarTecnologiaAleatoria() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tecnología");

                // 1. Localizar la tabla
                Locator tabla = page.locator("#frmTecnologiaBusqueda\\:tablaRegistrosTecnologias_data");

                tabla.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 2. Obtener todas las filas de la tabla (excluyendo encabezados si los hay)
                Locator filas = tabla.locator("tr");

                filas.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadFilas = filas.count();

                if (cantidadFilas > 0) {
                    // 3. Seleccionar índice aleatorio
                    int indiceAleatorio = (int) (Math.random() * cantidadFilas);

                    Utils.imprimirEnConsola("📋 Total de tecnologías encontradas: " + cantidadFilas);
                    Utils.imprimirEnConsola("🎲 Seleccionando tecnología en índice: " + indiceAleatorio);

                    // 4. Hacer scroll y click en la fila seleccionada
                    Locator filaSeleccionada = filas.nth(indiceAleatorio);
                    filaSeleccionada.scrollIntoViewIfNeeded();

                    // Opcional: obtener texto de la fila para logging
                    String textoFila = filaSeleccionada.textContent().trim();
                    Utils.imprimirEnConsola("📄 Tecnología seleccionada: " + textoFila);

                    filaSeleccionada.click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    Utils.imprimirEnConsola("✅ Tecnología seleccionada exitosamente");
                    return;

                } else {
                    throw new Exception("No se encontraron filas en la tabla");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tecnología después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tecnología", e);
                }

                page.waitForTimeout(1000);
            }
        }
    }

    public static void tipoPrestracion() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tipo de documento");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Tipo Prestación*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearItemAdicional\\:tipoPresentacion_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando tipo de documento: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Tipo de documento seleccionado exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tipo de documento después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tipo de documento", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }
    public static void tipoServicio() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tipo de servicio");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Tipo de Servicio*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearItemAdicional\\:tipoServicio_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando tipo de servicio: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Tipo de servicio seleccionado exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tipo de servicio después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tipo de servicio", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void causa() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar causa");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Causa*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearItemAdicional\\:tutelaCausa_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando causa: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Causa seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar causa después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar causa", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void presentacion() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar presentación");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Presentación*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearItemAdicional\\:presentacion_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando presentación: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Presentación seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar presentación después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar presentación", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void Prescripción() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tecnología");

                // 1. Localizar la tabla
                Locator tabla = page.locator("#frmPrestadorPrescripcion\\:tablaRegistrosPrescripcion_data");



                tabla.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 2. Obtener todas las filas de la tabla (excluyendo encabezados si los hay)
                Locator filas = tabla.locator("tr");

                filas.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadFilas = filas.count();

                if (cantidadFilas > 0) {
                    // 3. Seleccionar índice aleatorio
                    int indiceAleatorio = (int) (Math.random() * cantidadFilas);

                    Utils.imprimirEnConsola("📋 Total de tecnologías encontradas: " + cantidadFilas);
                    Utils.imprimirEnConsola("🎲 Seleccionando tecnología en índice: " + indiceAleatorio);

                    // 4. Hacer scroll y click en la fila seleccionada
                    Locator filaSeleccionada = filas.nth(indiceAleatorio);
                    filaSeleccionada.scrollIntoViewIfNeeded();

                    // Opcional: obtener texto de la fila para logging
                    String textoFila = filaSeleccionada.textContent().trim();
                    Utils.imprimirEnConsola("📄 Tecnología seleccionada: " + textoFila);

                    filaSeleccionada.click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    Utils.imprimirEnConsola("✅ Tecnología seleccionada exitosamente");
                    return;

                } else {
                    throw new Exception("No se encontraron filas en la tabla");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tecnología después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tecnología", e);
                }

                page.waitForTimeout(1000);
            }
        }
    }
    public static void diagnostico() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar tecnología");

                // 1. Localizar la tabla
                Locator tabla = page.locator("#frmDiagnosticoBusqueda\\:tablaRegistrosDiagnoticos_data");


                tabla.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 2. Obtener todas las filas de la tabla (excluyendo encabezados si los hay)
                Locator filas = tabla.locator("tr");

                filas.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadFilas = filas.count();

                if (cantidadFilas > 0) {
                    // 3. Seleccionar índice aleatorio
                    int indiceAleatorio = (int) (Math.random() * cantidadFilas);

                    Utils.imprimirEnConsola("📋 Total de tecnologías encontradas: " + cantidadFilas);
                    Utils.imprimirEnConsola("🎲 Seleccionando tecnología en índice: " + indiceAleatorio);

                    // 4. Hacer scroll y click en la fila seleccionada
                    Locator filaSeleccionada = filas.nth(indiceAleatorio);
                    filaSeleccionada.scrollIntoViewIfNeeded();

                    // Opcional: obtener texto de la fila para logging
                    String textoFila = filaSeleccionada.textContent().trim();
                    Utils.imprimirEnConsola("📄 Tecnología seleccionada: " + textoFila);

                    filaSeleccionada.click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    Utils.imprimirEnConsola("✅ Tecnología seleccionada exitosamente");
                    return;

                } else {
                    throw new Exception("No se encontraron filas en la tabla");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar tecnología después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar tecnología", e);
                }

                page.waitForTimeout(1000);
            }
        }
    }

    public static void hacerScrollHastaAdicionar() {
        try {
            Locator botonModificar = page.locator("#frmCrearItemAdicional\\:j_idt846");




            botonModificar.scrollIntoViewIfNeeded();
            Utils.imprimirEnConsola("📜 Scroll hasta botón Modificar");

            Thread.sleep(800);

            // Intentar hacer clic 3 veces con pausas
            for (int i = 1; i <= 1; i++) {
                botonModificar.click(new Locator.ClickOptions().setForce(true));
                Utils.imprimirEnConsola("✅ Clic en botón Modificar (intento " + i + ")");
                Thread.sleep(500);
            }

        } catch (Exception e) {
            Utils.imprimirEnConsola("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }



    public static void navegarATutelas(Page page) {
        String url = "http://10.250.3.66:8080/savia/tutela/tutelas.faces";
        page.navigate(url);

        // Espera a que la página esté completamente cargada
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Log opcional para confirmar la navegación
        System.out.println("Navegado exitosamente a: " + url);
    }

    public static void proceso() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar presentación");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Proceso*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearEstadoAdicional\\:proceso_items");


                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando presentación: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Presentación seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar presentación después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar presentación", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void estado() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar Estado");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator comboboxEstado = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Estado*"))
                        .last();

                comboboxEstado.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                comboboxEstado.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panelEstado = page.locator("#frmCrearEstadoAdicional\\:estado_items");

                panelEstado.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator itemsEstado = panelEstado.locator(".ui-selectonemenu-item");
                itemsEstado.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpcionesEstado = itemsEstado.count();
                String estadoSeleccionado = "";

                if (cantidadOpcionesEstado > 0) {
                    // Buscar un índice válido (que no sea una opción excluida)
                    int indiceAleatorio;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpcionesEstado * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpcionesEstado);
                        estadoSeleccionado = itemsEstado.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean opciones excluidas
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas para Estado después de " + intentosSeleccion + " intentos");
                        }
                    } while (estadoSeleccionado.equals("--") ||
                            estadoSeleccionado.isEmpty() ||
                            estadoSeleccionado.equals("SANCION CONFIRMA MP") ||
                            estadoSeleccionado.equals("Nulidad Tutela"));

                    Utils.imprimirEnConsola("📄 Seleccionando Estado: " + estadoSeleccionado);

                    // Click con scroll automático
                    itemsEstado.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    itemsEstado.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panelEstado.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Estado seleccionado exitosamente: " + estadoSeleccionado);

                    // AQUI ES DONDE AÑADES LA LÓGICA PARA LLAMAR A sentidoFallo()
                    if (estadoSeleccionado.equalsIgnoreCase("Fallo")) {
                        Utils.imprimirEnConsola("Detectado 'Fallo' en Estado. Procediendo a seleccionar 'Sentido del Fallo'.");
                        sentidoFallo(); // Llama a tu método sentidoFallo()
                    }
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel de Estado");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + " al seleccionar Estado: " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar Estado después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar Estado", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void sentidoFallo(){
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar presentación");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Sentido del Fallo*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearEstadoAdicional\\:fallo_items");


                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando presentación: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Presentación seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar presentación después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar presentación", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void editarTutelaNuevaAleatoria() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔍 Buscando tutelas nuevas disponibles (Intento " + intento + ")");

                // Primero contar cuántas "Tutela Nueva" hay
                int contadorTutelasNuevas = 0;
                int filaActual = 0;
                int filasVacias = 0;
                int maxFilasVacias = 5;

                // Primera pasada: contar tutelas nuevas
                // El selector correcto es para las celdas de la columna "Estado Actual"
                while (filasVacias < maxFilasVacias) {
                    try {
                        // Selector para la tabla completa con el ID específico
                        String selectorTabla = "#frmTutelas\\:tablaRegistros_data";
                        // Selector para la fila específica dentro del tbody de la tabla
                        String selectorFila = selectorTabla + " > tr:nth-child(" + (filaActual + 1) + ")";
                        // Selector para la celda de Estado Actual (columna 8)
                        String selectorCelda = selectorFila + " > td:nth-child(8)";
                        Locator celdaEstado = page.locator(selectorCelda);

                        celdaEstado.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        String valorCelda = celdaEstado.textContent().trim();
                        Utils.imprimirEnConsola("📋 Fila " + (filaActual + 1) + ": " + valorCelda);

                        if (valorCelda.equalsIgnoreCase("Tutela Nueva")) {
                            contadorTutelasNuevas++;
                            Utils.imprimirEnConsola("✅ Tutela Nueva encontrada en fila " + (filaActual + 1));
                        }

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                // Verificar si encontramos alguna Tutela Nueva
                if (contadorTutelasNuevas == 0) {
                    throw new Exception("No se encontraron tutelas con estado 'Tutela Nueva'");
                }

                Utils.imprimirEnConsola("📊 Total de Tutelas Nuevas encontradas: " + contadorTutelasNuevas);

                // Generar número aleatorio entre 0 y contadorTutelasNuevas-1
                int tutelaObjetivo = (int) (Math.random() * contadorTutelasNuevas);
                Utils.imprimirEnConsola("🎲 Seleccionando la tutela número: " + (tutelaObjetivo + 1) + " de " + contadorTutelasNuevas);

                // Segunda pasada: encontrar la tutela en la posición aleatoria
                int contadorActual = 0;
                filaActual = 0;
                filasVacias = 0;
                int filaSeleccionada = -1;

                while (filasVacias < maxFilasVacias && filaSeleccionada == -1) {
                    try {
                        String selectorTabla = "#frmTutelas\\:tablaRegistros_data";
                        String selectorFila = selectorTabla + " > tr:nth-child(" + (filaActual + 1) + ")";
                        String selectorCelda = selectorFila + " > td:nth-child(8)";
                        Locator celdaEstado = page.locator(selectorCelda);

                        celdaEstado.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        String valorCelda = celdaEstado.textContent().trim();

                        if (valorCelda.equalsIgnoreCase("Tutela Nueva")) {
                            if (contadorActual == tutelaObjetivo) {
                                filaSeleccionada = filaActual;
                                break;
                            }
                            contadorActual++;
                        }

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (filaSeleccionada == -1) {
                    throw new Exception("No se pudo seleccionar la fila objetivo");
                }

                Utils.imprimirEnConsola("🎯 Fila seleccionada: " + (filaSeleccionada + 1));

                // Construir el selector del botón editar usando el name del botón
                // Formato: button[name="frmTutelas:tablaRegistros:X:j_idt51"]
                String selectorBotonEditar = "button[name='frmTutelas:tablaRegistros:" + filaSeleccionada + ":j_idt50']";

                // Hacer clic en el botón editar
                Locator botonEditar = page.locator(selectorBotonEditar);

                botonEditar.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                botonEditar.scrollIntoViewIfNeeded();
                botonEditar.click();

                Utils.imprimirEnConsola("✅ Clic exitoso en botón editar de la fila " + (filaSeleccionada + 1));

                page.waitForTimeout(1000);

                return;

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al buscar/editar Tutela Nueva después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo editar una Tutela Nueva", e);
                }

                page.waitForTimeout(2000);
            }
        }
    }


    public static void hacerClicBotonAgregarAleatorio() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔍 Buscando botones 'Agregar' disponibles (Intento " + intento + ")");

                // Contar cuántos botones "Agregar" hay (j_idt52)
                int contadorBotones = 0;
                int filaActual = 0;
                int filasVacias = 0;
                int maxFilasVacias = 5;

                // Primera pasada: contar botones disponibles
                while (filasVacias < maxFilasVacias) {
                    try {
                        String selectorBoton = "button[name='frmTutelas:tablaRegistros:" + filaActual + ":j_idt52']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        contadorBotones++;
                        Utils.imprimirEnConsola("✅ Botón 'Agregar' encontrado en índice " + filaActual);

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (contadorBotones == 0) {
                    throw new Exception("No se encontraron botones 'Agregar' disponibles");
                }

                Utils.imprimirEnConsola("📊 Total de botones 'Agregar' encontrados: " + contadorBotones);

                // Generar número aleatorio entre 0 y contadorBotones-1
                int botonObjetivo = (int) (Math.random() * contadorBotones);
                Utils.imprimirEnConsola("🎲 Seleccionando el botón número: " + (botonObjetivo + 1) + " de " + contadorBotones);

                // Segunda pasada: encontrar el botón en la posición aleatoria
                int contadorActual = 0;
                filaActual = 0;
                filasVacias = 0;
                int indiceSeleccionado = -1;

                while (filasVacias < maxFilasVacias && indiceSeleccionado == -1) {
                    try {
                        String selectorBoton = "button[name='frmTutelas:tablaRegistros:" + filaActual + ":j_idt52']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        if (contadorActual == botonObjetivo) {
                            indiceSeleccionado = filaActual;
                            break;
                        }
                        contadorActual++;

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (indiceSeleccionado == -1) {
                    throw new Exception("No se pudo seleccionar el botón objetivo");
                }

                Utils.imprimirEnConsola("🎯 Índice seleccionado: " + indiceSeleccionado);

                // Hacer clic en el botón seleccionado
                String selectorBotonFinal = "button[name='frmTutelas:tablaRegistros:" + indiceSeleccionado + ":j_idt52']";
                Locator botonFinal = page.locator(selectorBotonFinal);

                botonFinal.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                botonFinal.scrollIntoViewIfNeeded();
                botonFinal.click();

                Utils.imprimirEnConsola("✅ Clic exitoso en botón 'Agregar' del índice " + indiceSeleccionado);

                page.waitForTimeout(1000);

                return;

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al hacer clic en botón 'Agregar' después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo hacer clic en botón 'Agregar'", e);
                }

                page.waitForTimeout(2000);
            }
        }
    }

    public static void seleccionarResponsable(){
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar presentación");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Responsable*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCambiarResponsable\\:responsable_items");



                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando presentación: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Presentación seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar presentación después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar presentación", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void hacerClicBotonEliminarAleatorio() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔍 Buscando botones 'Agregar' disponibles (Intento " + intento + ")");

                // Contar cuántos botones "Agregar" hay (j_idt52)
                int contadorBotones = 0;
                int filaActual = 0;
                int filasVacias = 0;
                int maxFilasVacias = 5;

                // Primera pasada: contar botones disponibles
                while (filasVacias < maxFilasVacias) {
                    try {
                        String selectorBoton = "button[name='frmTutelas:tablaRegistros:" + filaActual + ":j_idt53']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        contadorBotones++;
                        Utils.imprimirEnConsola("✅ Botón 'Agregar' encontrado en índice " + filaActual);

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (contadorBotones == 0) {
                    throw new Exception("No se encontraron botones 'Agregar' disponibles");
                }

                Utils.imprimirEnConsola("📊 Total de botones 'Agregar' encontrados: " + contadorBotones);

                // Generar número aleatorio entre 0 y contadorBotones-1
                int botonObjetivo = (int) (Math.random() * contadorBotones);
                Utils.imprimirEnConsola("🎲 Seleccionando el botón número: " + (botonObjetivo + 1) + " de " + contadorBotones);

                // Segunda pasada: encontrar el botón en la posición aleatoria
                int contadorActual = 0;
                filaActual = 0;
                filasVacias = 0;
                int indiceSeleccionado = -1;

                while (filasVacias < maxFilasVacias && indiceSeleccionado == -1) {
                    try {
                        String selectorBoton = "button[name='frmTutelas:tablaRegistros:" + filaActual + ":j_idt52']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        if (contadorActual == botonObjetivo) {
                            indiceSeleccionado = filaActual;
                            break;
                        }
                        contadorActual++;

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (indiceSeleccionado == -1) {
                    throw new Exception("No se pudo seleccionar el botón objetivo");
                }

                Utils.imprimirEnConsola("🎯 Índice seleccionado: " + indiceSeleccionado);

                // Hacer clic en el botón seleccionado
                String selectorBotonFinal = "button[name='frmTutelas:tablaRegistros:" + indiceSeleccionado + ":j_idt53']";
                Locator botonFinal = page.locator(selectorBotonFinal);

                botonFinal.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                botonFinal.scrollIntoViewIfNeeded();
                botonFinal.click();

                Utils.imprimirEnConsola("✅ Clic exitoso en botón 'Agregar' del índice " + indiceSeleccionado);

                page.waitForTimeout(1000);

                return;

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al hacer clic en botón 'Agregar' después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo hacer clic en botón 'Agregar'", e);
                }

                page.waitForTimeout(2000);
            }


        }




}
    public static void navegarAJuzgados(Page page) {
        String url = "http://10.250.3.66:8080/savia/tutela/juzgados.faces";
        page.navigate(url);

        // Espera a que la página esté completamente cargada
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Log opcional para confirmar la navegación
        System.out.println("Navegado exitosamente a: " + url);
    }

    public static void seleccionarTipo(){
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar presentación");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Tipo*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearContactoJuzgado\\:tipoContacto_items");



                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando presentación: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Presentación seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar presentación después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar presentación", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void seleccionarEstadoActivo() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar estado activo");

                // Generar selección aleatoria
                Random random = new Random();
                boolean seleccionarSi = random.nextBoolean();
                String opcionSeleccionada = seleccionarSi ? "Si" : "No";

                Utils.imprimirEnConsola("🎲 Opción seleccionada aleatoriamente: " + opcionSeleccionada);

                // Localizar y hacer clic en la opción
                Locator opcion = page.locator("div")
                        .filter(new Locator.FilterOptions()
                                .setHasText(Pattern.compile("^" + opcionSeleccionada + "$")));

                opcion.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                opcion.click(new Locator.ClickOptions()
                        .setForce(false)
                        .setTimeout(5000));

                // Esperar un momento para que se aplique el cambio
                page.waitForTimeout(500);

                Utils.imprimirEnConsola("✅ Estado activo seleccionado exitosamente: " + opcionSeleccionada);
                return; // Salir si fue exitoso

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar estado activo después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar estado activo", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void hacerClicBotonEliminar() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔍 Buscando botones 'Agregar' disponibles (Intento " + intento + ")");

                // Contar cuántos botones "Agregar" hay (j_idt52)
                int contadorBotones = 0;
                int filaActual = 0;
                int filasVacias = 0;
                int maxFilasVacias = 5;

                // Primera pasada: contar botones disponibles
                while (filasVacias < maxFilasVacias) {
                    try {
                        String selectorBoton = "button[name='frmPersonas:tablaRegistros:" + filaActual + ":j_idt46']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        contadorBotones++;
                        Utils.imprimirEnConsola("✅ Botón 'Agregar' encontrado en índice " + filaActual);

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (contadorBotones == 0) {
                    throw new Exception("No se encontraron botones 'Agregar' disponibles");
                }

                Utils.imprimirEnConsola("📊 Total de botones 'Agregar' encontrados: " + contadorBotones);

                // Generar número aleatorio entre 0 y contadorBotones-1
                int botonObjetivo = (int) (Math.random() * contadorBotones);
                Utils.imprimirEnConsola("🎲 Seleccionando el botón número: " + (botonObjetivo + 1) + " de " + contadorBotones);

                // Segunda pasada: encontrar el botón en la posición aleatoria
                int contadorActual = 0;
                filaActual = 0;
                filasVacias = 0;
                int indiceSeleccionado = -1;

                while (filasVacias < maxFilasVacias && indiceSeleccionado == -1) {
                    try {
                        String selectorBoton = "button[name='frmPersonas:tablaRegistros:" + filaActual + ":j_idt46']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        if (contadorActual == botonObjetivo) {
                            indiceSeleccionado = filaActual;
                            break;
                        }
                        contadorActual++;

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (indiceSeleccionado == -1) {
                    throw new Exception("No se pudo seleccionar el botón objetivo");
                }

                Utils.imprimirEnConsola("🎯 Índice seleccionado: " + indiceSeleccionado);

                // Hacer clic en el botón seleccionado
                String selectorBotonFinal = "button[name='frmPersonas:tablaRegistros:" + filaActual + ":j_idt46']";
                Locator botonFinal = page.locator(selectorBotonFinal);

                botonFinal.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                botonFinal.scrollIntoViewIfNeeded();
                botonFinal.click();

                Utils.imprimirEnConsola("✅ Clic exitoso en botón 'Agregar' del índice " + indiceSeleccionado);

                page.waitForTimeout(1000);

                return;

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al hacer clic en botón 'Agregar' después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo hacer clic en botón 'Agregar'", e);
                }

                page.waitForTimeout(2000);
            }


        }
    }



    public static void navegarAGestionItems(Page page) {
        String url = "http://10.250.3.66:8080/savia/tutela/gestion_items.faces";
        page.navigate(url);

        // Espera a que la página esté completamente cargada
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Log opcional para confirmar la navegación
        System.out.println("Navegado exitosamente a: " + url);
    }

    public static void hacerClicBotonGestionItems() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔍 Buscando botones 'Agregar' disponibles (Intento " + intento + ")");

                // Contar cuántos botones "Agregar" hay (j_idt52)
                int contadorBotones = 0;
                int filaActual = 0;
                int filasVacias = 0;
                int maxFilasVacias = 5;

                // Primera pasada: contar botones disponibles
                while (filasVacias < maxFilasVacias) {
                    try {
                        String selectorBoton = "button[name='frmGestionItem:tablaRegistros:" + filaActual + ":j_idt43']";

                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        contadorBotones++;
                        Utils.imprimirEnConsola("✅ Botón 'Agregar' encontrado en índice " + filaActual);

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (contadorBotones == 0) {
                    throw new Exception("No se encontraron botones 'Agregar' disponibles");
                }

                Utils.imprimirEnConsola("📊 Total de botones 'Agregar' encontrados: " + contadorBotones);

                // Generar número aleatorio entre 0 y contadorBotones-1
                int botonObjetivo = (int) (Math.random() * contadorBotones);
                Utils.imprimirEnConsola("🎲 Seleccionando el botón número: " + (botonObjetivo + 1) + " de " + contadorBotones);

                // Segunda pasada: encontrar el botón en la posición aleatoria
                int contadorActual = 0;
                filaActual = 0;
                filasVacias = 0;
                int indiceSeleccionado = -1;

                while (filasVacias < maxFilasVacias && indiceSeleccionado == -1) {
                    try {
                        String selectorBoton = "button[name='frmGestionItem:tablaRegistros:" + filaActual + ":j_idt43']";
                        Locator boton = page.locator(selectorBoton);

                        boton.waitFor(new Locator.WaitForOptions()
                                .setState(WaitForSelectorState.VISIBLE)
                                .setTimeout(1000));

                        if (contadorActual == botonObjetivo) {
                            indiceSeleccionado = filaActual;
                            break;
                        }
                        contadorActual++;

                        filasVacias = 0;
                        filaActual++;

                    } catch (Exception e) {
                        filasVacias++;
                        filaActual++;
                    }
                }

                if (indiceSeleccionado == -1) {
                    throw new Exception("No se pudo seleccionar el botón objetivo");
                }

                Utils.imprimirEnConsola("🎯 Índice seleccionado: " + indiceSeleccionado);

                // Hacer clic en el botón seleccionado
                String selectorBotonFinal = "button[name='frmGestionItem:tablaRegistros:" + filaActual + ":j_idt43']";
                Locator botonFinal = page.locator(selectorBotonFinal);

                botonFinal.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                botonFinal.scrollIntoViewIfNeeded();
                botonFinal.click();

                Utils.imprimirEnConsola("✅ Clic exitoso en botón 'Agregar' del índice " + indiceSeleccionado);

                page.waitForTimeout(1000);

                return;

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al hacer clic en botón 'Agregar' después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo hacer clic en botón 'Agregar'", e);
                }

                page.waitForTimeout(2000);
            }


        }
    }


    public static void seleccionarEstado() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 4;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar estado");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Estado *"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmEditar\\:estadoItem_items");

                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--")|| tipoSeleccionado.equals("Cerrado")|| tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }




    public static void hacerScrollHastaModificarGestionItems() {
        try {
            Locator botonModificar = page.locator("#frmEditar\\:j_idt186");


            botonModificar.scrollIntoViewIfNeeded();
            Utils.imprimirEnConsola("📜 Scroll hasta botón Modificar");

            Thread.sleep(800);

            // Intentar hacer clic 3 veces con pausas
            for (int i = 1; i <= 1; i++) {
                botonModificar.click(new Locator.ClickOptions().setForce(true));
                Utils.imprimirEnConsola("✅ Clic en botón Modificar (intento " + i + ")");
                Thread.sleep(500);
            }

        } catch (Exception e) {
            Utils.imprimirEnConsola("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public static void seleccionarTipoAsig() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar estado");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Tipo de Asignación"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearItemAdicional\\:tipoAsignacion_items");


                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void UsuarioAsignado() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar estado");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Usuario Asignado"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrearItemAdicional\\:usuarioAsignado_items");




                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }

    public static void navegarAPersonal(){

            String url = "http://10.250.3.66:8080/savia/tutela/personal.faces";
            page.navigate(url);

            // Espera a que la página esté completamente cargada
            page.waitForLoadState(LoadState.NETWORKIDLE);

            // Log opcional para confirmar la navegación
            System.out.println("Navegado exitosamente a: " + url);

    }

    public static void TipoPersonal() {
        Page page = Utils.obtenerPagina();
        int intentosMaximos = 3;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            try {
                Utils.imprimirEnConsola("🔄 Intento " + intento + " de seleccionar estado");

                // 1. Asegurar que el combobox está visible y hacer click
                Locator combobox = page.getByRole(AriaRole.COMBOBOX,
                                new Page.GetByRoleOptions().setName("Tipo Personal*"))
                        .last();

                combobox.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));
                combobox.click();

                // 2. Esperar explícitamente a que el panel aparezca
                Locator panel = page.locator("#frmCrear\\:tipoPersonal_items");




                panel.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(5000));

                // 3. Esperar a que las opciones estén disponibles
                Locator items = panel.locator(".ui-selectonemenu-item");
                items.first().waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(3000));

                int cantidadOpciones = items.count();

                if (cantidadOpciones > 0) {
                    // Buscar un índice válido (que no sea "--")
                    int indiceAleatorio;
                    String tipoSeleccionado;
                    int intentosSeleccion = 0;
                    int maxIntentosSeleccion = cantidadOpciones * 2; // Para evitar bucle infinito

                    do {
                        indiceAleatorio = (int) (Math.random() * cantidadOpciones);
                        tipoSeleccionado = items.nth(indiceAleatorio).textContent().trim();
                        intentosSeleccion++;

                        // Si ya intentamos muchas veces, probablemente todas sean "--"
                        if (intentosSeleccion >= maxIntentosSeleccion) {
                            throw new Exception("No se encontraron opciones válidas después de " + intentosSeleccion + " intentos");
                        }
                    } while (tipoSeleccionado.equals("--") || tipoSeleccionado.isEmpty());

                    Utils.imprimirEnConsola("📄 Seleccionando medida provisional: " + tipoSeleccionado);

                    // Click con scroll automático
                    items.nth(indiceAleatorio).scrollIntoViewIfNeeded();
                    items.nth(indiceAleatorio).click(new Locator.ClickOptions()
                            .setForce(false)
                            .setTimeout(5000));

                    // Verificar que el panel se cerró (indica selección exitosa)
                    panel.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(3000));

                    Utils.imprimirEnConsola("✅ Medida provisional seleccionada exitosamente");
                    return; // Salir si fue exitoso

                } else {
                    throw new Exception("No se encontraron opciones en el panel");
                }

            } catch (Exception e) {
                Utils.imprimirEnConsola("⚠️ Error en intento " + intento + ": " + e.getMessage());

                // Cerrar el panel si quedó abierto
                try {
                    page.keyboard().press("Escape");
                    page.waitForTimeout(500);
                } catch (Exception ignored) {
                }

                if (intento == intentosMaximos) {
                    Utils.imprimirEnConsola("❌ Error al seleccionar medida provisional después de " + intentosMaximos + " intentos");
                    e.printStackTrace();
                    throw new RuntimeException("No se pudo seleccionar medida provisional", e);
                }

                // Esperar antes del siguiente intento
                page.waitForTimeout(1000);
            }
        }
    }


    public static void navegarARepresetantes(Page page) {
        String url = "http://10.250.3.66:8080/savia/tutela/representantes.faces";
        page.navigate(url);

        // Espera a que la página esté completamente cargada
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Log opcional para confirmar la navegación
        System.out.println("Navegado exitosamente a: " + url);
    }
}



