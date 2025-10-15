package filtrosFelipe.Seguridad;

import databaseFelipe.Consultas;

import utilsFelipe.Utils;

public class buscarPerfil {
    public static void buscarPerfil() {
        // Obtener el resultado de la consulta y escribirlo en el campo de búsqueda
        String perfilBuscado = Consultas.perfiles();
        utilsFelipe.Utils.imprimirEnConsola("🔍 Buscando perfil: " + perfilBuscado);

        utilsFelipe.Utils.escribirTextoYPresionarEnter("frmPerfiles:tablaRegistros:j_idt43", perfilBuscado);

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
            String[] datosFila = utilsFelipe.Utils.obtenerPrimeraFilaDeGridCells();

            if (datosFila.length == 0) {
                utilsFelipe.Utils.imprimirEnConsola("❌ No se encontraron resultados para: " + perfilBuscado);
                return;
            }

            // Limpiar el nombre en caso de que venga con prefijos como "Nombre"
            String nombreEncontrado = datosFila[0].replace("Nombre", "").trim();
            String descripcion = datosFila[1].replace("Descripción", "").trim();
            String activo = datosFila[2].replace("Activo", "").trim();
            String fechaCreacion = datosFila[3].replace("F.H. Crea", "").replace("Fecha", "").trim();

            // Validar si el perfil encontrado coincide con el buscado
            utilsFelipe.Utils.imprimirEnConsola("=== RESULTADO DE LA BÚSQUEDA ===");
            utilsFelipe.Utils.imprimirEnConsola("Perfil buscado: " + perfilBuscado);
            utilsFelipe.Utils.imprimirEnConsola("Perfil encontrado: " + nombreEncontrado);

            if (nombreEncontrado.equals(perfilBuscado)) {
                utilsFelipe.Utils.imprimirEnConsola("✅ COINCIDENCIA: El perfil encontrado coincide con el buscado");
            } else {
                utilsFelipe.Utils.imprimirEnConsola("⚠️ NO COINCIDE: El perfil encontrado NO coincide con el buscado");
            }

            // Mostrar todos los campos
            utilsFelipe.Utils.imprimirEnConsola("\n=== DETALLES DEL PERFIL ===");
            utilsFelipe.Utils.imprimirEnConsola("Nombre: " + nombreEncontrado);
            utilsFelipe.Utils.imprimirEnConsola("Descripción: " + descripcion);
            utilsFelipe.Utils.imprimirEnConsola("Activo: " + activo);
            utilsFelipe.Utils.imprimirEnConsola("Fecha de creación: " + fechaCreacion);
            utilsFelipe.Utils.imprimirEnConsola("================================");

        } catch (Exception e) {
            utilsFelipe.Utils.imprimirEnConsola("Error al obtener los datos del perfil: " + e.getMessage());
            e.printStackTrace();
        }
    }
}