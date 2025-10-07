package Module;

import Module.GestionDelRiesgo.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.*;

public class TestGestionDelRiesgo {

    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;

    @BeforeAll
    static void configurarPlaywright() {
        System.out.println("🚀 Inicializando Playwright...");
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)  // Para ver el navegador
                .setSlowMo(500));    // Ralentizar para debugging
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
        System.out.println("🔒 Playwright cerrado correctamente");
    }

    @Test
    void testGestionDelRiesgo() {
        try {
            System.out.println("🚀 Ejecutando TestGestionDelRiesgo...");

            // Crear instancia de Programas y ejecutar
            Programas programas = new Programas(page);
            programas.ejecutar();

            // Crear instancia de Afiliados y ejecutar
            Afiliados afiliados = new Afiliados(page);
            afiliados.ejecutar();

            // Crear instancia de Cargas Masivas y ejecutar
            CargaMasiva cargasmasivas = new CargaMasiva(page);
            cargasmasivas.ejecutar();

            // Crear instancia de Direccionados y ejecutar
            Direccionados direccionados= new Direccionados(page);
            direccionados.ejecutar();

            // Crear instancia de Sugeridos y ejecutar
            Sugeridos sugeridos = new Sugeridos(page);
            sugeridos.ejecutar();

            // Crear instancia de Cargas Masivas Gestiones y ejecutar
            CargaMasivaGestiones cargaMasivaGestiones= new CargaMasivaGestiones(page);
            cargaMasivaGestiones.ejecutar();

            // Crear instancia de Variables Especificas y ejecutar
            VariablesEspecificas variablesEspecificas= new VariablesEspecificas(page);
            variablesEspecificas.ejecutar();

            // Crear instancia de Carga masiva Variables y ejecutar
            CargaMasivaVariables cargaMasivaVariables= new CargaMasivaVariables(page);
            cargaMasivaVariables.ejecutar();

            // Crear instancia de Control cierres y ejecutar
            ControlCierres controlcierres = new ControlCierres(page);
            controlcierres.ejecutar();

            System.out.println("✅ Todas las acciones de Gestión del Riesgo completadas exitosamente!");

        } catch (Exception e) {
            System.err.println("❌ Error ejecutando programas: " + e.getMessage());
            throw e;
        }
    }
}