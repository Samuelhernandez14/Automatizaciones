package loginFelipe;

import com.microsoft.playwright.options.AriaRole;
import utilsFelipe.Utils;

import static utilsFelipe.Utils.page;


public class Login {

    public static void realizarLogin() {
        // Navegar a la aplicación
        Utils.navegarAUrl();

        // Hacer clic en campo usuario
        Utils.hacerClicEnCampoTexto("Usuario");

        // Llenar campo usuario
        Utils.llenarCampoTexto("Usuario", Utils.obtenerUsuario());

        // Hacer clic en campo contraseña
        Utils.hacerClicEnCampoTexto("Contraseña");

        // Llenar campo contraseña
        Utils.llenarCampoTexto("Contraseña", Utils.obtenerContrasena());

        // Hacer clic en botón Ingresar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Ingresar");
    }

    public static void navegarASeguridad() {
        // Hacer clic en link Seguridad usando AriaRole.LINK
        Utils.hacerClicPorRole(AriaRole.LINK, "Seguridad");

        // Hacer clic en Administración de Perfiles
        Utils.hacerClicPorTitulo("Administración de Perfiles");
    }
    public static void navegarARoles() {
        // Hacer clic en link Seguridad usando AriaRole.LINK
        Utils.hacerClicPorRole(AriaRole.LINK, "Seguridad");

        // Hacer clic en Administración de Perfiles
        Utils.hacerClicPorTitulo("Roles");
    }
    public static void navegarAUsuarios() {
        // Hacer clic en link Seguridad usando AriaRole.LINK
        Utils.hacerClicPorRole(AriaRole.LINK, "Seguridad");

        // Hacer clic en Administración de Perfiles
        Utils.hacerClicPorTitulo("Administración de Usuarios");
    }

    public static void navegarATutelas(){
        // Hacer clic en el enlace "Tutelas"
      Utils.navegarATutelas(page);
       // page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Tutelas")).click();

        // Hacer clic en el elemento del menú principal con título "Tutelas" (exacto)
       // page.getByLabel("Menu Principal")
        //        .getByTitle("Tutelas", new Locator.GetByTitleOptions().setExact(true))
          //      .click();
    }
    public static void navegarAJuzgados(){

      Utils.navegarAJuzgados(page);

    }

    public static void navegarAGestionItems(){
     Utils.navegarAGestionItems(page);
    }

    public static void navegarAPersonal(){
        Utils.navegarAPersonal();
    }


    public static void navegarARepresetantes(){
        Utils.navegarARepresetantes(page);
    }

}