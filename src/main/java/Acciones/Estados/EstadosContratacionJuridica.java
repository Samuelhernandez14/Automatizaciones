package Acciones.Estados;

import Locators.contratacionJuridica;
import Utils.genericos.CrearUtils;
import com.microsoft.playwright.Page;

import java.util.Arrays;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EstadosContratacionJuridica {
    private final contratacionJuridica.ProcesosLocatorsEstados locatorsProcesosEstados;
    private final CrearUtils crearUtils;

    public EstadosContratacionJuridica(Page page) {
        this.locatorsProcesosEstados = new contratacionJuridica.ProcesosLocatorsEstados(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Estados() {
        // Estados
        locatorsProcesosEstados.ESTADOS_BUTTON.click();
        assertThat(locatorsProcesosEstados.ESTADOS_DIALOG).isVisible();
        System.out.println("La ventana Estados se abrió exitosamente!");

        // crear Estados
        locatorsProcesosEstados.CREAR_ESTADO_BUTTON.click();
        assertThat(locatorsProcesosEstados.CREAR_ESTADO_DIALOG).isVisible();
        System.out.println("La ventana Crear Estados se abrió exitosamente!");

        //Tipo
        List<String> tipos = Arrays.asList(
                "Inicio", "Manual", "Fecha", "Comite",
                "Final", "Contrato", "Otro si", "Linea",
                "Linea Aprovada", "Linea Rechazada", "Firma Manual",
                "Informes"
        );
        crearUtils.fillDropDownMenu(
                tipos,
                locatorsProcesosEstados.TIPO_COMBOBOX,
                "Tipo"
        );

        // Nombre
        crearUtils.fillTextBox(
                "nombre",
                locatorsProcesosEstados.NOMBRE_TEXTBOX,
                "Nombre"
        );

        //Activo
        locatorsProcesosEstados.ACTIVO_COMBOBOX.click();

        // Modifica fecha
        locatorsProcesosEstados.MODIFICAR_FECHA_COMBOBOX.click();

        // Modifica Datos
        locatorsProcesosEstados.MODIFICA_DATOS_COMBOBOX.click();

        // Valida Grupo
        locatorsProcesosEstados.VALIDA_GRUPOS_COMBOBOX.click();

        // Descripcion
        crearUtils.fillTextBox(
                "descripcion",
                locatorsProcesosEstados.DESCRIPCION_TEXTBOX,
                "Descripcion"
        );

        // Documento
        crearUtils.fillDropDownMenuWithQuery(
                "",
                locatorsProcesosEstados.DOCUMENTO_COMBOBOX,
                "Documento"
        );

        locatorsProcesosEstados.AGREGAR_DOCUMENTO_BUTTON.click();

        locatorsProcesosEstados.GUARDAR_BUTTON.click();
        assertThat(locatorsProcesosEstados.CREAR_ESTADO_DIALOG).isHidden();
        System.out.println("La ventana emergente se cerró exitosamente!");

        locatorsProcesosEstados.CERRAR_BUTTON.click();
        assertThat(locatorsProcesosEstados.ESTADOS_DIALOG).isHidden();
        System.out.println("La ventana emergente se cerró exitosamente!");
    }
}
