package Module.Autorizaciones;


import com.microsoft.playwright.Page;

import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateAutorizaciones;

    public class CargaAnulacionSolicitudes {
        private Page page;
        private FiltrosAutorizaciones filtros;
        private CreateAutorizaciones crear;

        public CargaAnulacionSolicitudes(Page page) {
            this.page = page;
            this.filtros = new FiltrosAutorizaciones(page);
            this.crear = new CreateAutorizaciones(page);
        }

        public void ejecutar(java.util.List<String> acciones) {
            try {
                for (String accion : acciones) {
                    System.out.println("    • Ejecutando: " + accion);

                    switch (accion) {
                        case "Filtros":
                            filtros.filtrosSolicitudes();
                            System.out.println("      ✓ Filtros aplicados");
                            break;
                        case "Crear":
                            crear.crearAutorizacionCompleta();
                            System.out.println("      ✓ Solicitud creada");
                            break;
                        case "Ver":
                            ver();
                            System.out.println("      ✓ Ver ejecutado");
                            break;
                        case "Auditar":
                            auditar();
                            System.out.println("      ✓ Auditar ejecutado");
                            break;
                        case "Borrar":
                            borrar();
                            System.out.println("      ✓ Borrar ejecutado");
                            break;
                        case "Imprimir":
                            imprimir();
                            System.out.println("      ✓ Imprimir ejecutado");
                            break;
                        case "Ver Bitácoras":
                            verBitacoras();
                            System.out.println("      ✓ Bitácoras consultadas");
                            break;
                    }
                    page.waitForTimeout(1000);
                }
            } catch (Exception e) {
                System.err.println("      ✗ Error en Solicitudes: " + e.getMessage());
            }
        }

        private void ver() {
            // Implementar lógica para ver solicitud
            page.click("button:has-text('Ver')");
            page.waitForTimeout(500);
        }

        private void auditar() {
            // Implementar lógica para auditar solicitud
            page.click("button:has-text('Auditar')");
            page.waitForTimeout(500);
        }

        private void borrar() {
            // Implementar lógica para borrar solicitud
            page.click("button:has-text('Borrar')");
            page.waitForTimeout(500);
        }

        private void imprimir() {
            // Implementar lógica para imprimir solicitud
            page.click("button:has-text('Imprimir')");
            page.waitForTimeout(500);
        }

        private void verBitacoras() {
            // Implementar lógica para ver bitácoras
            page.click("button:has-text('Bitácoras')");
            page.waitForTimeout(500);
        }
    }