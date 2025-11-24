package Locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Pattern;

public class aseguramiento {
    public static class AfiliadosLocatorsFiltros {

        // --- Localizadores ---
        public final Locator ESTADO_AFILIACION_DROPDOWN;
        public final Locator REGIMEN_AFILIACION_DROPDOWN;
        public final Locator TIPO_DOCUMENTO_DROPDOWN;
        public final Locator GENERO_DROPDOWN;
        public final Locator NIVEL_SISBEN_DROPDOWN;
        public final Locator RANGO_COTIZACION_DROPDOWN;
        public final Locator MODELO_CONTRATO_DROPDOWN;
        public final Locator CAMPO_ID_AFILIADO;
        public final Locator CAMPO_CONTRATO;
        public final Locator CAMPO_BDUA;
        public final Locator CAMPO_DOCUMENTO;
        public final Locator CAMPO_PRIMER_NOMBRE;
        public final Locator CAMPO_SEGUNDO_NOMBRE;
        public final Locator CAMPO_PRIMER_APELLIDO;
        public final Locator CAMPO_SEGUNDO_APELLIDO;
        public final Locator CAMPO_MUNICIPIO_AFILIACION;
        public final Locator CAMPO_IPS_CAPITACION;
        public final Locator ID_AFILIADO_HEADER;
        public final Locator CONTRATO_HEADER;
        public final Locator BDUA_HEADER;
        public final Locator DOCUMENTO_HEADER;
        public final Locator PRIMER_NOMBRE_HEADER;
        public final Locator SEGUNDO_NOMBRE_HEADER;
        public final Locator PRIMER_APELLIDO_HEADER;
        public final Locator SEGUNDO_APELLIDO_HEADER;
        public final Locator TABLE_ROWS;

        // Constructor para inicializar la página y los localizadores
        public AfiliadosLocatorsFiltros(Page page) {

            // --- Inicialización de los localizadores dentro del constructor ---
            this.ESTADO_AFILIACION_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt51_label\"]");
            this.REGIMEN_AFILIACION_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt56_label\"]");
            this.CAMPO_ID_AFILIADO = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt61\"]");
            this.ID_AFILIADO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Id Afiliado: activate to sort"));
            this.CAMPO_CONTRATO = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt64\"]");
            this.CONTRATO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Contrato: activate to sort"));
            this.CAMPO_BDUA = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt67\"]");
            this.BDUA_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("BDUA: activate to sort column"));
            this.TIPO_DOCUMENTO_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt70_label\"]");
            this.CAMPO_DOCUMENTO = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt75\"]");
            this.DOCUMENTO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Documento: activate to sort"));
            this.CAMPO_PRIMER_NOMBRE = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt78\"]");
            this.PRIMER_NOMBRE_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Primer Nombre: activate to"));
            this.CAMPO_SEGUNDO_NOMBRE = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt81\"]");
            this.SEGUNDO_NOMBRE_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Segundo Nombre: activate to"));
            this.CAMPO_PRIMER_APELLIDO = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt84\"]");
            this.PRIMER_APELLIDO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Primer Apellido: activate to"));
            this.CAMPO_SEGUNDO_APELLIDO = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt87\"]");
            this.SEGUNDO_APELLIDO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Segundo Apellido: activate to"));
            this.GENERO_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt90_label\"]");
            this.CAMPO_MUNICIPIO_AFILIACION = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt97\"]");
            this.NIVEL_SISBEN_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt100_label\"]");
            this.RANGO_COTIZACION_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt105_label\"]");
            this.MODELO_CONTRATO_DROPDOWN = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt114_label\"]");
            this.CAMPO_IPS_CAPITACION = page.locator("[id=\"frmAfiliados:tablaRegistros:j_idt119\"]");
            this.TABLE_ROWS = page.locator("#frmAfiliados\\:tablaRegistros_data tr");
        }
    }

    public static class AfiliadosLocatorsCrear {

        // --- Localizadores ---
        public final Locator BOTON_NUEVO;
        public final Locator CREAR_DIALOG;
        
        public final Locator TIPO_DOCUMENTO_COMBOBOX;
        public final Locator NUMERO_DOCUMENTO_TEXTBOX;
        public final Locator FECHA_EXPEDICION_DOCUMENTO_TEXTBOX;
        public final Locator PRIMER_APELLIDO_TEXTBOX;
        public final Locator SEGUNDO_APELLIDO_TEXTBOX;
        public final Locator PRIMER_NOMBRE_TEXTBOX;
        public final Locator SEGUNDO_NOMBRE_TEXTBOX;
        public final Locator FECHA_NACIMIENTO_TEXTBOX;
        public final Locator PAIS_NACIMIENTO_COMBOBOX;
        public final Locator LUGAR_NACIMIENTO_COMBOBOX;
        public final Locator PAIS_NACIONALIDAD_COMBOBOX;
        public final Locator GENERO_COMBOBOX;
        public final Locator GENERO_IDENTIFICACION_COMBOBOX;
        public final Locator ESTADO_CIVIL_COMBOBOX;
        public final Locator TIPO_AFILIADO_COMBOBOX;
        public final Locator PARENTESCO_CON_CF_COMBOBOX;
        public final Locator ORIGEN_AFILIADO_COMBOBOX;
        
        public final Locator TIPO_DOCUMENTO_CF_COMBOBOX;
        public final Locator NUMERO_DOCUMENTO_CF_TEXTBOX;
        public final Locator NOMBRES_CF_TEXTBOX;
        public final Locator APELLIDOS_CF_TEXTBOX;
        
        public final Locator REGISTRO_BDUA_BUTTON;
        public final Locator SERIAL_TEXTBOX_BDUA;
        public final Locator TIPO_DOCUMENTO_BDUA_COMBOBOX;
        public final Locator NUMERO_DOCUMENTO_BDUA_TEXTBOX;
        public final Locator PRIMER_APELLIDO_BDUA_TEXTBOX;
        public final Locator SEGUNDO_APELLIDO_BDUA_TEXTBOX;
        public final Locator PRIMER_NOMBRE_BDUA_TEXTBOX;
        public final Locator SEGUNDO_NOMBRE_BDUA_TEXTBOX;
        public final Locator FECHA_NACIMIENTO_BDUA_TEXTBOX;
        public final Locator EPS_TEXTBOX;
        public final Locator EPS_OPCION;
        
        public final Locator FECHA_AFILIACION_SGSSS_TEXTBOX;
        public final Locator FECHA_AFILIACION_EPSS_TEXTBOX;
        public final Locator MUNICIPIO_AFILIACION_TEXTBOX;
        public final Locator DIRECCION_BUTTON;
        public final Locator TIPO_VIA_COMBOBOX;
        public final Locator NUMERO_VIA_TEXTBOX;
        public final Locator COMPLEMENTO_COMBOBOX;
        public final Locator CUADRANTE_COMBOBOX;
        public final Locator NUMERO_VIA_GENERADORA_TEXTBOX;
        public final Locator COMPLEMENTO_2_COMBOBOX;
        public final Locator CUADRANTE_2_COMBOBOX;
        public final Locator NUMERO_VIA_GENERADORA_2_TEXTBOX;
        public final Locator DESCRIPCION_DIRECCION_TEXTBOX;
        public final Locator ACTUALIZAR_UBICACION_BUTTON;
        public final Locator ACTUALIZAR_DIRECCION_BUTTON;
        public final Locator BARRIO_BUTTON;
        public final Locator BARRIO_TEXTBOX;
        public final Locator BARRIO_COMBOBOX;
        public final Locator ACTUALIZAR_BARRIO_BUTTON;
        public final Locator ZONA_COMBOBOX;
        public final Locator CORREO_ELECTRONICO_TEXTBOX;
        public final Locator AGREGAR_CONTACTO_BUTTON;
        public final Locator TIPO_CONTACTO_COMBOBOX;
        public final Locator NUMERO_CONTACTO_TEXTBOX;
        public final Locator OBSERVACION_CONTACTO_TEXTBOX;
        public final Locator GUARDAR_CONTACTO_BUTTON;
        public final Locator AUTORIZO_SMS_BUTTON;
        public final Locator AUTORIZO_CORREO_BUTTON;
        
        public final Locator IPS_ATENCION_PRIMARIA_COMBOBOX;
        public final Locator IPS_ATENCION_PRIMARIA_SELECCION_BUTTON;
        
        public final Locator GRUPO_POBLACIONAL_COMBOBOX;
        public final Locator GRUPO_ETNICO_COMBOBOX;
        public final Locator COMUNIDAD_ETNICA_COMBOBOX;
        public final Locator GRUPO_SISBEN_COMBOBOX;
        public final Locator SUBGRUPO_SISBEN_COMBOBOX;
        public final Locator VICTIMA_NO_BUTTON;
        public final Locator METODOLOGIA_GRUPO_POBLACIONAL_COMBOBOX;
        public final Locator NIVEL_COMBOBOX;
        
        public final Locator CAUSA_NOVEDAD_COMBOBOX;
        public final Locator GUARDAR_BUTTON;


        // Constructor para inicializar la página y los localizadores
        public AfiliadosLocatorsCrear(Page page) {

            // --- Inicialización de los localizadores dentro del constructor ---
            this.BOTON_NUEVO = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Nuevo"));
            this.CREAR_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear"));
            
            this.TIPO_DOCUMENTO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento*"));
            this.NUMERO_DOCUMENTO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Número Documento*"));
            this.FECHA_EXPEDICION_DOCUMENTO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha Expedición Documento"));
            this.PRIMER_APELLIDO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Primer Apellido*"));
            this.SEGUNDO_APELLIDO_TEXTBOX = page.getByRole(AriaRole.REGION, new Page.GetByRoleOptions().setName("Datos Personales Toggle Panel")).getByLabel("Segundo Apellido");
            this.PRIMER_NOMBRE_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Primer Nombre*"));
            this.SEGUNDO_NOMBRE_TEXTBOX = page.getByRole(AriaRole.REGION, new Page.GetByRoleOptions().setName("Datos Personales Toggle Panel")).getByLabel("Segundo Nombre");
            this.FECHA_NACIMIENTO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha Nacimiento*"));
            this.PAIS_NACIMIENTO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("País de Nacimiento*"));
            this.LUGAR_NACIMIENTO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Lugar de Nacimiento"));
            this.PAIS_NACIONALIDAD_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("País Nacionalidad*"));
            this.GENERO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Género*"));
            this.GENERO_IDENTIFICACION_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Género Identificación*"));
            this.ESTADO_CIVIL_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Estado Civil*"));
            this.TIPO_AFILIADO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Afiliado*"));
            this.PARENTESCO_CON_CF_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Parentesco con el CF"));
            this.ORIGEN_AFILIADO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Origen Afiliado*"));

            this.TIPO_DOCUMENTO_CF_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento CF"));
            this.NUMERO_DOCUMENTO_CF_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Número Documento CF"));
            this.NOMBRES_CF_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres"));
            this.APELLIDOS_CF_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Apellidos"));

            this.REGISTRO_BDUA_BUTTON = page.getByLabel("Crear", new Page.GetByLabelOptions().setExact(true)).getByLabel("Registrado en BDUA").getByText("Si", new Locator.GetByTextOptions().setExact(true));
            this.SERIAL_TEXTBOX_BDUA = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Serial"));
            this.TIPO_DOCUMENTO_BDUA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento").setExact(true));
            this.NUMERO_DOCUMENTO_BDUA_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Número Documento").setExact(true));
            this.PRIMER_APELLIDO_BDUA_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Primer Apellido").setExact(true));
            this.SEGUNDO_APELLIDO_BDUA_TEXTBOX = page.getByRole(AriaRole.REGION, new Page.GetByRoleOptions().setName("Registrado en BDUA Toggle")).getByLabel("Segundo Apellido");
            this.PRIMER_NOMBRE_BDUA_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Primer Nombre").setExact(true));
            this.SEGUNDO_NOMBRE_BDUA_TEXTBOX = page.getByRole(AriaRole.REGION, new Page.GetByRoleOptions().setName("Registrado en BDUA Toggle")).getByLabel("Segundo Nombre");
            this.FECHA_NACIMIENTO_BDUA_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha de Nacimiento"));
            this.EPS_TEXTBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("EPS"));
            this.EPS_OPCION = page.locator("//*[@id=\"frmCrear:epsBDUA_item_0\"]");

            this.FECHA_AFILIACION_SGSSS_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha Afiliacion SGSSS *"));
            this.FECHA_AFILIACION_EPSS_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha Afiliación EPSS*"));
            this.MUNICIPIO_AFILIACION_TEXTBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio de Afiliación"));
            this.DIRECCION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Dirección").setExact(true));
            this.TIPO_VIA_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt858_label\"]");
            this.NUMERO_VIA_TEXTBOX = page.locator("[id=\"frmDireccion:numeroDirecion\"]");
            this.COMPLEMENTO_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt868_label\"]");
            this.CUADRANTE_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt899_label\"]");
            this.NUMERO_VIA_GENERADORA_TEXTBOX = page.locator("[id=\"frmDireccion:placa\"]");
            this.COMPLEMENTO_2_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt907_label\"]");
            this.CUADRANTE_2_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt938_label\"]");
            this.NUMERO_VIA_GENERADORA_2_TEXTBOX = page.locator("[id=\"frmDireccion:placa2\"]");
            this.DESCRIPCION_DIRECCION_TEXTBOX = page.locator("[id=\"frmDireccion:j_idt947\"]");
            this.ACTUALIZAR_UBICACION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Actualizar Ubicación"));
            this.ACTUALIZAR_DIRECCION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Actualizar").setExact(true));
            this.BARRIO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Barrio"));
            this.BARRIO_TEXTBOX = page.locator("[id=\"frmBarrio:textBarrio\"]");
            this.BARRIO_COMBOBOX = page.locator("[id=\"frmBarrio:selectBarrio_label\"]");
            this.ACTUALIZAR_BARRIO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Actualizar"));
            this.ZONA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Zona*"));
            this.CORREO_ELECTRONICO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Correo Electrónico"));
            this.AGREGAR_CONTACTO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Contacto"));
            this.TIPO_CONTACTO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo*"));
            this.NUMERO_CONTACTO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Número de Contacto*"));
            this.OBSERVACION_CONTACTO_TEXTBOX = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear Contacto")).getByLabel("Observación");
            this.GUARDAR_CONTACTO_BUTTON = page.getByLabel("Crear Contacto").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Guardar"));
            this.AUTORIZO_SMS_BUTTON = page.locator("[id=\"frmCrear:autorizoSMS\"]").getByText("No");
            this.AUTORIZO_CORREO_BUTTON = page.locator("[id=\"frmCrear:autorizoEmail\"]").getByText("No");

            this.IPS_ATENCION_PRIMARIA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("IPS Atención Primaria*"));
            this.IPS_ATENCION_PRIMARIA_SELECCION_BUTTON = page.locator("#frmCrear\\:sedeIpsPrimaria_1");
            
            this.GRUPO_POBLACIONAL_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Grupo Poblacional*"));
            this.GRUPO_ETNICO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Grupo Etnico*"));
            this.COMUNIDAD_ETNICA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Comunidad Etnica"));
            this.VICTIMA_NO_BUTTON = page.locator("[id=\"frmCrear:victima\"]").getByText("No");
            this.GRUPO_SISBEN_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Grupo SISBEN").setExact(true));
            this.SUBGRUPO_SISBEN_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Sub-Grupo SISBEN"));
            this.METODOLOGIA_GRUPO_POBLACIONAL_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Metodología Grupo Poblacional"));
            this.NIVEL_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Nivel*"));
            
            this.CAUSA_NOVEDAD_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Causa Novedad*"));
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }

    public static class AfiliadosLocatorsAcciones {

        // Localizadores
        public final Locator VER_BUTTON;
        public final Locator VER_VENTANA;
        public final Locator VER_CERRAR;

        public final Locator EDITAR_BUTTON;
        public final Locator EDITAR_VENTANA;
        public final Locator REGIMEN_COMBOBOX;
        public final Locator TIPO_AFILIADO_COMBOBOX;
        public final Locator FECHA_MOVILIDAD_COMBOBOX;
        public final Locator CATEGORIA_REGIMEN_COMBOBOX;
        public final Locator ACTIVIDAD_ECONOMICA_COMBOBOX;
        public final Locator TIPO_DOCUMENTO_APORTANTE_COMBOBOX;
        public final Locator NUMERO_DOCUMENTO_APORTANTE_TEXTBOX;
        public final Locator ARL_COMBOBOX;
        public final Locator AFP_COMBOBOX;
        public final Locator CCF_COMBOBOX;
        public final Locator MUNICIPIO_AFILIACION_TEXTBOX;
        public final Locator MUNICIPIO_RESIDENCIA_TEXTBOX;
        public final Locator IPS_PRIMARIA_COMBOBOX;
        public final Locator IPS_PRIMARIA_OPCION;
        public final Locator MODIFICAR_BUTTON;

        public final Locator HISTORICO_REGISTRO_NOVEDADES_BUTTON;
        public final Locator HISTORICO_REGISTRO_NOVEDADES_VENTANA;
        public final Locator HISTORICO_REGISTRO_NOVEDADES_CERRAR;

        public final Locator ADJUNTOS_BUTTON;
        public final Locator ADJUNTOS_VENTANA;
        public final Locator ADJUNTOS_CERRAR;

        public final Locator BORRAR_BUTTON;
        public final Locator BORRAR_VENTANA;
        public final Locator BORRAR_CONFIRMACION_BUTTON;

        public final Locator REPORTES_BUTTON;
        public final Locator REPORTES_VENTANA;
        public final Locator REPORTES_CERRAR;

        public final Locator CERTIFICADO_CONTACTOS_BUTTON;
        public final Locator CERTIFICADO_COTACTOS_VENTANA;
        public final Locator CERTIFICADO_CONTACTOS_CERRAR;

        public AfiliadosLocatorsAcciones(Page page) {
            this.VER_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt42\"]");
            this.VER_VENTANA = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Ver"));
            this.VER_CERRAR = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));

            this.EDITAR_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt43\"]");
            this.EDITAR_VENTANA = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Editar"));
            this.REGIMEN_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Régimen*"));
            this.TIPO_AFILIADO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Afiliado*"));
            this.FECHA_MOVILIDAD_COMBOBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha de Movilidad"));
            this.CATEGORIA_REGIMEN_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Categoría Régimen"));
            this.ACTIVIDAD_ECONOMICA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Actividad Económica"));
            this.TIPO_DOCUMENTO_APORTANTE_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento Aportante"));
            this.NUMERO_DOCUMENTO_APORTANTE_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Número Documento Aportante"));
            this.ARL_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("ARL"));
            this.AFP_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("AFP"));
            this.CCF_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("CCF"));
            this.MUNICIPIO_AFILIACION_TEXTBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio Afiliación"));
            this.MUNICIPIO_RESIDENCIA_TEXTBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio Residencia"));
            this.IPS_PRIMARIA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Sede IPS Primaria a cambiar"));
            this.IPS_PRIMARIA_OPCION = page.locator("//*[@id=\"frmEditar:sedeIpsPrimaria_1\"]");
            this.MODIFICAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modificar"));

            this.HISTORICO_REGISTRO_NOVEDADES_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt44\"]");
            this.HISTORICO_REGISTRO_NOVEDADES_VENTANA = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Historial de Novedades"));
            this.HISTORICO_REGISTRO_NOVEDADES_CERRAR = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close"));

            this.ADJUNTOS_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt45\"]");
            this.ADJUNTOS_VENTANA = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Adjuntos"));
            this.ADJUNTOS_CERRAR = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close"));

            this.BORRAR_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt46\"]");
            this.BORRAR_VENTANA = page.getByRole(AriaRole.ALERTDIALOG, new Page.GetByRoleOptions().setName("Confirmación"));
            this.BORRAR_CONFIRMACION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si").setExact(true));

            this.REPORTES_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt47\"]");
            this.REPORTES_VENTANA = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Reportes"));
            this.REPORTES_CERRAR = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));

            this.CERTIFICADO_CONTACTOS_BUTTON = page.locator("[id=\"frmAfiliados:tablaRegistros:0:j_idt49\"]");
            this.CERTIFICADO_COTACTOS_VENTANA =  page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Certificado de Contactos"));
            this.CERTIFICADO_CONTACTOS_CERRAR = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancelar"));

        }
    }

    public static class PortabilidadLocatorsFiltros {

        //  Localizadores
        public final Locator RADICADO_HEADER;
        public final Locator RADICADO_TEXTBOX;
        public final Locator ESTADO_PORTABILIDAD_COMBOBOX;
        public final Locator TIPO_DOCUMENTO_COMBOBOX;
        public final Locator DOCUMENTO_HEADER;
        public final Locator DOCUMENTO_TEXTBOX;
        public final Locator NOMBRES_HEADER;
        public final Locator NOMBRES_TEXTBOX;
        public final Locator APELLIDOS_HEADER;
        public final Locator APELLIDOS_TEXTBOX;
        public final Locator GENERO_COMBOBOX;
        public final Locator MUNICIPIO_PORTABILIDAD_HEADER;
        public final Locator MUNICIPIO_PORTABILIDAD_TEXTBOX;
        public final Locator IPS_PORTABILIDAD_HEADER;
        public final Locator IPS_PORTABILIDAD_TEXTBOX;
        public final Locator TIPO_PORTABILIDAD_COMBOBOX;
        public final Locator ORIGEN_SOLICITUD_COMBOBOX;

        public PortabilidadLocatorsFiltros(Page page) {
            this.RADICADO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Radicado: activate to sort"));
            this.RADICADO_TEXTBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt48\"]");
            this.ESTADO_PORTABILIDAD_COMBOBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt51_label\"]");
            this.TIPO_DOCUMENTO_COMBOBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt56_label\"]");
            this.DOCUMENTO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Documento: activate to sort")).locator("span").nth(1);
            this.DOCUMENTO_TEXTBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt61\"]");
            this.NOMBRES_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Nombres: activate to sort"));
            this.NOMBRES_TEXTBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt64\"]");
            this.APELLIDOS_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Apellidos: activate to sort"));
            this.APELLIDOS_TEXTBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt67\"]");
            this.GENERO_COMBOBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt70_label\"]");
            this.MUNICIPIO_PORTABILIDAD_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Municipio Portabilidad:"));
            this.MUNICIPIO_PORTABILIDAD_TEXTBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt75\"]");
            this.IPS_PORTABILIDAD_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("IPS Portabilidad: activate to"));
            this.IPS_PORTABILIDAD_TEXTBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt78\"]");
            this.TIPO_PORTABILIDAD_COMBOBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt87_label\"]");
            this.ORIGEN_SOLICITUD_COMBOBOX = page.locator("[id=\"frmPortabilidad:tablaRegistros:j_idt92_label\"]");
        }
    }

    public static class PortabilidadLocatorsCrear {

        //Localizadores
        public final Locator CREAR_PORTABILIDAD_BUTTON;
        public final Locator VENTANA_CREAR_DIALOG;
        public final Locator AFILIADO_BUTTON;
        public final Locator CONSULTAR_AFILIADO_DIALOG;
        public final Locator NUMERO_DOCUMENTO_TEXTBOX;
        public final Locator SELECCION_AFILIADO_BUTTON;

        public final Locator MOTIVO_PORTABILIDAD_COMBOBOX;
        public final Locator PERIODO_INCIAL_TEXTBOX;
        public final Locator PERIODO_FINAL_TEXTBOX;
        public final Locator ORIGEN_COMBOBOX;
        public final Locator MUNICIPIO_PORTABILIDAD_TEXTBOX;
        public final Locator DIRECCION_BUTTON;
        public final Locator TIPO_VIA_COMBOBOX;
        public final Locator NUMERO_VIA_TEXTBOX;
        public final Locator COMPLEMENTO_COMBOBOX;
        public final Locator CUADRANTE_COMBOBOX;
        public final Locator NUMERO_VIA_GENERADORA_TEXTBOX;
        public final Locator COMPLEMENTO_2_COMBOBOX;
        public final Locator CUADRANTE_2_COMBOBOX;
        public final Locator NUMERO_VIA_GENERADORA_2_TEXTBOX;
        public final Locator DESCRIPCION_DIRECCION_TEXTBOX;
        public final Locator ACTUALIZAR_DIRECCION_BUTTON;
        public final Locator TELEFONO_TEXTBOX;
        public final Locator CELULAR_TEXTBOX;
        public final Locator CORREO_ELECTRONICO_TEXTBOX;
        public final Locator OBSERVACION_TEXTBOX;

        public final Locator IPS_ASIGNADA_COMBOBOX;
        public final Locator IPS_ASIGNADA_OPCION_BUTTON;
        public final Locator ESTADO_PORTABILIDAD;
        public final Locator OBSERVACION_ASEGURAMIENTO_TEXTBOX;
        public final Locator GUARDAR_PORTABILIDAD_BUTTON;

        public PortabilidadLocatorsCrear(Page page) {
            this.CREAR_PORTABILIDAD_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear"));
            this.VENTANA_CREAR_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear"));
            this.AFILIADO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Afiliado").setExact(true));
            this.CONSULTAR_AFILIADO_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Consultar Afiliados"));
            this.NUMERO_DOCUMENTO_TEXTBOX = page.locator("[id=\"frmAfiliadoBusqueda:tablaRegistrosAfiliados:j_idt343\"]");
            this.SELECCION_AFILIADO_BUTTON = page.locator("//*[@id=\"frmAfiliadoBusqueda:tablaRegistrosAfiliados_data\"]/tr[1]");

            this.MOTIVO_PORTABILIDAD_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Motivo Portabilidad"));
            this.PERIODO_INCIAL_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Periodo Inicial*"));
            this.PERIODO_FINAL_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Periodo Final*"));
            this.ORIGEN_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Origen*"));
            this.MUNICIPIO_PORTABILIDAD_TEXTBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio Portabilidad*"));
            this.DIRECCION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Dirección"));
            this.TIPO_VIA_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt301_label\"]");
            this.NUMERO_VIA_TEXTBOX = page.locator("[id=\"frmDireccion:j_idt304\"]");
            this.COMPLEMENTO_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt305_label\"]");
            this.CUADRANTE_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt308_label\"]");
            this.NUMERO_VIA_GENERADORA_TEXTBOX = page.locator("[id=\"frmDireccion:j_idt312\"]");
            this.COMPLEMENTO_2_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt313_label\"]");
            this.CUADRANTE_2_COMBOBOX = page.locator("[id=\"frmDireccion:j_idt316_label\"]");
            this.NUMERO_VIA_GENERADORA_2_TEXTBOX = page.locator("[id=\"frmDireccion:j_idt320\"]");
            this.DESCRIPCION_DIRECCION_TEXTBOX = page.locator("[id=\"frmDireccion:j_idt322\"]");
            this.ACTUALIZAR_DIRECCION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Actualizar"));
            this.TELEFONO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Teléfono"));
            this.CELULAR_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Celular"));
            this.CORREO_ELECTRONICO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Correo Electrónico*"));
            this.OBSERVACION_TEXTBOX = page.locator("[id=\"frmCrear:j_idt210\"]");

            this.IPS_ASIGNADA_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Sede IPS Asignada*"));
            this.IPS_ASIGNADA_OPCION_BUTTON = page.locator("//*[@id=\"frmCrear:sedeIpsPrimaria_1\"]");
            this.ESTADO_PORTABILIDAD = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Estado Portabilidad*"));
            this.OBSERVACION_ASEGURAMIENTO_TEXTBOX = page.locator("[id=\"frmCrear:j_idt219\"]");
            this.GUARDAR_PORTABILIDAD_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }

    public static class PortabilidadLocatorsAcciones {

        // Localizadores
        public final Locator VER_PORTABILIDAD_BUTTON;
        public final Locator VER_PORTABILIDAD_DIALOG;
        public final Locator CERRAR_VER_PORTABILIDAD_BUTTON;

        public final Locator EDITAR_PORTABILIDAD_BUTTON;
        public final Locator EDITAR_PORTABILIDAD_DIALOG;
        public final Locator ESTADO_PORTABILIDAD_COMBOBOX;
        public final Locator CONFIRMAR_EDITAR_PORTABILIDAD_BUTTON;

        public final Locator BORRAR_PORTABILIDAD_BUTTON;
        public final Locator BORRAR_PORTABILIDAD_DIALOG;
        public final Locator CONFIRMAR_BORRAR_BUTTON;

        public final Locator GENERAR_FORMULARIO_PORTABILIDAD_BUTTON;

        public PortabilidadLocatorsAcciones(Page page) {
            this.VER_PORTABILIDAD_BUTTON = page.locator("[id=\"frmPortabilidad:tablaRegistros:0:j_idt43\"]");
            this.VER_PORTABILIDAD_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Ver"));
            this.CERRAR_VER_PORTABILIDAD_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancelar"));

            this.EDITAR_PORTABILIDAD_BUTTON = page.locator("[id=\"frmPortabilidad:tablaRegistros:0:j_idt44\"]");
            this.EDITAR_PORTABILIDAD_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Editar"));
            this.ESTADO_PORTABILIDAD_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Estado Portabilidad*"));
            this.CONFIRMAR_EDITAR_PORTABILIDAD_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modificar"));

            this.BORRAR_PORTABILIDAD_BUTTON = page.locator("[id=\"frmPortabilidad:tablaRegistros:0:j_idt45\"]");
            this.BORRAR_PORTABILIDAD_DIALOG = page.getByRole(AriaRole.ALERTDIALOG, new Page.GetByRoleOptions().setName("Confirmación"));
            this.CONFIRMAR_BORRAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si").setExact(true));

            this.GENERAR_FORMULARIO_PORTABILIDAD_BUTTON = page.locator("[id=\"frmPortabilidad:tablaRegistros:0:j_idt46\"]");
        }
    }

    public static class ConsultarAfiliadoLocatorsBusqueda {

        // Localizadores
        public final Locator DOCUMENTO_TEXTBOX;
        public final Locator BUSCAR_BUTTON;
        public final Locator VER_BUSCAR_AFILIADO_DIALOG;
        public final Locator CERRAR_BUTTON;

        public ConsultarAfiliadoLocatorsBusqueda(Page page) {
            this.DOCUMENTO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Documento"));
            this.BUSCAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Buscar"));
            this.VER_BUSCAR_AFILIADO_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Ver"));
            this.CERRAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));
        }
    }
    
    public static class ReportesLocatorsFiltros {
        
        // Localizadores
        public final Locator ID_ARCHIVO_TEXTBOX;
        public final Locator ID_ARCHIVO_HEADER;
        public final Locator TIPO_ARCHIVO_COMBOBOX;
        public final Locator NOMBRE_ARCHIVO_TEXTBOX;
        public final Locator NOMBRE_ARCHIVO_HEADER;
        public final Locator ESTADO_PROCESO_COMBOBOX;
        public final Locator USUARIO_RESPONSABLE_TEXTBOX;
        public final Locator USUARIO_RESPONSABLE_HEADER;

        public ReportesLocatorsFiltros(Page page) {
            this.ID_ARCHIVO_TEXTBOX = page.locator("[id=\"frmReportes:tablaRegistros:j_idt43\"]");
            this.ID_ARCHIVO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Id Archivo: activate to sort"));
            this.TIPO_ARCHIVO_COMBOBOX = page.locator("[id=\"frmReportes:tablaRegistros:j_idt46_label\"]");
            this.NOMBRE_ARCHIVO_TEXTBOX = page.locator("[id=\"frmReportes:tablaRegistros:j_idt58\"]");
            this.NOMBRE_ARCHIVO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Nombre Archivo: activate to"));
            this.ESTADO_PROCESO_COMBOBOX = page.locator("[id=\"frmReportes:tablaRegistros:j_idt61_label\"]");
            this.USUARIO_RESPONSABLE_TEXTBOX = page.locator("[id=\"frmReportes:tablaRegistros:j_idt80\"]");
            this.USUARIO_RESPONSABLE_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Usuario Responsable: activate"));
        }
    }
    
    public static class ReportesLocatorsCrear {

        // Localizadores
        public final Locator CREAR_REPORTE_BUTTON;
        public final Locator CREAR_REPORTE_DIALOG;
        public final Locator TIPO_REPORTE_COMBOBOX;
        public final Locator FECHA_INICIAL_TEXTBOX;
        public final Locator FECHA_FINAL_TEXTBOX;
        public final Locator GUARDAR_REPORTE_BUTTON;
        
        public ReportesLocatorsCrear(Page page) {
            this.CREAR_REPORTE_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear Reporte"));
            this.CREAR_REPORTE_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Generar Reporte"));
            this.TIPO_REPORTE_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Reporte*"));
            this.FECHA_INICIAL_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha Inicial*"));
            this.FECHA_FINAL_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Fecha Final*"));
            this.GUARDAR_REPORTE_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }

    public static class CargasMasivasLocatorsFiltros {

        public final Locator ID_CARGA_TEXTBOX;
        public final Locator ID_CARGA_HEADER;
        public final Locator TIPO_ARCHIVO_COMBOBOX;
        public final Locator NOMBRE_ARCHIVO_TEXTBOX;
        public final Locator NOMBRE_ARCHIVO_HEADER;
        public final Locator ESTADO_PROCESO_COMBOBOX;
        public final Locator USUARIO_RESPONSABLE_TEXTBOX;
        public final Locator USUARIO_RESPONSABLE_HEADER;

        public CargasMasivasLocatorsFiltros(Page page) {
            this.ID_CARGA_TEXTBOX = page.locator("[id=\"frmCargaMasiva:tablaRegistros:j_idt44\"]");
            this.ID_CARGA_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Id Carga: activate to sort"));
            this.TIPO_ARCHIVO_COMBOBOX = page.locator("[id=\"frmCargaMasiva:tablaRegistros:j_idt47_label\"]");
            this.NOMBRE_ARCHIVO_TEXTBOX = page.locator("[id=\"frmCargaMasiva:tablaRegistros:j_idt54\"]");
            this.NOMBRE_ARCHIVO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Nombre Archivo: activate to"));
            this.ESTADO_PROCESO_COMBOBOX = page.locator("[id=\"frmCargaMasiva:tablaRegistros:j_idt57_label\"]");
            this.USUARIO_RESPONSABLE_TEXTBOX = page.locator("[id=\"frmCargaMasiva:tablaRegistros:j_idt78\"]");
            this.USUARIO_RESPONSABLE_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Usuario responsable: activate"));
        }
    }

    public static class CargasMasviasLocatorsUpload {

        public final Locator CREAR_ADJUNTO_BUTTON;
        public final Locator CREAR_ADJUNTO_DIALOG;
        public final Locator AGREGAR_DOCUMENTO_BUTTON;
        public final Locator CARGAR_BUTTON;

        public CargasMasviasLocatorsUpload(Page page) {
            this.CREAR_ADJUNTO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear Adjunto"));
            this.CREAR_ADJUNTO_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear Adjunto"));
            this.AGREGAR_DOCUMENTO_BUTTON = page.locator("//*[@id=\"frmCrearAdjunto:cargarDocumento_input\"]");
            this.CARGAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Cargar"));
        }
    }

    public static class ValidacionMasivaAfiliadosLocatorsFiltros {

        public final Locator ID_CARGA_TEXTBOX;
        public final Locator ID_CARGA_HEADER;
        public final Locator NOMBRE_ARCHIVO_TEXTBOX;
        public final Locator NOMBRE_ARCHIVO_HEADER;
        public final Locator ESTADO_PROCESO_COMBOBOX;
        public final Locator RESPONSABLE_PROCESO_TEXTBOX;
        public final Locator RESPONSABLE_PROCESO_HEADER;

        public ValidacionMasivaAfiliadosLocatorsFiltros(Page page) {
            this.ID_CARGA_TEXTBOX = page.locator("[id=\"frmValidacionDerechos:tablaRegistros:j_idt44\"]");
            this.ID_CARGA_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Id Carga: activate to sort"));
            this.NOMBRE_ARCHIVO_TEXTBOX = page.locator("[id=\"frmValidacionDerechos:tablaRegistros:j_idt47\"]");
            this.NOMBRE_ARCHIVO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Nombre del Archivo: activate"));
            this.ESTADO_PROCESO_COMBOBOX = page.locator("[id=\"frmValidacionDerechos:tablaRegistros:j_idt50_label\"]");
            this.RESPONSABLE_PROCESO_TEXTBOX = page.locator("[id=\"frmValidacionDerechos:tablaRegistros:j_idt67\"]");
            this.RESPONSABLE_PROCESO_HEADER = page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("Acciones Id Carga: activate")).getByLabel("Responsable del Proceso:");
        }
    }

    public static class ValidacionMasivaAfiliadosCrear {

        public final Locator CREAR_BUTTON;
        public final Locator CREAR_DIALOG;
        public final Locator CONTRATO_AFILIADO_BUTTON;
        public final Locator AGREGAR_DOCUMENTO_BUTTON;

        public ValidacionMasivaAfiliadosCrear(Page page) {
            this.CREAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear Reporte"));
            this.CREAR_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear Validación"));
            this.CONTRATO_AFILIADO_BUTTON = page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Contrato Afiliado$")));
            this.AGREGAR_DOCUMENTO_BUTTON = page.locator("//*[@id=\"frmCrearValidacionDerechos:cargarDocumento_input\"]");
        }
    }

    public static class CertificadoAseguramientoFiltros {
        public final Locator CODIGO_HEADER;
        public final Locator CODIGO_TEXTBOX;
        public final Locator CONTRATO_AFILIADO_TEXTBOX;
        public final Locator TIPO_DOCUMENTO_COMBOBOX;
        public final Locator NUMERO_DOCUMENTO_TEXTBOX;
        public final Locator PRIMER_APELLIDO_TEXTBOX;
        public final Locator SEGUNDO_APELLIDO_TEXTBOX;
        public final Locator PRIMER_NOMBRE_TEXTBOX;
        public final Locator SEGUNDO_NOMBRE_TEXTBOX;
        public final Locator TIPO_COMBOBOX;

        public CertificadoAseguramientoFiltros(Page page) {
            this.CODIGO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Código: activate to sort"));
            this.CODIGO_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt42\"]");
            this.CONTRATO_AFILIADO_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt45\"]");
            this.TIPO_DOCUMENTO_COMBOBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt48_label\"]");
            this.NUMERO_DOCUMENTO_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt53\"]");
            this.PRIMER_APELLIDO_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt56\"]");
            this.SEGUNDO_APELLIDO_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt59\"]");
            this.PRIMER_NOMBRE_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt62\"]");
            this.SEGUNDO_NOMBRE_TEXTBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt65\"]");
            this.TIPO_COMBOBOX = page.locator("[id=\"frmCertificados:tablaRegistros:j_idt76_label\"]");
        }
    }

    public static class CertificadoAseguramientoImprimir {
        public Locator IMPRIMIR_CERTIFICADO_BUTTON;

        public CertificadoAseguramientoImprimir(Page page) {
            this.IMPRIMIR_CERTIFICADO_BUTTON = page.locator("[id=\"frmCertificados:tablaRegistros:0:j_idt41\"]");
        }
    }

    public static class Anexo1Filtros {
        public final Locator RADICADO_HEADER;
        public final Locator RADICADO_TEXTBOX;
        public final Locator PRIMER_APELLIDO_TEXTBOX;
        public final Locator SEGUNDO_APELLIDO_TEXTBOX;
        public final Locator PRIMER_NOMBRE_TEXTBOX;
        public final Locator SEGUNDO_NOMBRE_TEXTBOX;
        public final Locator ESTADO_ACTUALIZACION_COMBOBOX;

        public Anexo1Filtros(Page page) {
            this.RADICADO_HEADER = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Radicado: activate to sort"));
            this.RADICADO_TEXTBOX = page.locator("input[name=\"frmAnexo1:tablaRegistros:j_idt55\"]");
            this.PRIMER_APELLIDO_TEXTBOX = page.locator("input[name=\"frmAnexo1:tablaRegistros:j_idt62\"]");
            this.SEGUNDO_APELLIDO_TEXTBOX = page.locator("input[name=\"frmAnexo1:tablaRegistros:j_idt65\"]");
            this.PRIMER_NOMBRE_TEXTBOX = page.locator("input[name=\"frmAnexo1:tablaRegistros:j_idt68\"]");
            this.SEGUNDO_NOMBRE_TEXTBOX = page.locator("input[name=\"frmAnexo1:tablaRegistros:j_idt71\"]");
            this.ESTADO_ACTUALIZACION_COMBOBOX = page.locator("[id=\"frmAnexo1:tablaRegistros:j_idt74_label\"]");
        }
    }
    
    public  static class Anexo1Create {
        public final Locator CREAR_BUTTON;
        public final Locator AFILIADO_BUTTON;
        public final Locator ID_AFILIADO_TEXTBOX;
        public final Locator AFILIADO_OPCION;
        public final Locator SEXO_COMBOBOX;
        public final Locator MUNICIPIO_RESIDENCIA_TEXTBOX;
        public final Locator CORREO_ELECTRONICO_TEXTBOX;
        public final Locator CREAR_ADJUNTOS_BUTTON;
        public final Locator ADJUNTOS_BUTTON;
        public final Locator AGREGAR_ADJUNTO_BUTTON;
        public final Locator GUARDAR_BUTTON;

        public Anexo1Create(Page page) {
            this.CREAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear"));
            this.AFILIADO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Afiliado").setExact(true));
            this.ID_AFILIADO_TEXTBOX = page.locator("[id=\"frmAfiliadoBusqueda:tablaRegistrosAfiliados:j_idt423\"]");
            this.AFILIADO_OPCION = page.locator("//*[@id=\"frmAfiliadoBusqueda:tablaRegistrosAfiliados_data\"]/tr/td[2]");
            this.SEXO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Sexo*"));
            this.MUNICIPIO_RESIDENCIA_TEXTBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio de Residencia"));
            this.CORREO_ELECTRONICO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Correo Electrónico"));
            this.CREAR_ADJUNTOS_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear Adjuntos"));
            this.ADJUNTOS_BUTTON = page.getByText("Adjunto", new Page.GetByTextOptions().setExact(true));
            this.AGREGAR_ADJUNTO_BUTTON = page.locator("//*[@id=\"frmAdjunto:adjuntoArchivo_input\"]");
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }
    
    public static class Anexo1Gestionar {
        public final Locator GESTIONAR_BUTTON;
        public final Locator GESTIONAR_DIALOG;
        public final Locator TIPO_DOCUMENTO_COMBOBOX;
        public final Locator NUMERO_DOCUMENTO_COMBOBOX;
        public final Locator PRIMER_NOMBRE_COMBOBOX;
        public final Locator SEGUNDO_NOMBRE_COMBOBOX;
        public final Locator PRIMER_APELLIDO_COMBOBOX;
        public final Locator SEGUNDO_APELLIDO_COMBOBOX;
        public final Locator FECHA_NACIMIENTO_COMBOBOX;
        public final Locator SEXO_COMBOBOX;
        public final Locator FECHA_EXPEDICION_COMBOBOX;
        public final Locator DIRECCION_COMBOBOX;
        public final Locator TELEFONO_COMBOBOX;
        public final Locator CELULAR_COMBOBOX;
        public final Locator MUNICIPIO_RESIDENCIA_COMBOBOX;
        public final Locator EMAIL_COMBOBOX;
        public final Locator DIRECCION_ALTERNATIVA_COMBOBOX;
        public final Locator CONTACTO_EMERGENCIA_COMBOBOX;
        public final Locator TELEFONO_CONTACTO_EMERGENCIA;
        public final Locator GUARDAR_BUTTON;



        public Anexo1Gestionar(Page page) {
            this.GESTIONAR_BUTTON = page.locator("button[name=\"frmAnexo1:tablaRegistros:0:j_idt52\"]");
            this.GESTIONAR_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Editar"));
            this.TIPO_DOCUMENTO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionTipoDocumento_label\"]");
            this.NUMERO_DOCUMENTO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionNumeroDocumento_label\"]");
            this.PRIMER_NOMBRE_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionNombre1Nuevo_label\"]");
            this.SEGUNDO_NOMBRE_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionNombre2Nuevo_label\"]");
            this.PRIMER_APELLIDO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionApellido1Nuevo_label\"]");
            this.SEGUNDO_APELLIDO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionApellido2Nuevo_label\"]");
            this.FECHA_NACIMIENTO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionFechaNacimientoNuevo_label\"]");
            this.SEXO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionSexoNuevo_label\"]");
            this.FECHA_EXPEDICION_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionFechaExpCedulaNuevo_label\"]");
            this.DIRECCION_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionDireccionNuevo_label\"]");
            this.TELEFONO_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionTelefonoFijoNuevo_label\"]");
            this.CELULAR_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionCelularNuevo_label\"]");
            this.MUNICIPIO_RESIDENCIA_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:accionMunicipioRNuevo_label\"]");
            this.EMAIL_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:emailNuevo_label\"]");
            this.DIRECCION_ALTERNATIVA_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:direccionAlternaNuevo_label\"]");
            this.CONTACTO_EMERGENCIA_COMBOBOX = page.locator("[id=\"frmEditarAnexo1:nombreContactoENuevo_label\"]");
            this.TELEFONO_CONTACTO_EMERGENCIA = page.locator("[id=\"frmEditarAnexo1:telefonoContactoENuevo_label\"]");
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }
}
