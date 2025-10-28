package filtrosFelipe.Seguridad;

import Utils.Consultas;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import Utils.Utils;

public class buscarUsuario {

        // ==================== BUSCAR USUARIO ====================
        public static void buscarUsuarioEnTabla() {
            String usuarioBuscado = Consultas.usuario();
            Utils.imprimirEnConsola("🔍 Buscando usuario: " + usuarioBuscado);

            Utils.escribirTextoYPresionarEnter("frmUsuarios:tablaRegistros:j_idt44", usuarioBuscado);
            esperarCargaResultados();
            validarYMostrarResultadoUsuario(usuarioBuscado);
        }

        private static void validarYMostrarResultadoUsuario(String usuarioBuscado) {
            try {
                Locator gridcells = Utils.obtenerPagina().getByRole(AriaRole.GRIDCELL);

                if (gridcells.count() < 5) {
                    Utils.imprimirEnConsola("❌ No se encontraron suficientes campos para: " + usuarioBuscado);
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
                    Utils.imprimirEnConsola("❌ No se encontraron resultados para: " + usuarioBuscado);
                    return;
                }

                mostrarResultadoUsuario(usuarioBuscado, usuarioEncontrado, nombreCompleto, documento, area, email, perfil, fechaIngreso);

            } catch (Exception e) {
                Utils.imprimirEnConsola("Error al obtener los datos del usuario: " + e.getMessage());
                e.printStackTrace();
            }
        }

        private static void mostrarResultadoUsuario(String buscado, String encontrado, String nombre,
                                                    String documento, String area, String email,
                                                    String perfil, String fechaIngreso) {
            Utils.imprimirEnConsola("=== RESULTADO DE LA BÚSQUEDA ===");
            Utils.imprimirEnConsola("Usuario buscado: " + buscado);
            Utils.imprimirEnConsola("Usuario encontrado: " + encontrado);

            if (encontrado.equals(buscado)) {
                Utils.imprimirEnConsola("✅ COINCIDENCIA: El usuario encontrado coincide con el buscado");
            } else {
                Utils.imprimirEnConsola("⚠️ NO COINCIDE: El usuario encontrado NO coincide con el buscado");
            }

            Utils.imprimirEnConsola("\n=== DETALLES DEL USUARIO ===");
            Utils.imprimirEnConsola("Usuario: " + encontrado);
            Utils.imprimirEnConsola("Nombre Completo: " + nombre);
            Utils.imprimirEnConsola("Documento: " + documento);
            Utils.imprimirEnConsola("Área: " + area);
            Utils.imprimirEnConsola("Email: " + email);
            Utils.imprimirEnConsola("Perfil: " + perfil);
            Utils.imprimirEnConsola("Fecha de Ingreso: " + fechaIngreso);
            Utils.imprimirEnConsola("=====================================");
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
                Locator gridcells = Utils.obtenerPagina().getByRole(AriaRole.GRIDCELL);
                Utils.imprimirEnConsola("=== DEBUG GRIDCELLS ===");
                Utils.imprimirEnConsola("Total de GridCells encontrados: " + gridcells.count());

                for (int i = 0; i < Math.min(gridcells.count(), 10); i++) {
                    String contenido = gridcells.nth(i).textContent();
                    Utils.imprimirEnConsola("GridCell[" + i + "]: '" + contenido + "'");
                }
                Utils.imprimirEnConsola("========================");
            } catch (Exception e) {
                Utils.imprimirEnConsola("Error en debug: " + e.getMessage());
            }
        }
    }


