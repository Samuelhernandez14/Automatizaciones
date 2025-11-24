package FiltrosBusquedad;

import com.microsoft.playwright.Page;
import Utils.genericos.FiltrosUtils;
import Locators.aseguramiento;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import static Utils.execQuery.executeSingleStringQuery;

public class FiltrosAseguramiento {

    private final aseguramiento.AfiliadosLocatorsFiltros locatorsAfiliadosFiltros;
    private final aseguramiento.PortabilidadLocatorsFiltros locatorsPortabilidadFiltros;
    private final aseguramiento.ReportesLocatorsFiltros locatorsReportesFiltros;
    private final aseguramiento.CargasMasivasLocatorsFiltros locatorsCargasMasivasFiltros;
    private final aseguramiento.ValidacionMasivaAfiliadosLocatorsFiltros locatorsValidacionMasivaFiltros;
    private final aseguramiento.CertificadoAseguramientoFiltros locatorsCertificadoAseguramiento;
    private final aseguramiento.Anexo1Filtros locatorsAnexo1;
    private final FiltrosUtils filtrosUtils;

    // The constructor initializes the Page, Locators, and the utility class.
    public FiltrosAseguramiento(Page page) {
        this.locatorsAfiliadosFiltros = new aseguramiento.AfiliadosLocatorsFiltros(page);
        this.locatorsPortabilidadFiltros = new aseguramiento.PortabilidadLocatorsFiltros(page);
        this.locatorsReportesFiltros = new aseguramiento.ReportesLocatorsFiltros(page);
        this.locatorsCargasMasivasFiltros = new aseguramiento.CargasMasivasLocatorsFiltros(page);
        this.locatorsValidacionMasivaFiltros = new aseguramiento.ValidacionMasivaAfiliadosLocatorsFiltros(page);
        this.locatorsCertificadoAseguramiento = new aseguramiento.CertificadoAseguramientoFiltros(page);
        this.locatorsAnexo1 = new aseguramiento.Anexo1Filtros(page);
        this.filtrosUtils = new FiltrosUtils(page);
    }

    public void Afiliados() {
        // -- FILTRO ESTADO AFILIACION --
        List<String> estadosAfiliacion = Arrays.asList(
                "Activo", "Inactivo", "Suspendido", "Retirado", "Fallecido",
                "Traslado anulado", "Duplicado", "Retiro por resolución del municipio",
                "Pendiente de Soporte", "Activo por Emergencia",
                "Protección Laboral", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estadosAfiliacion,
                locatorsAfiliadosFiltros.ESTADO_AFILIACION_DROPDOWN,
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[REPLACE_INDEX]/td[2]/span[2]",
                "estado"
        );

        // -- FILTROS REGIMEN AFILIACION --
        List<String> regimenAfiliacion = Arrays.asList("SUBSIDIADO", "CONTRIBUTIVO", "--");
        filtrosUtils.applyAndValidateDropdownFilter(
                regimenAfiliacion,
                locatorsAfiliadosFiltros.REGIMEN_AFILIACION_DROPDOWN,
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[REPLACE_INDEX]/td[3]/span[2]",
                "régimen"
        );

        // Filtro de ID Afiliado
        filtrosUtils.applyAndValidateUniqueTextFieldFilter(
                locatorsAfiliadosFiltros.ID_AFILIADO_HEADER,
                locatorsAfiliadosFiltros.CAMPO_ID_AFILIADO,
                executeSingleStringQuery("SELECT id FROM gs_afiliados ga ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[4]/span[2]",
                "ID de Afiliado",
                locatorsAfiliadosFiltros.TABLE_ROWS
        );

        // Filtro de Contrato
        filtrosUtils.applyAndValidateUniqueTextFieldFilter(
                locatorsAfiliadosFiltros.CONTRATO_HEADER,
                locatorsAfiliadosFiltros.CAMPO_CONTRATO,
                executeSingleStringQuery("SELECT id_afiliado  FROM aseg_afiliados aa WHERE id_afiliado IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[5]/span[2]",
                "Contrato",
                locatorsAfiliadosFiltros.TABLE_ROWS
        );

        // Filtro de BDUA
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsAfiliadosFiltros.BDUA_HEADER,
                locatorsAfiliadosFiltros.CAMPO_BDUA,
                executeSingleStringQuery("SELECT serial_bdua  FROM aseg_afiliados aa WHERE serial_bdua IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[6]/span[2]",
                "BDUA"
        );

        // Filtro de TIPO DOCUMENTO
        List<String> tipoDocumento = Arrays.asList(
                "Adulto sin Identificacion", "Cedula Ciudadania", "Carné Diplomático",
                "Cédula Extranjería", "Certificado de nacido vivo", "Menor sin Identificación",
                "Pasaporte", "Permiso Especial Permanencia", "Permiso por Protección Temporal",
                "Registro Civil", "Salvoconducto", "Tarjeta Identidad", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipoDocumento,
                locatorsAfiliadosFiltros.TIPO_DOCUMENTO_DROPDOWN,
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[7]/span[2]",
                "Tipo Documento"
        );

        // Filtro de Documento
        filtrosUtils.applyAndValidateUniqueTextFieldFilter(
                locatorsAfiliadosFiltros.DOCUMENTO_HEADER,
                locatorsAfiliadosFiltros.CAMPO_DOCUMENTO,
                executeSingleStringQuery("SELECT numero_documento FROM aseg_afiliados aa WHERE numero_documento IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[8]/span[2]",
                "Numero Documento",
                locatorsAfiliadosFiltros.TABLE_ROWS
        );

        // Filtro de Primer Nombre
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsAfiliadosFiltros.PRIMER_NOMBRE_HEADER,
                locatorsAfiliadosFiltros.CAMPO_PRIMER_NOMBRE,
                executeSingleStringQuery("SELECT primer_nombre FROM aseg_afiliados aa WHERE primer_nombre IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[9]/span[2]",
                "Primer Nombre"
        );

        // Filtro de Segundo Nombre
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsAfiliadosFiltros.SEGUNDO_NOMBRE_HEADER,
                locatorsAfiliadosFiltros.CAMPO_SEGUNDO_NOMBRE,
                executeSingleStringQuery("SELECT segundo_nombre FROM aseg_afiliados aa WHERE segundo_nombre IS NOT NULL  ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[10]/span[2]",
                "Segundo Nombre"
        );

        // Filtro de Primer Apellido
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsAfiliadosFiltros.PRIMER_APELLIDO_HEADER,
                locatorsAfiliadosFiltros.CAMPO_PRIMER_APELLIDO,
                executeSingleStringQuery("SELECT primer_apellido FROM aseg_afiliados aa WHERE primer_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[11]/span[2]",
                "Primer Apellido"
        );

        // Filtro de Segundo Apellido
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsAfiliadosFiltros.SEGUNDO_APELLIDO_HEADER,
                locatorsAfiliadosFiltros.CAMPO_SEGUNDO_APELLIDO,
                executeSingleStringQuery("SELECT segundo_apellido FROM aseg_afiliados aa WHERE segundo_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[12]/span[2]",
                "Segundo Apellido"
        );

        // Filtro de Genero
        List<String> genero = Arrays.asList(
                "Femenino", "Masculino", "Sin Identificar", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                genero,
                locatorsAfiliadosFiltros.GENERO_DROPDOWN,
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[13]/span[2]",
                "Genero"
        );

        //Filtro de Municipio de Afiliación
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAfiliadosFiltros.CAMPO_MUNICIPIO_AFILIACION,
                executeSingleStringQuery("SELECT barrio FROM aseg_afiliados aa WHERE barrio IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[15]/span[2]",
                "Municipio de Afiliacion"
        );

        // Filtro de Nivel Sisbén
        List<String> sisben = Arrays.asList(
                "Nivel 1", "Nivel 2", "Nivel 3", "Categoria A", "Categoria B", "Categoria C",
                "C-Solidaria", "No Aplica", "Categoria O", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                sisben,
                locatorsAfiliadosFiltros.NIVEL_SISBEN_DROPDOWN,
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[16]/span[2]",
                "Nivel Sisben"
        );

        // Filtro de Modelo Contrato
        List<String> modeloContrato = Arrays.asList(
                "CAPITA", "EVENTO", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                modeloContrato,
                locatorsAfiliadosFiltros.MODELO_CONTRATO_DROPDOWN,
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[20]/span[2]",
                "Modelo Contrato"
        );

        // Filtro de IPS Capacitacion
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAfiliadosFiltros.CAMPO_IPS_CAPITACION,
                executeSingleStringQuery("SELECT razon_social FROM cnt_prestadores WHERE mae_tipo_documento_codigo = 'NI' AND prefijo = 'NA' ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAfiliados:tablaRegistros_data\"]/tr[1]/td[21]/span[2]",
                "IPS Capacitacion"
        );
    }

    public void Portabilidad() {

        // Radicado
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsPortabilidadFiltros.RADICADO_HEADER,
                locatorsPortabilidadFiltros.RADICADO_TEXTBOX,
                executeSingleStringQuery("SELECT id FROM aseg_portabilidades ap WHERE id IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[2]/span[2]",
                "Radicado"
        );

        // Estado Portabilidad
        List<String> estadosPortabilidad = Arrays.asList(
                "EN TRAMITE", "APROBADA", "RECHAZADA", "CANCELADA POR USUARIO",
                "FINALIZADA", "PRORROGA", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estadosPortabilidad,
                locatorsPortabilidadFiltros.ESTADO_PORTABILIDAD_COMBOBOX,
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[3]/span[2]",
                "Estado portabilidad"
        );

        // Tipo Documento
        List<String> tipoDocumento = Arrays.asList(
                "Adulto sin Identificacion", "Cedula Ciudadania", "Carné Diplomático",
                "Cédula Extranjería", "Certificado de nacido vivo", "Menor sin Identificación",
                "Pasaporte", "Permiso Especial Permanencia", "Permiso por Protección Temporal",
                "Registro Civil", "Salvoconducto", "Tarjeta Identidad", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipoDocumento,
                locatorsPortabilidadFiltros.TIPO_DOCUMENTO_COMBOBOX,
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[4]/span[2]",
                "Tipo documento"
        );

        //Documento
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsPortabilidadFiltros.DOCUMENTO_HEADER,
                locatorsPortabilidadFiltros.DOCUMENTO_TEXTBOX,
                executeSingleStringQuery("SELECT numero_documento FROM aseg_afiliados aa WHERE numero_documento IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[5]/span[2]",
                "Documento"
        );

        //Nombres
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsPortabilidadFiltros.NOMBRES_HEADER,
                locatorsPortabilidadFiltros.NOMBRES_TEXTBOX,
                executeSingleStringQuery("SELECT CONCAT(primer_nombre, \" \", segundo_nombre)  FROM aseg_afiliados aa ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[6]/span[2]",
                "Nombres"
        );

        // Apellidos
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsPortabilidadFiltros.APELLIDOS_HEADER,
                locatorsPortabilidadFiltros.APELLIDOS_TEXTBOX,
                executeSingleStringQuery("SELECT CONCAT(primer_apellido, \" \", segundo_apellido)  FROM aseg_afiliados aa ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[7]/span[2]",
                "Apellidos"
        );

        // Genero
        List<String> genero = Arrays.asList(
                "Femenino", "Masculino", "Sin Identificar", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                genero,
                locatorsPortabilidadFiltros.GENERO_COMBOBOX,
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[8]/span[2]",
                "Genero"
        );

        // Municipio Portabilidad
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsPortabilidadFiltros.MUNICIPIO_PORTABILIDAD_HEADER,
                locatorsPortabilidadFiltros.MUNICIPIO_PORTABILIDAD_TEXTBOX,
                executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 3 ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[9]/span[2]",
                "Municipio Portabilidad"
        );

        // IPS Portabilidad
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsPortabilidadFiltros.IPS_PORTABILIDAD_HEADER,
                locatorsPortabilidadFiltros.IPS_PORTABILIDAD_TEXTBOX,
                executeSingleStringQuery("SELECT razon_social FROM cnt_prestadores WHERE mae_tipo_documento_codigo = 'NI' AND prefijo = 'NA' ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[10]/span[2]",
                "IPS Portabilidad"
        );

        // Tipo Portabilidad
        List<String> tipoPortabilidad = Arrays.asList(
                "Ocasional", "Temporal", "Permanente", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipoPortabilidad,
                locatorsPortabilidadFiltros.TIPO_PORTABILIDAD_COMBOBOX,
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[14]/span[2]",
                "Tipo portabilidad"
        );

        // Origen Solicitud
        List<String> origenSolicitud = Arrays.asList(
                "CORREO ELECTRONICO", "TELEFONO", "PAGINA WEB", "SOLICITUD PERSONAL", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                origenSolicitud,
                locatorsPortabilidadFiltros.ORIGEN_SOLICITUD_COMBOBOX,
                "//*[@id=\"frmPortabilidad:tablaRegistros_data\"]/tr[1]/td[15]/span[2]",
                "Origen portabilidad"
        );
    }

    public void Reportes() {
        // ID archivo
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsReportesFiltros.ID_ARCHIVO_HEADER,
                locatorsReportesFiltros.ID_ARCHIVO_TEXTBOX,
                "800",
                "//*[@id=\"frmReportes:tablaRegistros_data\"]/tr[1]/td[2]/span[2]",
                "ID archivo"
        );

        // Tipo de Archivo
        List<String> tipos = Arrays.asList(
                "Afiliados Nuevos (MS)", "Novedades de Afiliado (NS)", "Solicitud Traslado de Afiliados (S1)",
                "Portabilidad", "Digitado por Usuario", "Encuestas Afiliados", "Actualización de Datos",
                "Reporte Afiliados - Respaldo", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipos,
                locatorsReportesFiltros.TIPO_ARCHIVO_COMBOBOX,
                "//*[@id=\"frmReportes:tablaRegistros_data\"]/tr[1]/td[3]/span[2]",
                "Tipo de archivo"
        );

        // Nombre de Archivo
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsReportesFiltros.NOMBRE_ARCHIVO_HEADER,
                locatorsReportesFiltros.NOMBRE_ARCHIVO_TEXTBOX,
                "NSEPSS4012082025_806",
                "//*[@id=\"frmReportes:tablaRegistros_data\"]/tr[1]/td[4]/span[2]",
                "Nombre de Archivo"
        );

        // Estado del proceso
        List<String> estados = Arrays.asList(
                "En Proceso", "Procesado", "Rechazado"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estados,
                locatorsReportesFiltros.ESTADO_PROCESO_COMBOBOX,
                "//*[@id=\"frmReportes:tablaRegistros_data\"]/tr[1]/td[5]/span[2]",
                "Estado del proceso"
        );

        // Usuario responsable
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsReportesFiltros.USUARIO_RESPONSABLE_HEADER,
                locatorsReportesFiltros.USUARIO_RESPONSABLE_TEXTBOX,
                "dpiedrar (DAVID PIEDRAHITA RIOS)",
                "//*[@id=\"frmReportes:tablaRegistros_data\"]/tr[1]/td[11]/span[2]",
                "Usuario Responsable"
        );
    }

    public void CargasMasivas() {
        //Id carga
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsCargasMasivasFiltros.ID_CARGA_HEADER,
                locatorsCargasMasivasFiltros.ID_CARGA_TEXTBOX,
                executeSingleStringQuery("SELECT id FROM aseg_cargas ac ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCargaMasiva:tablaRegistros_data\"]/tr[1]/td[2]/span[2]",
                "Id carga"
        );

        // Tipo de archivo
        List<String> tipos = Arrays.asList(
                "Afiliados", "Novedades de afiliados", "Novedades de afiliados V2", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipos,
                locatorsCargasMasivasFiltros.TIPO_ARCHIVO_COMBOBOX,
                "//*[@id=\"frmCargaMasiva:tablaRegistros_data\"]/tr[1]/td[3]/span[2]",
                "Tipo de archivo"
        );

        // Nombre de archivo
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsCargasMasivasFiltros.NOMBRE_ARCHIVO_HEADER,
                locatorsCargasMasivasFiltros.NOMBRE_ARCHIVO_TEXTBOX,
                executeSingleStringQuery("SELECT archivo FROM aseg_cargas ac ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCargaMasiva:tablaRegistros_data\"]/tr[1]/td[4]/span[2]",
                "Nombre de archivo"
        );

        // Estado del proceso
        List<String> estados = Arrays.asList(
                "En Cola", "En Proceso",
                "Procesado", "Cancelado", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estados,
                locatorsCargasMasivasFiltros.ESTADO_PROCESO_COMBOBOX,
                "//*[@id=\"frmCargaMasiva:tablaRegistros_data\"]/tr[1]/td[5]/span[2]",
                "Estado del proceso"
        );

        // Usuario responsable
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsCargasMasivasFiltros.USUARIO_RESPONSABLE_HEADER,
                locatorsCargasMasivasFiltros.USUARIO_RESPONSABLE_TEXTBOX,
                executeSingleStringQuery("SELECT usuario_crea FROM aseg_cargas ac ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCargaMasiva:tablaRegistros_data\"]/tr[1]/td[11]/span[2]",
                "Usuario responsable"
        );
    }

    public void ValidacionMasivaAfiliados() {
        // ID carga
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsValidacionMasivaFiltros.ID_CARGA_HEADER,
                locatorsValidacionMasivaFiltros.ID_CARGA_TEXTBOX,
                executeSingleStringQuery("SELECT id FROM aseg_validacion_derechos avd ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmValidacionDerechos:tablaRegistros_data\"]/tr[1]/td[2]/span[2]",
                "ID carga"
        );

        // Nombre del archivo
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsValidacionMasivaFiltros.NOMBRE_ARCHIVO_HEADER,
                locatorsValidacionMasivaFiltros.NOMBRE_ARCHIVO_TEXTBOX,
                executeSingleStringQuery("SELECT archivo FROM aseg_validacion_derechos avd ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmValidacionDerechos:tablaRegistros_data\"]/tr/td[3]/span[2]",
                "Nombre del archivo"
        );

        // Estado del proceso
        List<String> estados = Arrays.asList(
                "En Proceso", "Finalizado", "Cancelado", "Rechazado", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estados,
                locatorsValidacionMasivaFiltros.ESTADO_PROCESO_COMBOBOX,
                "//*[@id=\"frmValidacionDerechos:tablaRegistros_data\"]/tr[1]/td[4]/span[2]",
                "Estado del proceso"
        );

        // Responsable del proceso
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsValidacionMasivaFiltros.RESPONSABLE_PROCESO_HEADER,
                locatorsValidacionMasivaFiltros.RESPONSABLE_PROCESO_TEXTBOX,
                executeSingleStringQuery("SELECT usuario_crea FROM aseg_validacion_derechos avd ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmValidacionDerechos:tablaRegistros_data\"]/tr[1]/td[9]/span[2]",
                "Responsable del proceso"
        );
    }

    public void CertificadoAseguramiento() {
        // Codigo
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsCertificadoAseguramiento.CODIGO_HEADER,
                locatorsCertificadoAseguramiento.CODIGO_TEXTBOX,
                "3788023",
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr/td[2]/span[2]",
                "Codigo"
        );

        // Contrato afiliado
        filtrosUtils.applyAndValidateJustTextField(
                locatorsCertificadoAseguramiento.CONTRATO_AFILIADO_TEXTBOX,
                "050011800135730",
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[3]/span[2]",
                "Contrato afiliado"
        );

        // Tipo Documento
        List<String> tipoDocumento = Arrays.asList(
                "Adulto sin Identificacion", "Cedula Ciudadania", "Carné Diplomático",
                "Cédula Extranjería", "Certificado de nacido vivo", "Menor sin Identificación",
                "Pasaporte", "Permiso Especial Permanencia", "Permiso por Protección Temporal",
                "Registro Civil", "Salvoconducto", "Tarjeta Identidad", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipoDocumento,
                locatorsCertificadoAseguramiento.TIPO_DOCUMENTO_COMBOBOX,
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[4]/span[2]",
                "Tipo documento"
        );

        // Numero documento
        filtrosUtils.applyAndValidateJustTextField(
                locatorsCertificadoAseguramiento.NUMERO_DOCUMENTO_TEXTBOX,
                executeSingleStringQuery("SELECT numero_documento FROM aseg_afiliados aa WHERE numero_documento IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[5]/span[2]",
                "Numero documento"
        );

        // Primer apellido
        filtrosUtils.applyAndValidateJustTextField(
                locatorsCertificadoAseguramiento.PRIMER_APELLIDO_TEXTBOX,
                executeSingleStringQuery("SELECT primer_apellido FROM aseg_afiliados aa WHERE primer_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[6]/span[2]",
                "Primer apellido"
        );

        // Filtro de Segundo Apellido
        filtrosUtils.applyAndValidateJustTextField(
                locatorsCertificadoAseguramiento.SEGUNDO_APELLIDO_TEXTBOX,
                executeSingleStringQuery("SELECT segundo_apellido FROM aseg_afiliados aa WHERE segundo_apellido IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[7]/span[2]",
                "Segundo Apellido"
        );

        // Filtro de Primer Nombre
        filtrosUtils.applyAndValidateJustTextField(
                locatorsCertificadoAseguramiento.PRIMER_NOMBRE_TEXTBOX,
                executeSingleStringQuery("SELECT primer_nombre FROM aseg_afiliados aa WHERE primer_nombre IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[8]/span[2]",
                "Primer Nombre"
        );

        // Filtro de Segundo Nombre
        filtrosUtils.applyAndValidateJustTextField(
                locatorsCertificadoAseguramiento.SEGUNDO_NOMBRE_TEXTBOX,
                executeSingleStringQuery("SELECT segundo_nombre FROM aseg_afiliados aa WHERE segundo_nombre IS NOT NULL  ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[9]/span[2]",
                "Segundo Nombre"
        );

        // Tipo
        List<String> tipo = Arrays.asList(
                "Certificado de Afiliación", "Certificado de Portabilidad", "Certificado Fiscalia", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                tipo,
                locatorsCertificadoAseguramiento.TIPO_COMBOBOX,
                "//*[@id=\"frmCertificados:tablaRegistros_data\"]/tr[1]/td[14]/span[2]",
                "Tipo"
        );
    }

    public void Anexo1() {
        // Radicado
        filtrosUtils.applyAndValidateMultipleTextFieldFilter(
                locatorsAnexo1.RADICADO_HEADER,
                locatorsAnexo1.RADICADO_TEXTBOX,
                executeSingleStringQuery("SELECT id FROM aseg_anexos1 aa ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAnexo1:tablaRegistros_data\"]/tr[1]/td[2]/span[2]",
                "Radicado"
        );

        // Primer Apellido
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAnexo1.PRIMER_APELLIDO_TEXTBOX,
                executeSingleStringQuery("SELECT apellido1_nuevo FROM aseg_anexos1 aa ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAnexo1:tablaRegistros_data\"]/tr[1]/td[5]/span[2]",
                "Primer Apellido"
        );

        // Segundo Apellido
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAnexo1.SEGUNDO_APELLIDO_TEXTBOX,
                executeSingleStringQuery("SELECT apellido2_nuevo FROM aseg_anexos1 aa WHERE apellido2_nuevo IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAnexo1:tablaRegistros_data\"]/tr[1]/td[6]/span[2]",
                "Segundo Apellido"
        );

        // Primer nombre
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAnexo1.PRIMER_NOMBRE_TEXTBOX,
                executeSingleStringQuery("SELECT nombre1_nuevo FROM aseg_anexos1 aa WHERE nombre1_nuevo IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAnexo1:tablaRegistros_data\"]/tr[1]/td[7]/span[2]",
                "Primer Nombre"
        );

        // Segundo Nombre
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAnexo1.SEGUNDO_NOMBRE_TEXTBOX,
                executeSingleStringQuery("SELECT nombre2_nuevo FROM aseg_anexos1 aa WHERE nombre2_nuevo IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmAnexo1:tablaRegistros_data\"]/tr[1]/td[8]/span[2]",
                "Segundo Nombre"
        );

        // Estado Actualizacion
        List<String> estado = Arrays.asList(
                "Pendiente", "Gestionado", "Rechazado", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estado,
                locatorsAnexo1.ESTADO_ACTUALIZACION_COMBOBOX,
                "//*[@id=\"frmAnexo1:tablaRegistros_data\"]/tr[1]/td[9]/span[2]",
                "Estado Actualizacion"
        );
    }


}