package FiltrosBusquedad;

import Utils.Consultas;
import Utils.Utils;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

public class FiltroSeguridad {
    public static void buscarPerfil() {
        // Obtener el resultado de la consulta y escribirlo en el campo de búsqueda
        String perfilBuscado = Consultas.perfiles();
        Utils.imprimirEnConsola("🔍 Buscando perfil: " + perfilBuscado);

        Utils.escribirTextoYPresionarEnter("frmPerfiles:tablaRegistros:j_idt43", perfilBuscado);

        // Esperar un momento para que se carguen los resultados
        try {
            Thread.sleep(3000); // Aumentado a 3 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Validar y obtener los datos del resultado
        validarYMostrarResultado(perfilBuscado);
    }

    private static void validarYMostrarResultado(String perfilBuscado) {
        try {
            // Obtener los datos de la primera fila usando GridCells dinámicamente
            String[] datosFila = Utils.obtenerPrimeraFilaDeGridCells();

            if (datosFila.length == 0) {
                Utils.imprimirEnConsola("❌ No se encontraron resultados para: " + perfilBuscado);
                return;
            }

            // Limpiar el nombre en caso de que venga con prefijos como "Nombre"
            String nombreEncontrado = datosFila[0].replace("Nombre", "").trim();
            String descripcion = datosFila[1].replace("Descripción", "").trim();
            String activo = datosFila[2].replace("Activo", "").trim();
            String fechaCreacion = datosFila[3].replace("F.H. Crea", "").replace("Fecha", "").trim();

            // Validar si el perfil encontrado coincide con el buscado
            Utils.imprimirEnConsola("=== RESULTADO DE LA BÚSQUEDA ===");
            Utils.imprimirEnConsola("Perfil buscado: " + perfilBuscado);
            Utils.imprimirEnConsola("Perfil encontrado: " + nombreEncontrado);

            if (nombreEncontrado.equals(perfilBuscado)) {
                Utils.imprimirEnConsola("✅ COINCIDENCIA: El perfil encontrado coincide con el buscado");
            } else {
                Utils.imprimirEnConsola("⚠️ NO COINCIDE: El perfil encontrado NO coincide con el buscado");
            }

            // Mostrar todos los campos
            Utils.imprimirEnConsola("\n=== DETALLES DEL PERFIL ===");
            Utils.imprimirEnConsola("Nombre: " + nombreEncontrado);
            Utils.imprimirEnConsola("Descripción: " + descripcion);
            Utils.imprimirEnConsola("Activo: " + activo);
            Utils.imprimirEnConsola("Fecha de creación: " + fechaCreacion);
            Utils.imprimirEnConsola("================================");

        } catch (Exception e) {
            Utils.imprimirEnConsola("Error al obtener los datos del perfil: " + e.getMessage());
            e.printStackTrace();
        }


    }}
