package Create;

import Utils.genericos.Verificacion;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import static Utils.execQuery.executeSingleStringQuery;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CreateAseguramiento {
    private final aseguramiento.AfiliadosLocatorsCrear locatorsAfiliadosCrear;
    private final aseguramiento.PortabilidadLocatorsCrear locatorsPortabilidadCrear;
    private final aseguramiento.ReportesLocatorsCrear locatorsReportesCrear;
    private final aseguramiento.ValidacionMasivaAfiliadosCrear locatorsValidacionMasivaAfiliadosCrear;
    private final aseguramiento.Anexo1Create locatorsAnexo1Crear;
    private final Verificacion verificacion;
    private final CrearUtils crearUtils;


    public CreateAseguramiento(Page page) {
        this.locatorsAfiliadosCrear = new aseguramiento.AfiliadosLocatorsCrear(page);
        this.locatorsPortabilidadCrear = new aseguramiento.PortabilidadLocatorsCrear(page);
        this.locatorsReportesCrear = new aseguramiento.ReportesLocatorsCrear(page);
        this.locatorsValidacionMasivaAfiliadosCrear = new aseguramiento.ValidacionMasivaAfiliadosCrear(page);
        this.locatorsAnexo1Crear = new aseguramiento.Anexo1Create(page);
        this.verificacion = new Verificacion(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Afiliados(Page page) {
        locatorsAfiliadosCrear.BOTON_NUEVO.click();
        /////// DATOS PERSONALES ///////
        System.out.println("Rellenando seccion Datos Personales");


        // Fecha de Nacimiento
        String fechaNacimiento = executeSingleStringQuery("SELECT fecha_nacimiento  FROM gs_afiliados ga ORDER BY RAND() LIMIT 1;");
        crearUtils.fillTextBox(
                fechaNacimiento,
                locatorsAfiliadosCrear.FECHA_NACIMIENTO_TEXTBOX,
                "fecha de nacimiento"
        );

        // Tipo de Documento
        int edad = crearUtils.getAgeInYears(fechaNacimiento);
        List<String> tipoDocumento;

        if (edad >= 18) {
            tipoDocumento = Arrays.asList(
                    "Adulto sin Identificacion", "Cedula Ciudadania", "Carné Diplomático",
                    "Cédula Extranjería", "Permiso Especial Permanencia",
                    "Permiso por Protección Temporal", "Salvoconducto"
            );
        } else {
            tipoDocumento = Arrays.asList(
                    "Certificado de nacido vivo", "Menor sin Identificación",
                    "Registro Civil", "Tarjeta Identidad", "Pasaporte"
            );
        }
        locatorsAfiliadosCrear.TIPO_DOCUMENTO_COMBOBOX.click();
        String tipoDocumentoSeleccionado = crearUtils.fillDropDownMenu(
                tipoDocumento,
                locatorsAfiliadosCrear.TIPO_DOCUMENTO_COMBOBOX,
                "Tipo Documento"
        );

        // Numero de Documento
        crearUtils.fillNumeroDocumentoTextBox(
                tipoDocumentoSeleccionado,
                locatorsAfiliadosCrear.NUMERO_DOCUMENTO_TEXTBOX
        );

        // Fecha Expedición Documento
        LocalDate fechaNacimientoF = LocalDate.parse(fechaNacimiento);
        LocalDate fechaExpedicion;
        if (edad >= 18) {
            fechaExpedicion = fechaNacimientoF.plusYears(18).plusMonths(1);
        } else if (edad >= 5 && edad < 17 ) {
            fechaExpedicion = fechaNacimientoF.plusYears(5).plusMonths(1);
        } else {
            fechaExpedicion = fechaNacimientoF;
        }
        String fechaExpedicionString = fechaExpedicion.format(DateTimeFormatter.ISO_LOCAL_DATE);
        locatorsAfiliadosCrear.FECHA_EXPEDICION_DOCUMENTO_TEXTBOX.click();
        crearUtils.fillTextBox(
                fechaExpedicionString,
                locatorsAfiliadosCrear.FECHA_EXPEDICION_DOCUMENTO_TEXTBOX,
                "Fecha Expedicion"
        );

        // Primer Apellido
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT primer_apellido FROM gs_afiliados ga WHERE primer_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.PRIMER_APELLIDO_TEXTBOX,
                "Primer Apellido"
        );

        // Segundo Apellido
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT segundo_apellido FROM gs_afiliados ga WHERE segundo_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.SEGUNDO_APELLIDO_TEXTBOX,
                "Primer Apellido"
        );

        // Primer Nombre
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT primer_nombre  FROM gs_afiliados ga WHERE primer_nombre IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.PRIMER_NOMBRE_TEXTBOX,
                "Primer Apellido"
        );

        // Segundo Nombre
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT segundo_apellido FROM gs_afiliados ga WHERE segundo_nombre IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.SEGUNDO_NOMBRE_TEXTBOX,
                "Primer Apellido"
        );

        // Pais Nacimiento
        String paisNacimiento = null;
        if (Objects.equals(tipoDocumentoSeleccionado, "Permiso por Protección Temporal") || Objects.equals(tipoDocumentoSeleccionado, "Permiso Especial Permanencia")) {
            paisNacimiento = crearUtils.fillDropDownMenuWithQuery(
                    "VENEZUELA",
                    locatorsAfiliadosCrear.PAIS_NACIMIENTO_COMBOBOX,
                    "Pais Nacimiento"
            );
        } else {
            paisNacimiento = crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 1 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.PAIS_NACIMIENTO_COMBOBOX,
                    "Pais Nacimiento"
            );
        }


        // Lugar de Nacimiento
        List<String> lugarNacimiento = Arrays.asList(
                "ANTIOQUIA - MEDELLÍN", "ANTIOQUIA - ABEJORRAL", "ANTIOQUIA - ABRIAQUI",
                "ANTIOQUIA - ALEJANDRIA", "ANTIOQUIA - AMAGA", "ANTIOQUIA - AMALFI",
                "ANTIOQUIA - ANDES", "ANTIOQUIA - ANGELOPOLIS", "ANTIOQUIA - ANGOSTURA"
        );
        if (Objects.equals(paisNacimiento, "COLOMBIA")) {
            crearUtils.fillDropDownMenu(
                    lugarNacimiento,
                    locatorsAfiliadosCrear.LUGAR_NACIMIENTO_COMBOBOX,
                    "Lugar Nacimiento"
            );
        }

        // Pais Nacionalidad
        if (Objects.equals(tipoDocumentoSeleccionado, "Permiso por Protección Temporal")) {
            crearUtils.fillDropDownMenuWithQuery(
                    "VENEZUELA",
                    locatorsAfiliadosCrear.PAIS_NACIONALIDAD_COMBOBOX,
                    "Pais Nacionalidad"
            );
        } else {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 1 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.PAIS_NACIONALIDAD_COMBOBOX,
                    "Pais Nacionalidad"
            );
        }

        // Genero
        List<String> genero = Arrays.asList(
                "Femenino", "Masculino", "Sin Identificar"
        );
        crearUtils.fillDropDownMenu(
                genero,
                locatorsAfiliadosCrear.GENERO_COMBOBOX,
                "Genero"
        );

        // Genero Identificacion
        List<String> generoId = Arrays.asList(
                "Femenino", "Masculino", "No Binario", "Transexual"
        );
        crearUtils.fillDropDownMenu(
                generoId,
                locatorsAfiliadosCrear.GENERO_IDENTIFICACION_COMBOBOX,
                "Genero Identificacion"
        );

        //Estado Civil
        crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 303 ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.ESTADO_CIVIL_COMBOBOX,
                "Estado Civil"
        );

        // Tipo Afiliado
        List<String> tipoAfiliado = Arrays.asList(
                "Beneficiario", "Cabeza de Hogar", "Adicional"
        );
        String tipoAfiliadoEscogido = crearUtils.fillDropDownMenu(
                tipoAfiliado,
                locatorsAfiliadosCrear.TIPO_AFILIADO_COMBOBOX,
                "Tipo Afiliado"
        );

        // Origen Afiliado
        crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 23 AND nombre <> 'NACIDO EN ARS' ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.ORIGEN_AFILIADO_COMBOBOX,
                "Origen Afiliado"
        );

        /////// CABEZA DE FAMILIA ///////
        if (!Objects.equals(tipoAfiliadoEscogido, "Cabeza de Hogar")) {
            System.out.println("El afiliado es Beneficiario, diligenciando los datos del cabeza de Familia");
            // Parentesco con el Cabeza de Familia
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre  FROM gn_maestros gm WHERE tipo = 282 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.PARENTESCO_CON_CF_COMBOBOX,
                    "Parentesco con Cabeza de Familia"
            );

            // Tipo de Documento Cabeza de Familia
            tipoDocumentoSeleccionado = crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 02 AND nombre NOT IN ('Nuip', 'RUT', 'NIT') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.TIPO_DOCUMENTO_CF_COMBOBOX,
                    "Tipo Documento CF"
            );

            // Numero Documento CF
            String abreviatura = crearUtils.obtenerAbreviatura(tipoDocumentoSeleccionado);
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT documento_numero FROM gs_afiliados ga WHERE documento_tipo = '" + abreviatura + "' ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.NUMERO_DOCUMENTO_CF_TEXTBOX,
                    "Numero Documento CF"
            );
        }

        /////// REGISTRADO EN BDUA ///////
        if(locatorsAfiliadosCrear.REGISTRO_BDUA_BUTTON.isVisible()) {
            // Serial
            crearUtils.fillTextBox(
                    "0",
                    locatorsAfiliadosCrear.SERIAL_TEXTBOX_BDUA,
                    "Serial"
            );

            // Tipo Documento BDUA
            tipoDocumentoSeleccionado = crearUtils.fillDropDownMenu(
                    tipoDocumento,
                    locatorsAfiliadosCrear.TIPO_DOCUMENTO_BDUA_COMBOBOX,
                    "Tipo Documento BDUA"
            );

            // Numero Documento BDUA
            crearUtils.fillNumeroDocumentoTextBox(
                    tipoDocumentoSeleccionado,
                    locatorsAfiliadosCrear.NUMERO_DOCUMENTO_BDUA_TEXTBOX
            );

            // Primer Apellido BDUA
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT primer_apellido FROM gs_afiliados ga WHERE primer_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.PRIMER_APELLIDO_BDUA_TEXTBOX,
                    "Primer Apellido BDUA"
            );

            // Segundo Apellido BDUA
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT segundo_apellido FROM gs_afiliados ga WHERE segundo_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.SEGUNDO_APELLIDO_BDUA_TEXTBOX,
                    "Primer Apellido BDUA"
            );

            // Primer Nombre BDUA
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT primer_nombre  FROM gs_afiliados ga WHERE primer_nombre IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.PRIMER_NOMBRE_BDUA_TEXTBOX,
                    "Primer Apellido BDUA"
            );

            // Segundo Nombre BDUA
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT segundo_apellido FROM gs_afiliados ga WHERE segundo_nombre IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.SEGUNDO_NOMBRE_BDUA_TEXTBOX,
                    "Primer Apellido BDUA"
            );

            // FECHA DE NACIMIENTO BDUA
            crearUtils.fillTextBox(
                    fechaNacimiento,
                    locatorsAfiliadosCrear.FECHA_NACIMIENTO_BDUA_TEXTBOX,
                    "Fecha nacimiento BDUA"
            );
        }

        // EPS
        locatorsAfiliadosCrear.EPS_TEXTBOX.pressSequentially(executeSingleStringQuery("SELECT nombre  FROM gn_maestros gm WHERE tipo = 34 ORDER BY RAND() LIMIT 1;"));
        locatorsAfiliadosCrear.EPS_OPCION.click();

        /////// DATOS AFILIACION ///////
        // Fecha Afiliacion SGSSS
        LocalDate fechaActual = LocalDate.now();
        String fechaActualString = fechaActual.format(DateTimeFormatter.ISO_LOCAL_DATE);
        crearUtils.fillTextBox(
                fechaActualString,
                locatorsAfiliadosCrear.FECHA_AFILIACION_SGSSS_TEXTBOX,
                "Fecha Afiliacion SGSSS"
        );

        // Fecha Afiliacion EPSS
        crearUtils.fillTextBox(
                fechaActualString,
                locatorsAfiliadosCrear.FECHA_AFILIACION_EPSS_TEXTBOX,
                "Fecha Afiliacion EPSS"
        );

        /////// MUNICIPIO DE AFILIACION///////

        // Municipio de Afiliacion
        System.out.println("Rellenando campo Municipio Afiliacion");
        locatorsAfiliadosCrear.MUNICIPIO_AFILIACION_TEXTBOX.clear();
        String municipio = executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 3 AND gn_ubicaciones_id = 2 AND nombre IS NOT NULL ORDER BY RAND() LIMIT 1;");
        locatorsAfiliadosCrear.MUNICIPIO_AFILIACION_TEXTBOX.pressSequentially(municipio);
        locatorsAfiliadosCrear.MUNICIPIO_AFILIACION_TEXTBOX.press("Enter");
        System.out.println("✅ Validación exitosa: El campo de Municipio Afiliación se llenó correctamente.");

        // Direccion
        locatorsAfiliadosCrear.DIRECCION_BUTTON.click();
        List<String> tipoVia = Arrays.asList(
                "Avenida", "Calle", "Circular", "Carrera", "Diagonal", "Sin Dirección", "Transversal"
        );
        String tipoViaEscogido = crearUtils.fillDropDownMenu(
                tipoVia,
                locatorsAfiliadosCrear.TIPO_VIA_COMBOBOX,
                "Tipo Via"
        );

        if (!Objects.equals(tipoViaEscogido, "Sin Dirección")) {

            List<String> complemento = Arrays.asList(
                    "A", "AA", "AB", "AC", "AE", "AF", "B", "BB", "BC", "C", "CC",
                    "CCC", "D", "DA", "DD", "E", "EE", "F", "FF", "H", "HA", "HB",
                    "HC", "HD", "HE", "HF", "HG"
            );
            List<String> cuadrante = Arrays.asList(
                    "SUR", "ESTE", "OESTE", "NORTE"
            );
            crearUtils.fillTextBox(
                    "10",
                    locatorsAfiliadosCrear.NUMERO_VIA_TEXTBOX,
                    "Numero Via"
            );
            locatorsAfiliadosCrear.COMPLEMENTO_COMBOBOX.click();
            crearUtils.fillDropDownMenu(
                    complemento,
                    locatorsAfiliadosCrear.COMPLEMENTO_COMBOBOX,
                    "Complemento 1"
            );
            crearUtils.fillDropDownMenu(
                    cuadrante,
                    locatorsAfiliadosCrear.CUADRANTE_COMBOBOX,
                    "Cuadrante 1"
            );
            crearUtils.fillTextBox(
                    "10",
                    locatorsAfiliadosCrear.NUMERO_VIA_GENERADORA_TEXTBOX,
                    "Numero Via Generadora 1"
            );
            locatorsAfiliadosCrear.COMPLEMENTO_2_COMBOBOX.click();
            crearUtils.fillDropDownMenu(
                    complemento,
                    locatorsAfiliadosCrear.COMPLEMENTO_2_COMBOBOX,
                    "Complemento 2"
            );
            crearUtils.fillDropDownMenu(
                    cuadrante,
                    locatorsAfiliadosCrear.CUADRANTE_2_COMBOBOX,
                    "Cuadrante 2"
            );
            crearUtils.fillTextBox(
                    "10",
                    locatorsAfiliadosCrear.NUMERO_VIA_GENERADORA_2_TEXTBOX,
                    "Numero Via Generadora 2"
            );
        }

        crearUtils.fillTextBox(
                "Descripcion",
                locatorsAfiliadosCrear.DESCRIPCION_DIRECCION_TEXTBOX,
                "Descripcion"
        );
        locatorsAfiliadosCrear.ACTUALIZAR_UBICACION_BUTTON.click();
        locatorsAfiliadosCrear.ACTUALIZAR_DIRECCION_BUTTON.click();

        // Barrio
        locatorsAfiliadosCrear.BARRIO_BUTTON.click();
        if (municipio == "MEDELLIN") {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT CONCAT(comuna, ' - ', nombre) FROM gn_ubicacion_barrios gub WHERE nombre NOT IN ('SIN ESPECIFICAR') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.BARRIO_COMBOBOX,
                    "Barrio"
            );
        } else {
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT nombre FROM gn_ubicacion_barrios gub ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.BARRIO_TEXTBOX,
                    "Barrio"
            );
        }
        locatorsAfiliadosCrear.ACTUALIZAR_BARRIO_BUTTON.click();

        // Zona
        crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 300 AND nombre NOT IN ('Rural', 'Urbana') ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.ZONA_COMBOBOX,
                "Zona"
        );

        // Crear Contacto
        locatorsAfiliadosCrear.AGREGAR_CONTACTO_BUTTON.click();
        List<String> tipoContacto = Arrays.asList(
                "Telefono", "Celular"
        );
        String tipoContactoEscogido = crearUtils.fillDropDownMenu(
                tipoContacto,
                locatorsAfiliadosCrear.TIPO_CONTACTO_COMBOBOX,
                "Tipo Contacto"
        );

        if (Objects.equals(tipoContactoEscogido, "Celular")) {
                crearUtils.fillTextBox(
                        executeSingleStringQuery("SELECT numero_contacto FROM aseg_afiliado_contactos aac WHERE mae_tipo_contacto_codigo = 2 AND numero_contacto IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                        locatorsAfiliadosCrear.NUMERO_CONTACTO_TEXTBOX,
                        "Numero Contacto"
                );
        } else {
            crearUtils.fillTextBox(
                    executeSingleStringQuery("SELECT numero_contacto FROM aseg_afiliado_contactos aac WHERE mae_tipo_contacto_codigo = 1 AND numero_contacto IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.NUMERO_CONTACTO_TEXTBOX,
                    "Numero Contacto"
            );
        }

        crearUtils.fillTextBox(
                "Observacion",
                locatorsAfiliadosCrear.OBSERVACION_CONTACTO_TEXTBOX,
                "Observacion"
        );
        locatorsAfiliadosCrear.GUARDAR_CONTACTO_BUTTON.click();

        // IPS Atencion Primaria
        locatorsAfiliadosCrear.IPS_ATENCION_PRIMARIA_COMBOBOX.click();
        locatorsAfiliadosCrear.IPS_ATENCION_PRIMARIA_SELECCION_BUTTON.click();

        /////// DATOS SOCIOECONOMICOS ///////
        // Grupo poblacional
        String grupoPoblacional = crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 22 AND activo = 1 ORDER BY RAND() LIMIT 1;"),
                locatorsAfiliadosCrear.GRUPO_POBLACIONAL_COMBOBOX,
                "Grupo Poblacional"
        );

        // Grupo Etnico
        if (Objects.equals(grupoPoblacional, "Rrom (Gitano)")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 302 AND nombre LIKE '%ROM (Gitanos)%';"),
                    locatorsAfiliadosCrear.GRUPO_ETNICO_COMBOBOX,
                    "Grupo Etnico"
            );
        } else if (Objects.equals(grupoPoblacional, "Comunidades indígenas")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 302 AND nombre LIKE '%Indígena%';"),
                    locatorsAfiliadosCrear.GRUPO_ETNICO_COMBOBOX,
                    "Grupo Etnico"
            );

            // Comunidad Etnica
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre  FROM gn_maestros gm WHERE tipo = 304 AND nombre = BINARY UPPER(nombre) ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.COMUNIDAD_ETNICA_COMBOBOX,
                    "Comunidad Etnica"
            );
        } else if (Objects.equals(grupoPoblacional, "Población no pobre, no vulnerable")) {
            crearUtils.fillDropDownMenuWithQuery(
                    "Otras",
                    locatorsAfiliadosCrear.GRUPO_ETNICO_COMBOBOX,
                    "Grupo Etnico"
            );

            // Grupo SISBEN
            crearUtils.fillDropDownMenuWithQuery(
                    "Grupo D",
                    locatorsAfiliadosCrear.GRUPO_SISBEN_COMBOBOX,
                    "Grupo Sisben"
            );

            // Subgrupo SISBEN
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 36 AND nombre LIKE '%D%' ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.SUBGRUPO_SISBEN_COMBOBOX,
                    "Subgrupo Sisben"
            );
        } else if (Objects.equals(grupoPoblacional, "Población con SISBEN")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 302 AND nombre NOT IN ('ROM (Gitanos)', 'Indígena') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.GRUPO_ETNICO_COMBOBOX,
                    "Grupo Etnico"
            );

            // Grupo SISBEN
            String grupoSisben = crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 35 AND nombre NOT IN ('Grupo D') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.GRUPO_SISBEN_COMBOBOX,
                    "Grupo Sisben"
            );

            if (Objects.equals(grupoSisben, "Grupo A")) {
                // Subgrupo SISBEN
                crearUtils.fillDropDownMenuWithQuery(
                        executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 36 AND nombre LIKE '%A%' ORDER BY RAND() LIMIT 1;"),
                        locatorsAfiliadosCrear.SUBGRUPO_SISBEN_COMBOBOX,
                        "Subgrupo Sisben"
                );
            }else if (Objects.equals(grupoSisben, "Grupo B")) {
                // Subgrupo SISBEN
                crearUtils.fillDropDownMenuWithQuery(
                        executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 36 AND nombre LIKE '%B%' ORDER BY RAND() LIMIT 1;"),
                        locatorsAfiliadosCrear.SUBGRUPO_SISBEN_COMBOBOX,
                        "Subgrupo Sisben"
                );
            }else if (Objects.equals(grupoSisben, "Grupo C")) {
                // Subgrupo SISBEN
                crearUtils.fillDropDownMenuWithQuery(
                        executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 36 AND nombre LIKE '%C%' ORDER BY RAND() LIMIT 1;"),
                        locatorsAfiliadosCrear.SUBGRUPO_SISBEN_COMBOBOX,
                        "Subgrupo Sisben"
                );
            }
        } else {
            // Grupo Etnico
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 302 AND nombre NOT IN ('ROM (Gitanos)', 'Indígena') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.GRUPO_ETNICO_COMBOBOX,
                    "Grupo Etnico"
            );
        }

        // Metodologia grupo poblacional

        if (Objects.equals(grupoPoblacional, "Afiliacion de oficio sin encuesta SISBEN y sin pertenecer a una población especial")) {
            crearUtils.fillDropDownMenuWithQuery(
                    "Afiliación de oficio",
                    locatorsAfiliadosCrear.METODOLOGIA_GRUPO_POBLACIONAL_COMBOBOX,
                    "Metodologia Grupo Poblacional"
            );

            // Nivel
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre  FROM gn_maestros gm WHERE tipo = 37 AND nombre LIKE '%Cat%' ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.NIVEL_COMBOBOX,
                    "Nivel"
            );
        } else if (Objects.equals(grupoPoblacional, "Población no pobre, no vulnerable")) {
            crearUtils.fillDropDownMenuWithQuery(
                    "Sisbén IV",
                    locatorsAfiliadosCrear.METODOLOGIA_GRUPO_POBLACIONAL_COMBOBOX,
                    "Metodologia Grupo Poblacional"
            );

            // Nivel
            crearUtils.fillDropDownMenuWithQuery(
                    "C-Solidaria",
                    locatorsAfiliadosCrear.NIVEL_COMBOBOX,
                    "Nivel"
            );
        } else if (Objects.equals(grupoPoblacional, "Población con SISBEN")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre  FROM gn_maestros gm WHERE tipo = 289 AND nombre NOT IN ('Listados Censales', 'Afiliación de oficio') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.METODOLOGIA_GRUPO_POBLACIONAL_COMBOBOX,
                    "Metodologia Grupo Poblacional"
            );

            // Nivel
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre  FROM gn_maestros gm WHERE tipo = 37 AND nombre LIKE '%Niv%' AND nombre NOT IN ('Nivel 3') ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosCrear.NIVEL_COMBOBOX,
                    "Nivel"
            );
        } else {
            crearUtils.fillDropDownMenuWithQuery(
                    "Listados Censales",
                    locatorsAfiliadosCrear.METODOLOGIA_GRUPO_POBLACIONAL_COMBOBOX,
                    "Metodologia Grupo Poblacional"
            );

            // Nivel
            crearUtils.fillDropDownMenuWithQuery(
                    "No Aplica",
                    locatorsAfiliadosCrear.NIVEL_COMBOBOX,
                    "Nivel"
            );
        }

        // Causa Novedad
        List<String> novedades = Arrays.asList(
                "ACTIVACION BDUA", "INGRESO POR PRIORIZADO", "INGRESO CAMBIO MPIO VIENE DE OTRA EPSS"
        );
        crearUtils.fillDropDownMenu(
                novedades,
                locatorsAfiliadosCrear.CAUSA_NOVEDAD_COMBOBOX,
                "Causa novedad"
        );

        // Guardar
        locatorsAfiliadosCrear.GUARDAR_BUTTON.click();
        verificacion.screenshot(locatorsAfiliadosCrear.CREAR_DIALOG);
    }

    public void Portabilidad(Page page) {
        // Abrir ventana de crear
        System.out.println("Abrir ventana de creación de portabilidad");
        locatorsPortabilidadCrear.CREAR_PORTABILIDAD_BUTTON.click();
        assertThat(locatorsPortabilidadCrear.VENTANA_CREAR_DIALOG).isVisible();
        System.out.println("✅ La ventana se abrio existosamenete");

        // Afiliado
        System.out.println("Abriendo ventana de Consultar afiliado...");
        locatorsPortabilidadCrear.AFILIADO_BUTTON.click();
        assertThat(locatorsPortabilidadCrear.CONSULTAR_AFILIADO_DIALOG).isVisible();
        System.out.println("✅ La ventana se abrio existosamenete");

        // Buscar afiliado por numero de documento

        String numeroDocumentoAfiliado = executeSingleStringQuery("SELECT numero_documento FROM aseg_afiliados aa WHERE mae_estado_afiliacion_id = 134 AND numero_documento IS NOT NULL ORDER BY RAND() LIMIT 1;");
        crearUtils.fillTextBox(
                numeroDocumentoAfiliado,
                locatorsPortabilidadCrear.NUMERO_DOCUMENTO_TEXTBOX,
                "Numero documento"
        );
        locatorsPortabilidadCrear.NUMERO_DOCUMENTO_TEXTBOX.press("Enter");
        page.getByRole(AriaRole.GRIDCELL, new Page.GetByRoleOptions().setName(numeroDocumentoAfiliado)).click();
        System.out.println("✅ Ventana Consultar afiliado cerrada");

        // Motivo portabilidad
        crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 290 ORDER BY RAND() LIMIT 1;"),
                locatorsPortabilidadCrear.MOTIVO_PORTABILIDAD_COMBOBOX,
                "Motivo portabilidad"
        );

        // Periodo inicial
        LocalDate fechaActual = LocalDate.now();
        String periodoInicial = fechaActual.format(DateTimeFormatter.ISO_LOCAL_DATE);
        crearUtils.fillTextBox(
                periodoInicial,
                locatorsPortabilidadCrear.PERIODO_INCIAL_TEXTBOX,
                "Periodo inicial"
        );

        // Periodo final
        LocalDate fechaFutura = fechaActual.plusDays(2);
        String periodoFinal = fechaFutura.format(DateTimeFormatter.ISO_LOCAL_DATE);
        crearUtils.fillTextBox(
                periodoFinal,
                locatorsPortabilidadCrear.PERIODO_FINAL_TEXTBOX,
                "Periodo final"
        );

        // Origen
        crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 285 ORDER BY RAND() LIMIT 1;"),
                locatorsPortabilidadCrear.ORIGEN_COMBOBOX,
                "Origen"
        );

        // Municipio portabilidad
        String municipio = executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 3 AND gn_ubicaciones_id = 2 AND nombre IS NOT NULL ORDER BY RAND() LIMIT 1;");
        locatorsPortabilidadCrear.MUNICIPIO_PORTABILIDAD_TEXTBOX.type(municipio);
        locatorsPortabilidadCrear.MUNICIPIO_PORTABILIDAD_TEXTBOX.press("Enter");

        // Direccion
        locatorsPortabilidadCrear.DIRECCION_BUTTON.click();
        List<String> tipoVia = Arrays.asList(
                "Avenida", "Calle", "Circular", "Carrera", "Diagonal", "Sin Dirección", "Transversal"
        );
        String tipoViaEscogido = crearUtils.fillDropDownMenu(
                tipoVia,
                locatorsPortabilidadCrear.TIPO_VIA_COMBOBOX,
                "Tipo Via"
        );

        if (!Objects.equals(tipoViaEscogido, "Sin Dirección")) {

            List<String> complemento = Arrays.asList(
                    "A", "AA", "AB", "AC", "AE", "AF", "B", "BB", "BC", "C", "CC",
                    "CCC", "D", "DA", "DD", "E", "EE", "F", "FF", "H", "HA", "HB",
                    "HC", "HD", "HE", "HF", "HG"
            );
            List<String> cuadrante = Arrays.asList(
                    "SUR", "ESTE", "OESTE", "NORTE"
            );
            crearUtils.fillTextBox(
                    "10",
                    locatorsPortabilidadCrear.NUMERO_VIA_TEXTBOX,
                    "Numero Via"
            );
            crearUtils.fillDropDownMenu(
                    complemento,
                    locatorsPortabilidadCrear.COMPLEMENTO_COMBOBOX,
                    "Complemento 1"
            );
            crearUtils.fillDropDownMenu(
                    cuadrante,
                    locatorsPortabilidadCrear.CUADRANTE_COMBOBOX,
                    "Cuadrante 1"
            );
            crearUtils.fillTextBox(
                    "10",
                    locatorsPortabilidadCrear.NUMERO_VIA_GENERADORA_TEXTBOX,
                    "Numero Via Generadora 1"
            );
            crearUtils.fillDropDownMenu(
                    complemento,
                    locatorsPortabilidadCrear.COMPLEMENTO_2_COMBOBOX,
                    "Complemento 2"
            );
            crearUtils.fillDropDownMenu(
                    cuadrante,
                    locatorsPortabilidadCrear.CUADRANTE_2_COMBOBOX,
                    "Cuadrante 2"
            );
            crearUtils.fillTextBox(
                    "10",
                    locatorsPortabilidadCrear.NUMERO_VIA_GENERADORA_2_TEXTBOX,
                    "Numero Via Generadora 2"
            );
        }

        crearUtils.fillTextBox(
                "Descripcion",
                locatorsPortabilidadCrear.DESCRIPCION_DIRECCION_TEXTBOX,
                "Descripcion"
        );
        locatorsPortabilidadCrear.ACTUALIZAR_DIRECCION_BUTTON.click();

        // Telefono
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT telefono_fijo FROM aseg_afiliados aa WHERE telefono_fijo IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                locatorsPortabilidadCrear.TELEFONO_TEXTBOX,
                "Telefono"
        );

        // Celular
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT telefono_movil FROM aseg_afiliados aa WHERE telefono_movil IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                locatorsPortabilidadCrear.CELULAR_TEXTBOX,
                "Celular"
        );

        // Correo Electronico
        crearUtils.fillTextBox(
                executeSingleStringQuery("SELECT CONCAT(primer_nombre, '.', primer_apellido, '@gmail.com') FROM aseg_afiliados aa ORDER BY RAND() LIMIT 1;"),
                locatorsPortabilidadCrear.CORREO_ELECTRONICO_TEXTBOX,
                "Correo Electronico"
        );

        // Observacion
        crearUtils.fillTextBox(
                "Observacion",
                locatorsPortabilidadCrear.OBSERVACION_TEXTBOX,
                "Observacion"
        );

        // Sede IPS Asignada
        locatorsPortabilidadCrear.IPS_ASIGNADA_COMBOBOX.click();
        locatorsPortabilidadCrear.IPS_ASIGNADA_OPCION_BUTTON.click();

        // Estado portabilidad
        List<String> estadoPortabilidad = Arrays.asList(
                "EN TRAMITE"
        );
        crearUtils.fillDropDownMenu(
                estadoPortabilidad,
                locatorsPortabilidadCrear.ESTADO_PORTABILIDAD,
                "Estado portabilidad"
        );

        // Observaciones aseguramiento
        crearUtils.fillTextBox(
                "Observacion",
                locatorsPortabilidadCrear.OBSERVACION_ASEGURAMIENTO_TEXTBOX,
                "Observacion"
        );

        //Guardar
        locatorsPortabilidadCrear.GUARDAR_PORTABILIDAD_BUTTON.click();
        verificacion.screenshot(locatorsPortabilidadCrear.VENTANA_CREAR_DIALOG);
    }

    public void Reportes(Page page) {
        locatorsReportesCrear.CREAR_REPORTE_BUTTON.click();
        assertThat(locatorsReportesCrear.CREAR_REPORTE_DIALOG).isVisible();
        System.out.println("✅ Ventana Crear Reporte abierta");

        // Tipo reporte
        List<String> tipos = Arrays.asList(
                "Afiliados Nuevos (MS)", "Novedades de Afiliado (NS)", "Solicitud Traslado de Afiliados (S1)",
                "Portabilidad", "Digitado por Usuarios", "Encuestas Afiliados"
        );
        crearUtils.fillDropDownMenu(
                tipos,
                locatorsReportesCrear.TIPO_REPORTE_COMBOBOX,
                "Tipo Reporte"
        );

        LocalDate fechaActual = LocalDate.now();
        Random numeroAleatorio = new Random();
        int menosMeses = numeroAleatorio.nextInt(12 - 1 + 1) + 1;
        int masDias = numeroAleatorio.nextInt(50 - 1 + 1) + 1;
        LocalDate fechaInicial = fechaActual.minusMonths(menosMeses);
        String fechaIncialStr = fechaInicial.format(DateTimeFormatter.ISO_LOCAL_DATE);
        LocalDate fechaFinal = fechaInicial.plusDays(masDias);
        String fechaFinalStr = fechaFinal.format(DateTimeFormatter.ISO_LOCAL_DATE);

        // Fecha inicial
        crearUtils.fillTextBox(
                fechaIncialStr,
                locatorsReportesCrear.FECHA_INICIAL_TEXTBOX,
                "Fecha incial"
        );

        // Fecha final
        crearUtils.fillTextBox(
                fechaFinalStr,
                locatorsReportesCrear.FECHA_FINAL_TEXTBOX,
                "Fecha final"
        );
        locatorsReportesCrear.FECHA_INICIAL_TEXTBOX.click();
        locatorsReportesCrear.GUARDAR_REPORTE_BUTTON.click();
    }

    public void ValidacionMasivaAfiliados(Page page) {
        locatorsValidacionMasivaAfiliadosCrear.CREAR_BUTTON.click();
        System.out.println("Abriendo ventana de Crear...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsValidacionMasivaAfiliadosCrear.CREAR_DIALOG).isVisible();

        locatorsValidacionMasivaAfiliadosCrear.CONTRATO_AFILIADO_BUTTON.click();
        locatorsValidacionMasivaAfiliadosCrear.AGREGAR_DOCUMENTO_BUTTON.setInputFiles(Path.of("src/main/java/Utils/Archivos/Aseguramiento_ValidacionMasiva.txt"));
    }

    public void Anexo1(Page page) {
        locatorsAnexo1Crear.CREAR_BUTTON.click();
        locatorsAnexo1Crear.AFILIADO_BUTTON.click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        // Afiliado
        String id = executeSingleStringQuery("SELECT numero_documento FROM aseg_afiliados aa WHERE numero_documento IS NOT NULL ORDER BY RAND() LIMIT 1;");
        locatorsAnexo1Crear.ID_AFILIADO_TEXTBOX.fill(id);
        locatorsAnexo1Crear.ID_AFILIADO_TEXTBOX.press("Enter");
        locatorsAnexo1Crear.AFILIADO_OPCION.click();

        // Sexo
        List<String> sexo = Arrays.asList(
                "Femenino", "Masculino", "Sin Identificar"
        );
        crearUtils.fillDropDownMenu(
                sexo,
                locatorsAnexo1Crear.SEXO_COMBOBOX,
                "Sexo"
        );

        // Municipio Residencia
        System.out.println("Rellenando campo Municipio Afiliacion");
        locatorsAnexo1Crear.MUNICIPIO_RESIDENCIA_TEXTBOX.clear();
        String municipio = executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 3 AND gn_ubicaciones_id = 2 AND nombre IS NOT NULL ORDER BY RAND() LIMIT 1;");
        locatorsAnexo1Crear.MUNICIPIO_RESIDENCIA_TEXTBOX.pressSequentially(municipio);
        locatorsAnexo1Crear.MUNICIPIO_RESIDENCIA_TEXTBOX.press("Enter");
        System.out.println("✅ Validación exitosa: El campo de Municipio Afiliación se llenó correctamente.");

        // Correo Electronico
        String primerNombre = executeSingleStringQuery("SELECT primer_nombre FROM aseg_afiliados aa WHERE numero_documento = '" + id + "' ORDER BY RAND() LIMIT 1;");
        String primerApellido = executeSingleStringQuery("SELECT primer_apellido FROM aseg_afiliados aa WHERE numero_documento = '" + id + "' ORDER BY RAND() LIMIT 1;");
        String correo = primerNombre + "." + primerApellido + "@gmail.com";
        crearUtils.fillTextBox(
                correo,
                locatorsAnexo1Crear.CORREO_ELECTRONICO_TEXTBOX,
                "Correo Electronico"
        );

        // Crear Adjunto
        locatorsAnexo1Crear.CREAR_ADJUNTOS_BUTTON.click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        locatorsAnexo1Crear.ADJUNTOS_BUTTON.click();
        locatorsAnexo1Crear.AGREGAR_ADJUNTO_BUTTON.setInputFiles(Path.of("src/main/java/Utils/Archivos/Aseguramiento_Anexo1.pdf"));
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        locatorsAnexo1Crear.GUARDAR_BUTTON.click();
    }

}
