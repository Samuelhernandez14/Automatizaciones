package Module.Autorizaciones;

import Create.CreateAutorizaciones;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Page;
import Login.Login;
import Acciones.Edit.EdirGestionDelRiesgo;
import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateGestionDelRiesgo;

import java.sql.SQLOutput;

public class Grupos {

    private Page page;

    public Grupos(Page page) {
        this.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            // Instanciar las clases necesarias
            FiltrosAutorizaciones filtros = new FiltrosAutorizaciones(page);
            Login login = new Login(page);
            CreateAutorizaciones autorizaciones = new CreateAutorizaciones(page);
            //EdirGestionDelRiesgo Edit = new EdirGestionDelRiesgo(page);


            page.navigate("http://10.250.3.66:8080/savia/login.faces");
            login.realizarLogin();

            // 2. NAVEGACIÓN A MÓDULO
            login.navegarAModulo("Autorizaciones","Gestión de solicitudes y");

            System.out.println(" Ejecutando filtros...");
            // 3. CREAR INSTANCIA DE FILTROS Y EJECUTAR TODAS LAS PRUEBAS
            //filtros.filtrosSolicitudes();

            // 4. CREAR INSTANCIA DE 'CREAR' Y EJECUTAR TODAS LAS PRUEBAS
            //System.out.println("➕ Ejecutando creación...");
            autorizaciones.crearAutorizacionCompleta();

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