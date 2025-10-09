package Module.GestionDelRiesgo;

import com.microsoft.playwright.*;
import com.microsoft.playwright.Page;
import Login.Login;
import Acciones.Edit.EdirGestionDelRiesgo;
import FiltrosBusquedad.FiltrosGestionDelRiesgo;
import Create.CreateGestionDelRiesgo;

public class CargaMasiva {

    private Page page;

    public CargaMasiva(Page page) {
        this.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            // Instanciar las clases necesarias
            FiltrosGestionDelRiesgo filtros = new FiltrosGestionDelRiesgo(page);
            Login login = new Login(page);
            //CreateGestionDelRiesgo GDR = new CreateGestionDelRiesgo(page);
            //EdirGestionDelRiesgo Edit = new EdirGestionDelRiesgo(page);

            System.out.println(" Navegando a la aplicación...");
            // 1. NAVEGAR A LA APLICACIÓN

            login.navegarAModulo("Gestión del Riesgo","Carga masiva para activar y");

            //System.out.println("🔍 Ejecutando filtros...");
            // 3. CREAR INSTANCIA DE FILTROS Y EJECUTAR TODAS LAS PRUEBAS
            filtros.filtrosCargasMasivas();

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