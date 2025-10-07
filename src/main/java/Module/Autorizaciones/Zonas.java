package Module.Autorizaciones;

import FiltrosBusquedad.FiltrosAutorizaciones;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Page;
import Login.Login;
import Acciones.Edit.EdirGestionDelRiesgo;
import FiltrosBusquedad.FiltrosGestionDelRiesgo;
import Create.CreateGestionDelRiesgo;

public class Zonas {

    private Page page;

    public Zonas (Page page) {
        this.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            // Instanciar las clases necesarias
            FiltrosAutorizaciones filtros = new FiltrosAutorizaciones(page);
            Login login = new Login(page);
            //CreateGestionDelRiesgo GDR = new CreateGestionDelRiesgo(page);
            //EdirGestionDelRiesgo Edit = new EdirGestionDelRiesgo(page);

            // 2. NAVEGACIÓN A MÓDULO
            login.navegarAModulo("Gestión del Riesgo","Rutas de Atencion Integral en");

            System.out.println(" Ejecutando filtros");
            // 3. CREAR INSTANCIA DE FILTROS Y EJECUTAR TODAS LAS PRUEBAS
            filtros.filtrosZonas();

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