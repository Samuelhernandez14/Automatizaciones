package Utils;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class Config {

    private static Config instance;
    private TestConfig config;
    private static final String CONFIG_FILE = "test-config.json";

    private Config() {
        cargarConfiguracion();
    }

    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    /**
     * Carga la configuración desde el archivo JSON
     */
    private void cargarConfiguracion() {
        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            Gson gson = new Gson();
            config = gson.fromJson(reader, TestConfig.class);
            System.out.println("✅ Configuración cargada desde: " + CONFIG_FILE);
        } catch (IOException e) {
            System.out.println("⚠️ No se encontró archivo de configuración, usando valores por defecto");
            config = crearConfiguracionPorDefecto();
            guardarConfiguracion();
        }
    }

    /**
     * Guarda la configuración actual en el archivo JSON
     */
    public void guardarConfiguracion() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(config, writer);
            System.out.println("💾 Configuración guardada en: " + CONFIG_FILE);
        } catch (IOException e) {
            System.err.println("❌ Error guardando configuración: " + e.getMessage());
        }
    }

    /**
     * Crea una configuración por defecto con todos los módulos habilitados
     */
    private TestConfig crearConfiguracionPorDefecto() {
        TestConfig defaultConfig = new TestConfig();

        // Configuración de Solicitudes
        ModuloConfig solicitudes = new ModuloConfig();
        solicitudes.habilitado = true;
        solicitudes.acciones.put("filtros", true);
        solicitudes.acciones.put("crear", true);
        solicitudes.acciones.put("editar", false);

        // Configuración de Autorizaciones
        ModuloConfig autorizaciones = new ModuloConfig();
        autorizaciones.habilitado = true;
        autorizaciones.acciones.put("filtros", true);
        autorizaciones.acciones.put("crear", true);
        autorizaciones.acciones.put("editar", false);

        // Configuración de Cotización
        ModuloConfig cotizacion = new ModuloConfig();
        cotizacion.habilitado = true;
        cotizacion.acciones.put("filtros", true);
        cotizacion.acciones.put("crear", true);

        // Configuración de CargaMasivaSolicitudes
        ModuloConfig cargaMasivaSolicitudes = new ModuloConfig();
        cargaMasivaSolicitudes.habilitado = true;
        cargaMasivaSolicitudes.acciones.put("cargar", true);
        cargaMasivaSolicitudes.acciones.put("validar", true);

        // Configuración de Zonas
        ModuloConfig zonas = new ModuloConfig();
        zonas.habilitado = true;
        zonas.acciones.put("filtros", true);
        zonas.acciones.put("crear", true);

        // Configuración de ImpresionAutorizaciones
        ModuloConfig impresionAutorizaciones = new ModuloConfig();
        impresionAutorizaciones.habilitado = true;
        impresionAutorizaciones.acciones.put("imprimir", true);

        // Configuración de ValidarCobroAfiliado
        ModuloConfig validarCobroAfiliado = new ModuloConfig();
        validarCobroAfiliado.habilitado = true;
        validarCobroAfiliado.acciones.put("validar", true);

        // Configuración de CargaMasivaEntrega
        ModuloConfig cargaMasivaEntrega = new ModuloConfig();
        cargaMasivaEntrega.habilitado = true;
        cargaMasivaEntrega.acciones.put("cargar", true);

        // Configuración de Seguimientos
        ModuloConfig seguimientos = new ModuloConfig();
        seguimientos.habilitado = true;
        seguimientos.acciones.put("filtros", true);
        seguimientos.acciones.put("crear", true);

        // Configuración de TopesAfiliados
        ModuloConfig topesAfiliados = new ModuloConfig();
        topesAfiliados.habilitado = true;
        topesAfiliados.acciones.put("filtros", true);
        topesAfiliados.acciones.put("configurar", true);

        // Configuración de CargaEntregaSinAutorizaciones
        ModuloConfig cargaEntregaSinAutorizaciones = new ModuloConfig();
        cargaEntregaSinAutorizaciones.habilitado = true;
        cargaEntregaSinAutorizaciones.acciones.put("cargar", true);

        // Configuración de CargaMasivaSinAutorizaciones
        ModuloConfig cargaMasivaSinAutorizaciones = new ModuloConfig();
        cargaMasivaSinAutorizaciones.habilitado = true;
        cargaMasivaSinAutorizaciones.acciones.put("cargar", true);

        // Configuración de SinAutorizaciones
        ModuloConfig sinAutorizaciones = new ModuloConfig();
        sinAutorizaciones.habilitado = true;
        sinAutorizaciones.acciones.put("filtros", true);
        sinAutorizaciones.acciones.put("procesar", true);

        // Configuración de CargaAnulacionAutorizaciones
        ModuloConfig cargaAnulacionAutorizaciones = new ModuloConfig();
        cargaAnulacionAutorizaciones.habilitado = true;
        cargaAnulacionAutorizaciones.acciones.put("cargar", true);

        // Configuración de CargaAnulacionSolicitudes
        ModuloConfig cargaAnulacionSolicitudes = new ModuloConfig();
        cargaAnulacionSolicitudes.habilitado = true;
        cargaAnulacionSolicitudes.acciones.put("cargar", true);

        // Agregar todos los módulos a la configuración
        defaultConfig.modulos.put("solicitudes", solicitudes);
        defaultConfig.modulos.put("autorizaciones", autorizaciones);
        defaultConfig.modulos.put("cotizacion", cotizacion);
        defaultConfig.modulos.put("cargaMasivaSolicitudes", cargaMasivaSolicitudes);
        defaultConfig.modulos.put("zonas", zonas);
        defaultConfig.modulos.put("impresionAutorizaciones", impresionAutorizaciones);
        defaultConfig.modulos.put("validarCobroAfiliado", validarCobroAfiliado);
        defaultConfig.modulos.put("cargaMasivaEntrega", cargaMasivaEntrega);
        defaultConfig.modulos.put("seguimientos", seguimientos);
        defaultConfig.modulos.put("topesAfiliados", topesAfiliados);
        defaultConfig.modulos.put("cargaEntregaSinAutorizaciones", cargaEntregaSinAutorizaciones);
        defaultConfig.modulos.put("cargaMasivaSinAutorizaciones", cargaMasivaSinAutorizaciones);
        defaultConfig.modulos.put("sinAutorizaciones", sinAutorizaciones);
        defaultConfig.modulos.put("cargaAnulacionAutorizaciones", cargaAnulacionAutorizaciones);
        defaultConfig.modulos.put("cargaAnulacionSolicitudes", cargaAnulacionSolicitudes);

        return defaultConfig;
    }

    /**
     * Verifica si un módulo está habilitado
     */
    public boolean estaModuloHabilitado(String nombreModulo) {
        ModuloConfig modulo = config.modulos.get(nombreModulo);
        return modulo != null && modulo.habilitado;
    }

    /**
     * Verifica si una acción específica de un módulo está habilitada
     */
    public boolean estaAccionHabilitada(String nombreModulo, String nombreAccion) {
        if (!estaModuloHabilitado(nombreModulo)) {
            return false;
        }
        ModuloConfig modulo = config.modulos.get(nombreModulo);
        Boolean accionHabilitada = modulo.acciones.get(nombreAccion);
        return accionHabilitada != null && accionHabilitada;
    }

    /**
     * Habilita o deshabilita un módulo completo
     */
    public void setModuloHabilitado(String nombreModulo, boolean habilitado) {
        ModuloConfig modulo = config.modulos.get(nombreModulo);
        if (modulo != null) {
            modulo.habilitado = habilitado;
        }
    }

    /**
     * Habilita o deshabilita una acción específica
     */
    public void setAccionHabilitada(String nombreModulo, String nombreAccion, boolean habilitada) {
        ModuloConfig modulo = config.modulos.get(nombreModulo);
        if (modulo != null) {
            modulo.acciones.put(nombreAccion, habilitada);
        }
    }

    public TestConfig getConfig() {
        return config;
    }

    /**
     * Clase interna para representar la configuración completa de pruebas
     */
    public static class TestConfig {
        public Map<String, ModuloConfig> modulos = new HashMap<>();
    }

    /**
     * Clase interna para representar la configuración de un módulo
     */
    public static class ModuloConfig {
        public boolean habilitado = true;
        public Map<String, Boolean> acciones = new HashMap<>();
    }
}