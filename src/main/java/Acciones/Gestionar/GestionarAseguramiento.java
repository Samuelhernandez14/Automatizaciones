package Acciones.Gestionar;

import Locators.aseguramiento;
import Utils.genericos.CrearUtils;
import com.microsoft.playwright.Page;

import java.util.Arrays;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class GestionarAseguramiento {
    private final aseguramiento.Anexo1Gestionar locatorsAnexo1Gestionar;
    private final CrearUtils crearUtils;

    public GestionarAseguramiento(Page page) {
        this.locatorsAnexo1Gestionar = new aseguramiento.Anexo1Gestionar(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Anexo1() {
        // Boton Gestionar
        locatorsAnexo1Gestionar.GESTIONAR_BUTTON.click();
        assertThat(locatorsAnexo1Gestionar.GESTIONAR_DIALOG).isVisible();

        List<String> opcion = Arrays.asList(
                "Aceptado", "Rechazado"
        );

        // Tipo de documento
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.TIPO_DOCUMENTO_COMBOBOX,
                opcion,
                "Tipo Documento"
        );

        // Numero de documento
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.NUMERO_DOCUMENTO_COMBOBOX,
                opcion,
                "Numero Documento"
        );

        // Primer nombre
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.PRIMER_NOMBRE_COMBOBOX,
                opcion,
                "Primer nombre"
        );

        // Segundo nombre
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.SEGUNDO_NOMBRE_COMBOBOX,
                opcion,
                "Segundo nombre"
        );

        // primer apellido
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.PRIMER_APELLIDO_COMBOBOX,
                opcion,
                "Primer apellido"
        );

        // segundo apellido
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.SEGUNDO_APELLIDO_COMBOBOX,
                opcion,
                "Segundo apellido"
        );

        // fecha de nacimiento
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.FECHA_NACIMIENTO_COMBOBOX,
                opcion,
                "Fecha de nacimiento"
        );

        // sexo
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.SEXO_COMBOBOX,
                opcion,
                "Sexo"
        );

        // fecha de expedicion
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.FECHA_EXPEDICION_COMBOBOX,
                opcion,
                "Fecha de expedicion"
        );

        // direccion
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.DIRECCION_COMBOBOX,
                opcion,
                "Direccion"
        );

        // telefono
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.TELEFONO_COMBOBOX,
                opcion,
                "Telefono"
        );

        // celular
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.CELULAR_COMBOBOX,
                opcion,
                "celular"
        );

        // municipio residencia
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.MUNICIPIO_RESIDENCIA_COMBOBOX,
                opcion,
                "Municipio de residencia"
        );

        // email
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.EMAIL_COMBOBOX,
                opcion,
                "Email"
        );

        // Direccion alternativa
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.DIRECCION_ALTERNATIVA_COMBOBOX,
                opcion,
                "Direccion alternativa"
        );

        // Contacto emergencia
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.CONTACTO_EMERGENCIA_COMBOBOX,
                opcion,
                "Contacto de emergencia"
        );

        // telefono contacto emergencia
        crearUtils.verificaryLlenarCombobox(
                locatorsAnexo1Gestionar.TELEFONO_CONTACTO_EMERGENCIA,
                opcion,
                "Telefono contacto de emergencia"
        );

        // Guardar
//        locatorsAnexo1Gestionar.GUARDAR_BUTTON.click();
    }
}
