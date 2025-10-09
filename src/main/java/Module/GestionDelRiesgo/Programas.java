package Module.GestionDelRiesgo;

import com.microsoft.playwright.*;
import com.microsoft.playwright.Page;
import Login.Login;
import Acciones.Edit.EdirGestionDelRiesgo;
import FiltrosBusquedad.FiltrosGestionDelRiesgo;
import Create.CreateGestionDelRiesgo;

public class Programas {

    private Page page;

    public Programas(Page page) {
        this.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            // Instanciar las clases necesarias
            FiltrosGestionDelRiesgo filtros = new FiltrosGestionDelRiesgo(page);
            Login login = new Login(page);
            //CreateGestionDelRiesgo GDR = new CreateGestionDelRiesgo(page);
            //EdirGestionDelRiesgo Edit = new EdirGestionDelRiesgo(page);

            System.out.println("🌐 Navegando a la aplicación...");
            // 1. NAVEGAR A LA APLICACIÓN
            page.navigate("http://10.250.3.66:8080/savia/login.faces");

            System.out.println("🔐 Realizando login...");
            // 2. LOGIN Y NAVEGACIÓN A MÓDULO
            login.realizarLogin();
            login.navegarAModulo("Gestión del Riesgo","Programas y RIAS");

            //System.out.println("🔍 Ejecutando filtros...");
            // 3. CREAR INSTANCIA DE FILTROS Y EJECUTAR TODAS LAS PRUEBAS
           // filtros.filtrosProgramas();

            // 4. CREAR INSTANCIA DE 'CREAR' Y EJECUTAR TODAS LAS PRUEBAS
            //System.out.println("➕ Ejecutando creación...");
            //GDR.crearGestionDelRiesgo();

            // 5. CREAR INSTANCIA DE EDITAR Y EJECUTAR TODAS LAS PRUEBAS
            //System.out.println("✏️ Ejecutando edición...");
            //Edit.edit();

            System.out.println("✅ Programas completados exitosamente!");

        } catch (Exception e) {
            System.err.println("❌ Error en Programas: " + e.getMessage());
            throw e;
        }
    }
}