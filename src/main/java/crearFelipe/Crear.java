package crearFelipe;

import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;

public class Crear {

    public static void crearPerfil(String nombrePerfil, String descripcion) {
        // Hacer clic en botón Crear
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");

        // Llenar campo Nombre
        Utils.llenarCampoTexto("Nombre*", nombrePerfil);

        // Hacer clic en campo Descripción
        Utils.hacerClicEnCampoTexto("Descripcion");

        // Llenar campo Descripción
        Utils.llenarCampoTexto("Descripcion", descripcion);

        // Hacer clic en opción "Si" (usando el método específico para este caso)
        Utils.hacerClicEnElementoConFiltro("Crear", "Si");

        // Hacer clic en botón Guardar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Guardar");
    }

    public static void crearPerfilCompleto() {
        String nombre = databaseFelipe.Consultas.Nombre();
        String comentario= databaseFelipe.Consultas.comentario();
        crearPerfil(nombre,comentario);
    }
    // Método para crear un rol con nombre y descripción específicos
    public static void crearRol(String nombreRol, String descripcion) {
        // Hacer clic en botón Crear
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");

        // Llenar campo Nombre
        Utils.llenarCampoTexto("Nombre*", nombreRol);

        // Hacer clic en campo Descripción
        Utils.hacerClicEnCampoTexto("Descripción*");

        // Llenar campo Descripción
        Utils.llenarCampoTexto("Descripción*", descripcion);

        // Hacer clic en opción "Si" (usando el método específico para este caso)
        Utils.hacerClicEnElementoConFiltro("Crear", "Si");

        // PASOS ADICIONALES ESPECÍFICOS PARA ROL:
        // Hacer clic en el dropdown de perfiles
        Utils.hacerClicPorSelectorConNth("[id=\"frmCrear:perfiles\"] div", 2);

        // Seleccionar los perfiles usando métodos de Utils
        Utils.seleccionarPerfilAdjuntaAnexos();
        Utils.seleccionarPerfilAccionGenerar();

        // Hacer clic en botón Guardar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Guardar");
    }

    // Método para crear rol completo con datos aleatorios
    public static void crearRolCompleto() {
        String nombre = databaseFelipe.Consultas.Nombre();
        String comentario = databaseFelipe.Consultas.comentario();
        crearRol(nombre, comentario);
    }
    public static void crearUsuario(){
        // Hacer clic en botón Crear
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");
        String Usuario= databaseFelipe.Consultas.Nombre();
        // Hacer clic en campo Descripción
        Utils.hacerClicEnCampoTexto("Usuario*");

        // Llenar campo Descripción
        Utils.llenarCampoTexto("Usuario*", Usuario);


        Utils.hacerClicEnBotonConfirmacionPorId("frmCrear:tipoDocumento");


        // Esperar un momento para que se abra la lista
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Seleccionar un tipo de documento aleatorio dinámicamente
        Utils.seleccionarTipoDocumentoDinamico();

        Utils.hacerClicEnCampoTexto("Nombre*");

        String Nombre= databaseFelipe.Consultas.nombres();
        Utils.llenarCampoTexto("Nombre*", Nombre);


        Utils.hacerClicEnBotonConfirmacionPorId("frmCrear:cargo");



        Utils.seleccionarCargo();

        String celular = databaseFelipe.Consultas.Celular();
        // Hacer clic en campo Descripción
        Utils.hacerClicEnCampoTexto("Celular");

        // Llenar campo Descripción
        Utils.llenarCampoTexto("Celular",celular );

        String documento = databaseFelipe.Consultas.numeroDocumento();
        // Hacer clic en campo Descripción
        Utils.hacerClicEnCampoTexto("Documento*");

        // Llenar campo Descripción
        Utils.llenarCampoTexto("Documento*",documento );

        Utils.hacerClicEnBotonConfirmacionPorId("frmCrear:j_idt198");

// Esperar un momento para que se abra la lista
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

// Seleccionar un área aleatoriamente
        Utils.seleccionarArea();

        String correo = databaseFelipe.Consultas.Correo();
        // Hacer clic en campo Descripción
        Utils.hacerClicEnCampoTexto("Correo Electrónico*");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Llenar campo Descripción
        Utils.llenarCampoTexto("Correo Electrónico*",correo );


        String telefono = databaseFelipe.Consultas.Celular();
        Utils.hacerClicEnCampoTexto("Telefono");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Llenar campo Descripción
        Utils.llenarCampoTexto("Telefono",telefono );


        // Seleccionar rol dinámicamente

     Utils.seleccionarRolPlaywright();

     Utils.hacerClicPorRole(AriaRole.BUTTON, "Guardar");


    }
}