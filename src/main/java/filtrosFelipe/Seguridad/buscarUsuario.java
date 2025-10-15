package filtrosFelipe.Seguridad;

import databaseFelipe.Consultas;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import utilsFelipe.Utils;

public class buscarUsuario {

        // ==================== BUSCAR USUARIO ====================
        public static void buscarUsuarioEnTabla() {
            String usuarioBuscado = Consultas.usuario();
            utilsFelipe.Utils.imprimirEnConsola("🔍 Buscando usuario: " + usuarioBuscado);

            utilsFelipe.Utils.escribirTextoYPresionarEnter("frmUsuarios:tablaRegistros:j_idt44", usuarioBuscado);
            esperarCargaResultados();
            validarYMostrarResultadoUsuario(usuarioBuscado);
        }

        private static void validarYMostrarResultadoUsuario(String usuarioBuscado) {
            try {
                Locator gridcells = utilsFelipe.Utils.obtenerPagina().getByRole(AriaRole.GRIDCELL);

                if (gridcells.count() < 5) {
                    utilsFelipe.Utils.imprimirEnConsola("❌ No se encontraron suficientes campos para: " + usuarioBuscado);
                    return;
                }

                // Basándome en el output de Playwright, el orden correcto es:
                // GridCell[0]: Usuario
                // GridCell[1]: Nombre completo
                // GridCell[2]: Documento
                // GridCell[3]: Área
                // GridCell[4]: Email
                // GridCell[5]: Campo vacío (td:nth-child(6))
                // GridCell[6]: Campo vacío (td:nth-child(7))
                // GridCell[7]: Perfil
                // GridCell[8]: Fecha de ingreso

                String usuarioEncontrado = limpiarTexto(gridcells.nth(0).textContent());
                String nombreCompleto = limpiarTexto(gridcells.nth(1).textContent());
                String documento = limpiarTexto(gridcells.nth(2).textContent());
                String area = limpiarTexto(gridcells.nth(3).textContent());
                String email = limpiarTexto(gridcells.nth(4).textContent());
                String perfil = gridcells.count() > 7 ? limpiarTexto(gridcells.nth(7).textContent()) : "";
                String fechaIngreso = gridcells.count() > 8 ? limpiarTexto(gridcells.nth(8).textContent()) : "";

                if (usuarioEncontrado.isEmpty()) {
                    utilsFelipe.Utils.imprimirEnConsola("❌ No se encontraron resultados para: " + usuarioBuscado);
                    return;
                }

                mostrarResultadoUsuario(usuarioBuscado, usuarioEncontrado, nombreCompleto, documento, area, email, perfil, fechaIngreso);

            } catch (Exception e) {
                utilsFelipe.Utils.imprimirEnConsola("Error al obtener los datos del usuario: " + e.getMessage());
                e.printStackTrace();
            }
        }

        private static void mostrarResultadoUsuario(String buscado, String encontrado, String nombre,
                                                    String documento, String area, String email,
                                                    String perfil, String fechaIngreso) {
            utilsFelipe.Utils.imprimirEnConsola("=== RESULTADO DE LA BÚSQUEDA ===");
            utilsFelipe.Utils.imprimirEnConsola("Usuario buscado: " + buscado);
            utilsFelipe.Utils.imprimirEnConsola("Usuario encontrado: " + encontrado);

            if (encontrado.equals(buscado)) {
                utilsFelipe.Utils.imprimirEnConsola("✅ COINCIDENCIA: El usuario encontrado coincide con el buscado");
            } else {
                utilsFelipe.Utils.imprimirEnConsola("⚠️ NO COINCIDE: El usuario encontrado NO coincide con el buscado");
            }

            utilsFelipe.Utils.imprimirEnConsola("\n=== DETALLES DEL USUARIO ===");
            utilsFelipe.Utils.imprimirEnConsola("Usuario: " + encontrado);
            utilsFelipe.Utils.imprimirEnConsola("Nombre Completo: " + nombre);
            utilsFelipe.Utils.imprimirEnConsola("Documento: " + documento);
            utilsFelipe.Utils.imprimirEnConsola("Área: " + area);
            utilsFelipe.Utils.imprimirEnConsola("Email: " + email);
            utilsFelipe.Utils.imprimirEnConsola("Perfil: " + perfil);
            utilsFelipe.Utils.imprimirEnConsola("Fecha de Ingreso: " + fechaIngreso);
            utilsFelipe.Utils.imprimirEnConsola("=====================================");
        }

        // ==================== MÉTODOS UTILITARIOS ====================
        private static void esperarCargaResultados() {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        private static String limpiarTexto(String texto) {
            if (texto == null) return "";

            // Remover prefijos comunes que pueden aparecer
            return texto
                    .replace("Usuario", "")
                    .replace("Nombre", "")
                    .replace("Documento", "")
                    .replace("Área", "")
                    .replace("Email", "")
                    .replace("Perfil", "")
                    .replace("F.H. Ingreso", "")
                    .replace("Fecha", "")
                    .trim();
        }

        // ==================== MÉTODO PARA DEBUG ====================
        public static void debugGridCells() {
            try {
                Locator gridcells = utilsFelipe.Utils.obtenerPagina().getByRole(AriaRole.GRIDCELL);
                utilsFelipe.Utils.imprimirEnConsola("=== DEBUG GRIDCELLS ===");
                utilsFelipe.Utils.imprimirEnConsola("Total de GridCells encontrados: " + gridcells.count());

                for (int i = 0; i < Math.min(gridcells.count(), 10); i++) {
                    String contenido = gridcells.nth(i).textContent();
                    utilsFelipe.Utils.imprimirEnConsola("GridCell[" + i + "]: '" + contenido + "'");
                }
                utilsFelipe.Utils.imprimirEnConsola("========================");
            } catch (Exception e) {
                utilsFelipe.Utils.imprimirEnConsola("Error en debug: " + e.getMessage());
            }
        }
    }


