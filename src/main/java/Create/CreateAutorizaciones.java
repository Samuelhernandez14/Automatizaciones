package Create;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;
import com.github.javafaker.Faker;
import java.nio.file.Paths;
import java.util.Locale;
import Utils.*;

public class CreateAutorizaciones {

    private Faker faker;
    private Page page;

    // Constructor para recibir la página
    public CreateAutorizaciones(Page page) {
        this.page = page;
        this.faker = new Faker(new Locale("es"));
    }

    // Método público para ser llamado desde la clase principal
    public void crearAutorizacionCompleta() {
        System.out.println("🚀 Iniciando proceso de creación de autorización...");
        String nombreCompleto = generarNombreCompleto();
        String primerNombre = generarPrimerNombre();
        String segundoNombre = generarPrimerNombre();
        String primerApellido = generarApellido();
        String segundoApellido = generarApellido();
        String telefonoFijo = generarTelefonoFijo();
        String celular = generarCelular();
        String afiliadoCC = execQuery.executeSingleStringQuery("SELECT numero_documento  FROM aseg_afiliados aa WHERE mae_estado_afiliacion_valor = \"Activo\" ORDER BY RAND() LIMIT 1 ");
        String diagnostico = execQuery.executeSingleStringQuery("SELECT codigo FROM ma_diagnosticos md WHERE activo = 1 ORDER BY RAND() LIMIT 1;");
       // String sexoaplica = execQuery.executeSingleStringQuery("");
       // String medicamento = execQuery.executeSingleStringQuery("");


        String cedulaProfesional = generarCedulaCiudadania();
        String numeroRM = generarNumeroDocumento(7);

        try {
            // 1. Iniciar creación y agregar afiliado+
            clickAndWait(AriaRole.BUTTON, "Crear");
            clickAndWait(AriaRole.BUTTON, "Agregar Afiliado");
            System.out.println("✅ Paso 1: Inicio de creación");

            // 2. Buscar y seleccionar afiliado
            fillAndSearch("frmAfiliadoLista:tablaRegistrosAfiliados:j_idt1093", afiliadoCC);
            clickByLabel("Consultar Afiliados", AriaRole.BUTTON, "Refrescar");
            clickByLabel("Consultar Afiliados", AriaRole.GRIDCELL, afiliadoCC);
            System.out.println("✅ Paso 2: Afiliado seleccionado - ");

            // 3. Configurar información del solicitante
            page.locator("[id=\"frmCrear:j_idt197\"]").click();
            fillTextbox("Nombre Completo", primerNombre);
            clickTextbox("Teléfono Fijo");
            fillTextbox("Teléfono Fijo", telefonoFijo );
            clickTextbox("Celular");
            fillTextbox("Celular", celular);
            System.out.println("✅ Paso 3: Información del solicitante configurada");

            // 4. Agregar servicio habilitado
            clickByLabel("Tipo de solicitud", AriaRole.BUTTON, "Agregar servicio habilitado");
            fillAndSearch("frmServiciosHabilitacionBusqueda:tablaRegistrosServiciosHabilitacion:j_idt2788", "8650");
            clickByLabel("Consultar ServiciosHabilitacion", AriaRole.BUTTON, "Refrescar");
            clickAndWaitFirst(AriaRole.GRIDCELL, "8650");
            System.out.println("✅ Paso 4: Servicio habilitado agregado - 8650");

            // 5. Configurar ámbito y solicitud
            selectDropdownBySpan("frmCrear:ambitoCrear", 1, "Ambulatorio");
            fillTextbox("Número Solicitud", "1415646455");
            clickTextbox("Fecha Orden Medica*");
            fillTextbox("Fecha Orden Medica*", "2025-10-01");
            System.out.println("✅ Paso 5: Ámbito y número de solicitud configurados");

            // 6. Agregar IPS
            clickAndWait(AriaRole.BUTTON, "Agregar IPS");
            fillAndSearch("frmIpsLista:tablaRegistrosIps:j_idt1132", "050012180402");
            clickByLabel("Consultar Ips", AriaRole.BUTTON, "Refrescar");
            clickAndWait(AriaRole.GRIDCELL, "050012180402");
            System.out.println("✅ Paso 6: IPS agregada - 050012180402");

            // 7. Configurar información del profesional
            selectDropdownByDiv("frmCrear:tipoDocumentoProfCrear", 1, "Cedula Ciudadania");
            fillTextbox("Número Documento*", cedulaProfesional);
            clickTextbox("Primer Nombre*");
            fillTextbox("Primer Nombre*", segundoNombre);
            fillTextbox("Segundo Nombre", "");
            fillTextbox("Primer Apellido*", primerApellido);
            fillTextbox("Segundo Apellido", segundoApellido);
            fillTextbox("Número RM*", "1232323");
            System.out.println("✅ Paso 7: Información del profesional completada");

            // 8. Agregar especialidad
            clickByLabel("Información Profesional", AriaRole.BUTTON, "Agregar servicio habilitado");
            fillAndSearch("frmEspecialidadBusqueda:tablaRegistrosEspecialidades:j_idt2804", "797");
            clickByLabel("Consultar Especialidad", AriaRole.BUTTON, "Refrescar");
            clickAndWait(AriaRole.GRIDCELL, "797");
            System.out.println("✅ Paso 8: Especialidad agregada - 797");

            // 9. Configurar atención
            selectDropdownBySpan("frmCrear:origenAtenCrear", 1, "Accidente de trabajo");
            selectDropdownBySpan("frmCrear:prioridadAtenCrear", 1, "Prioritaria");
            selectDropdownBySpan("frmCrear:servicioAtenCrear", 1, "Servicios y tecnologías en casos posteriores a urgencia");
            selectDropdownBySpan("frmCrear:ubicacionAtenCrear", 1, "Consulta externa");
            System.out.println("✅ Paso 9: Configuración de atención completada");

            // 10. Agregar diagnóstico
            clickAndWait(AriaRole.BUTTON, "Agregar Diagnostico");
            fillAndSearch("frmDiagnosticoBusqueda:tablaRegistrosDiagnoticos:j_idt2705", diagnostico);
            clickByLabel("Consultar Diagnostico", AriaRole.BUTTON, "Refrescar");
            clickAndWait(AriaRole.GRIDCELL, diagnostico);
            selectInRowBySpan("A001 Colera debido a Vibrio", 1, "Confirmado repetido");
            System.out.println("✅ Paso 10: Diagnóstico agregado - A001");

            // 11. Configurar motivo y finalidad
            selectDropdownByDiv("frmCrear:motec", 1, "Extramural domiciliaria");
            page.locator("[id=\"frmCrear:j_idt301\"]").click();
            clickAndWait(AriaRole.OPTION, "ATENCION DEL PARTO Y PUERPERIO");
            System.out.println("✅ Paso 11: Motivo y finalidad configurados");

            // 12. Agregar procedimiento
            clickAndWait(AriaRole.BUTTON, "Agregar Procedimiento");
            fillAndSearch("frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt2769", "T34001");
            clickByLabel("Consultar Tecnologia", AriaRole.BUTTON, "Refrescar");
            clickAndWait(AriaRole.ROW, "T34001 TRANSPORTE NO ASISTENCIAL MONTEBELLO - CALDAS (IDA Y REGRESO) (CUPS -");

            selectDropdownBySpan("frmGestionarProcedimiento:servicioProcedimiento", 1, "Transporte no Asistencial");
            selectDropdownByDiv("frmGestionarProcedimiento:diagnosticoProcedimiento", 1, "Colera debido a Vibrio");
            page.locator("[id=\"frmGestionarProcedimiento:indicacionesProcedimientoEditar\"]").click();
            page.locator("[id=\"frmGestionarProcedimiento:indicacionesProcedimientoEditar\"]").fill("INDICACIOMN");
            fillTextbox("Cantidad Total", "15");
            page.locator("[id=\"frmGestionarProcedimiento:indicacionesProcedimientoEditar\"]").click();
            clickAndWait(AriaRole.BUTTON, "Aceptar");
            System.out.println("✅ Paso 12: Procedimiento agregado - T34001");

            // 13. Agregar medicamento
            clickAndWait(AriaRole.BUTTON, "Agregar Medicamento");
            fillAndSearchByTitle("frmMedicamentoBusqueda:tablaRegistrosMedicamentos:j_idt2718", "10158");
            clickAndWait(AriaRole.ROW, "10158");

            fillTextbox("Cantidad Total", "12");
            selectDropdownBySpan("frmGestionarMedicamento:diagnosticoProcedimiento", 1, "Colera debido a Vibrio");
            selectDropdownBySpan("frmGestionarMedicamento:causaExternaMedicamento", 1, "Accidente de trabajo");
            selectDropdownBySpan("frmGestionarMedicamento:finalidadMedicamento", 1, "Diagnóstico");
            selectDropdownBySpan("frmGestionarMedicamento:catastroficoMedicamento", 1, "Cirugía Congénita");

            clickTextbox("Fecha formula");
            selectDateRow("2 3 4");
            fillTextbox("Dosis (Dias)*", "2");
            fillTextbox("Frecuencia (Dias)*", "2");
            selectDropdownByDiv("frmGestionarMedicamento:viaMedicamento", 1, "Intramuscular");
            page.locator("[id=\"frmGestionarMedicamento:posologiaMedicamentoEditar\"]").click();
            page.locator("[id=\"frmGestionarMedicamento:posologiaMedicamentoEditar\"]").fill("POSOLOGIA");
            clickAndWait(AriaRole.BUTTON, "Aceptar");
            System.out.println("✅ Paso 13: Medicamento agregado - 10158");

            // 14. Agregar insumo
            clickAndWait(AriaRole.BUTTON, "Agregar Insumo");
            fillAndSearch("frmInsumoBusqueda:tablaRegistrosInsumos:j_idt2737", "17020202");
            clickByLabel("Consultar Insumo", AriaRole.BUTTON, "Refrescar");
            clickAndWait(AriaRole.GRIDCELL, "17020202");
            selectCombobox("Diagnostico*", "Colera debido a Vibrio");
            clickAndWait(AriaRole.BUTTON, "Aceptar");
            System.out.println("✅ Paso 14: Insumo agregado - 17020202");

            // 15. Agregar paquete
            clickAndWait(AriaRole.BUTTON, "Agregar Paquete");
            fillAndSearch("frmPaqueteBusqueda:tablaRegistrosPaquetes:j_idt2753", "879430");
            clickByLabel("Consultar Paquete", AriaRole.BUTTON, "Refrescar");
            clickExact(AriaRole.GRIDCELL, "879430");
            fillTextboxExact("Cantidad", "12");
            page.locator("[id=\"frmGestionarPaquete:diagnosticoPaquete\"] div").nth(1).click();
            selectDropdownBySpan("frmGestionarPaquete:diagnosticoPaquete", 1, "Colera debido a Vibrio");
            clickAndWait(AriaRole.BUTTON, "Aceptar");
            System.out.println("✅ Paso 15: Paquete agregado - 879430");

            // 16. Completar justificación clínica
            selectDropdownBySpan("frmCrear:programaCrear", 1, null); // Doble click
            selectDropdownBySpan("frmCrear:programaCrear", 1, null);
            fillTextbox("Justificación Clínica*", "JUSTIFICACION CLINICA");
            System.out.println("✅ Paso 16: Justificación clínica completada");

            // 17. Agregar adjunto
            clickAndWait(AriaRole.BUTTON, "Agregar Adjunto");
            selectDropdownBySpan("frmAdjuntoGestionar:tipoDocumentoAdjunto", 1, "Alto costo");
            page.getByLabel("Archivo", new Page.GetByLabelOptions().setExact(true)).getByText("Archivo").click();
            page.getByLabel("Archivo", new Page.GetByLabelOptions().setExact(true)).setInputFiles(Paths.get("image (7).png"));
            clickAndWait(AriaRole.BUTTON, " Subir");
            System.out.println("✅ Paso 17: Adjunto agregado");

            // 18. Guardar y validar
            clickAndWait(AriaRole.BUTTON, "Guardar");
            page.getByText("La solicitud 24412426 fue").click();
            System.out.println("✅ Paso 18: Autorización guardada exitosamente");

            System.out.println(" Proceso completado - Solicitud 24412426 creada");

        } catch (Exception e) {
            System.err.println("❌ Error durante la creación de autorización: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    // ================== MÉTODOS AUXILIARES ==================

    private void clickAndWait(AriaRole role, String name) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).waitFor();
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).click();
    }

    private void clickAndWaitFirst(AriaRole role, String name) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).first().waitFor();
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).first().click();
    }

    private void clickExact(AriaRole role, String name) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(name).setExact(true)).waitFor();
        page.getByRole(role, new Page.GetByRoleOptions().setName(name).setExact(true)).click();
    }

    private void clickByLabel(String label, AriaRole role, String name) {
        page.getByLabel(label).getByRole(role, new Locator.GetByRoleOptions().setName(name)).waitFor();
        page.getByLabel(label).getByRole(role, new Locator.GetByRoleOptions().setName(name)).click();
    }

    private void selectDropdownBySpan(String selector, int index, String option) {
        page.locator("[id=\"" + selector + "\"] span").nth(index).waitFor();
        page.locator("[id=\"" + selector + "\"] span").nth(index).click();

        if (option != null) {
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
        }
    }

    private void selectDropdownByDiv(String selector, int index, String option) {
        page.locator("[id=\"" + selector + "\"] div").nth(index).waitFor();
        page.locator("[id=\"" + selector + "\"] div").nth(index).click();

        if (option != null) {
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
        }
    }

    private void selectInRowBySpan(String rowName, int index, String option) {
        page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(rowName))
                .locator("span").nth(index).waitFor();
        page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(rowName))
                .locator("span").nth(index).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
    }

    private void selectCombobox(String placeholder, String option) {
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName(placeholder)).waitFor();
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName(placeholder)).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
    }

    private void fillTextbox(String placeholder, String text) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).waitFor();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).fill(text);
    }

    private void fillTextboxExact(String placeholder, String text) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).fill(text);
    }

    private void clickTextbox(String placeholder) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).waitFor();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).click();
    }

    private void fillAndSearch(String locatorId, String value) {
        page.locator("[id=\"" + locatorId + "\"]").click();
        page.locator("[id=\"" + locatorId + "\"]").fill(value);
    }

    private void fillAndSearchByTitle(String locatorId, String value) {
        page.locator("[id=\"" + locatorId + "\"]").click();
        page.locator("[id=\"" + locatorId + "\"]").fill(value);
        page.getByTitle(value).first().click();
    }

    private void selectDateRow(String rowName) {
        page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(rowName))
                .locator("a").click();
    }

    private String generarNombreCompleto() {
        return faker.name().fullName();
    }

    private String generarPrimerNombre() {
        return faker.name().firstName();
    }

    private String generarApellido() {
        return faker.name().lastName();
    }
    private String generarTelefonoFijo() {
        // Genera un teléfono fijo de 7 dígitos (formato Colombia)
        return faker.number().digits(10);
    }

    private String generarCelular() {
        // Genera un celular de 10 dígitos empezando por 3 (formato Colombia)
        return "3" + faker.number().digits(9);
    }
    private String generarCedulaConDigitos(int numDigitos) {
        int min = (int) Math.pow(10, numDigitos - 1);
        int max = (int) Math.pow(10, numDigitos) - 1;
        return String.valueOf(faker.number().numberBetween(min, max));
    }

    private String generarCedulaCiudadania() {
        return String.valueOf(faker.number().numberBetween(1000000, 99999999));
    }


    private String generarNumeroDocumento(int cantidad) {
        return faker.number().digits(cantidad);
    }
}


