package filtrosFelipe.Seguridad;


import databaseFelipe.Consultas;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import utilsFelipe.Utils;

public class buscarRol {

    public static void buscarRol() {
        // Obtener el resultado de la consulta y escribirlo en el campo de búsqueda
        String rolBuscado = Consultas.roles();
        utilsFelipe.Utils.imprimirEnConsola("🔍 Buscando rol: " + rolBuscado);

        utilsFelipe.Utils.escribirTextoYPresionarEnter("frmRols:tablaRegistros:j_idt44", rolBuscado);

        // Esperar un momento para que se carguen los resultados
        try {
            Thread.sleep(3000); // Aumentado a 3 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Validar y obtener los datos del resultado
        validarYMostrarResultado(rolBuscado);
    }

    private static void validarYMostrarResultado(String rolBuscado) {
        try {
            // Obtener todos los GridCells de la primera fila usando el método de Utils
            Locator gridcells = utilsFelipe.Utils.obtenerPagina().getByRole(AriaRole.GRIDCELL);

            if (gridcells.count() < 5) {
                utilsFelipe.Utils.imprimirEnConsola("❌ No se encontraron suficientes campos para: " + rolBuscado);
                return;
            }

            // Obtener los datos de las primeras 5 celdas y limpiar los prefijos
            String nombreEncontrado = gridcells.nth(0).textContent().replace("Nombre", "").trim();
            String descripcion = gridcells.nth(1).textContent().replace("Descripción", "").trim();
            String activo = gridcells.nth(2).textContent().replace("Activo", "").trim();
            String perfiles = gridcells.nth(3).textContent().replace("Perfiles", "").trim();
            String fechaCreacion = gridcells.nth(4).textContent().replace("F.H. Crea", "").replace("Fecha", "").trim();

            // Validar si se obtuvieron los datos
            if (nombreEncontrado == null || nombreEncontrado.isEmpty()) {
                utilsFelipe.Utils.imprimirEnConsola("❌ No se encontraron resultados para: " + rolBuscado);
                return;
            }

            // Validar si el rol encontrado coincide con el buscado
            utilsFelipe.Utils.imprimirEnConsola("=== RESULTADO DE LA BÚSQUEDA ===");
            utilsFelipe.Utils.imprimirEnConsola("Rol buscado: " + rolBuscado);
            utilsFelipe.Utils.imprimirEnConsola("Rol encontrado: " + nombreEncontrado);

            if (nombreEncontrado.equals(rolBuscado)) {
                utilsFelipe.Utils.imprimirEnConsola("✅ COINCIDENCIA: El rol encontrado coincide con el buscado");
            } else {
                utilsFelipe.Utils.imprimirEnConsola("⚠️ NO COINCIDE: El rol encontrado NO coincide con el buscado");
            }

            // Mostrar todos los campos
            utilsFelipe.Utils.imprimirEnConsola("\n=== DETALLES DEL ROL ===");
            utilsFelipe.Utils.imprimirEnConsola("Nombre: " + nombreEncontrado);
            utilsFelipe.Utils.imprimirEnConsola("Descripción: " + descripcion);
            utilsFelipe.Utils.imprimirEnConsola("Activo: " + activo);
            utilsFelipe.Utils.imprimirEnConsola("Perfiles: " + perfiles);
            utilsFelipe.Utils.imprimirEnConsola("Fecha de creación: " + fechaCreacion);
            utilsFelipe.Utils.imprimirEnConsola("================================");

        } catch (Exception e) {
            utilsFelipe.Utils.imprimirEnConsola("Error al obtener los datos del rol: " + e.getMessage());
            e.printStackTrace();
        }
    }
}