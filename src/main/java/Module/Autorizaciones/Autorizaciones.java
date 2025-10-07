package Module.Autorizaciones;

import Create.CreateAutorizaciones;
import com.microsoft.playwright.Page;
import Login.Login;
import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateGestionDelRiesgo;
import Acciones.Edit.*;
import Acciones.Ver.*;

public class Autorizaciones {
    private Page page;
    private Login login;
    private FiltrosAutorizaciones filtros;
    private CreateAutorizaciones crear;
    private EditAutorizaciones editar;
    private verAutorizaciones ver;

    public Autorizaciones(Page page) {
        this.page = page;
        this.login = new Login(page);
        this.filtros = new FiltrosAutorizaciones(page);
        this.crear = new CreateAutorizaciones(page);
        this.ver = new verAutorizaciones(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            // Navegación inicial al módulo
            login.navegarAModulo("Autorizaciones", "Visualización de Autorizaciones");

            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.filtrosAutorizaciones();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Ver":
                        ver.ver();
                        System.out.println("      ✓ ver ejecutada");
                        break;
                    case "Auditar":
                        imprimir();
                        System.out.println("      ✓ imprimir ejecutado");
                        break;
                    case "Ver Bitácoras":
                        verBitacoras();
                        System.out.println("      ✓ Bitácoras consultadas");
                        break;
                }
                page.waitForTimeout(1000);
            }

            System.out.println("✅ Autorizaciones completadas exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Autorizaciones: " + e.getMessage());
            throw e;
        }
    }

    private void ver() {
        // Implementar lógica para ver autorización
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }

    private void auditar() {
        // Implementar lógica para auditar autorización
        page.click("button:has-text('Auditar')");
        page.waitForTimeout(500);
    }

    private void borrar() {
        // Implementar lógica para borrar autorización
        page.click("button:has-text('Borrar')");
        page.waitForTimeout(500);
    }

    private void imprimir() {
        // Implementar lógica para imprimir autorización
        page.click("button:has-text('Imprimir')");
        page.waitForTimeout(500);
    }

    private void verBitacoras() {
        // Implementar lógica para ver bitácoras
        page.click("button:has-text('Bitácoras')");
        page.waitForTimeout(500);
    }
}