package Utils.genericos;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CrearUtils {
    private final Page page;

    public CrearUtils(Page page) {
        this.page = page;
    }

    // Metodo para abreviar los tipos de documento
    private static final Map<String, String> ABREVIATURAS_DOCUMENTO;

    static {
        ABREVIATURAS_DOCUMENTO = Map.ofEntries(
                Map.entry("Cédula Extranjería", "CE"),
                Map.entry("Permiso por Protección Temporal", "PT"),
                Map.entry("Salvoconducto", "SC"),
                Map.entry("Adulto sin Identificacion", "AS"),
                Map.entry("Cedula Ciudadania", "CC"),
                Map.entry("Menor sin Identificación", "MS"),
                Map.entry("Tarjeta Identidad", "TI"),
                Map.entry("Registro Civil", "RC"),
                Map.entry("Carné Diplomático", "CD"),
                Map.entry("Certificado de nacido vivo", "CN"),
                Map.entry("Permiso Especial Permanencia", "PE"),
                Map.entry("Pasaporte", "PA"));
    }

    public String obtenerAbreviatura(String tipoDocumentoSeleccionado) {
        return ABREVIATURAS_DOCUMENTO.get(tipoDocumentoSeleccionado);
    }

    // Metodo para completar listas desplegables
    public String fillDropDownMenu(List<String> optionsList, Locator dropdownLocator, String filterName) {
        Random random = new Random();
        int randomIndex = random.nextInt(optionsList.size());
        String randomOption = optionsList.get(randomIndex);

        System.out.println("Aplicando filtro de " + filterName + " con la opción aleatoria: " + randomOption);
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        dropdownLocator.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(randomOption).setExact(true)).click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        try {
            assertThat(dropdownLocator).hasText(randomOption, new LocatorAssertions.HasTextOptions().setTimeout(10000));
            System.out.println("✅ Validación exitosa: El menú desplegable ahora muestra la opción '" + randomOption + "'.");
        } catch (AssertionError e) {
            System.err.println("❌ Error de validación: El menú desplegable no muestra la opción seleccionada '" + randomOption + "'.");
            System.err.println("Mensaje de error: " + e.getMessage());
        }

        return randomOption;
    }

    // Metodo para completar listas desplegables
    public String fillDropDownMenuWithQuery(String query, Locator dropdownLocator, String filterName) {
        System.out.println("Aplicando filtro de " + filterName + " con la opción aleatoria: " + query);

        dropdownLocator.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(query).setExact(true)).click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        try {
            assertThat(dropdownLocator).hasText(query, new LocatorAssertions.HasTextOptions().setTimeout(10000));
            System.out.println("✅ Validación exitosa: El menú desplegable ahora muestra la opción '" + query + "'.");
        } catch (AssertionError e) {
            System.err.println("❌ Error de validación: El menú desplegable no muestra la opción seleccionada '" + query + "'.");
            System.err.println("Mensaje de error: " + e.getMessage());
        }

        return query;
    }

    public void fillNumeroDocumentoTextBox(String tipoDocumento, Locator documentoTextBoxLocator) {
        int longitud = getDocumentLength(tipoDocumento);

        long min = (long) Math.pow(10, longitud - 1);
        long max = (long) Math.pow(10, longitud) - 1;
        long rango = max - min + 1;
        long numeroAleatorio = min + Math.abs(new Random().nextLong()) % rango;
        String numeroDocumento = String.valueOf(numeroAleatorio);

        System.out.println("Generando número de documento para '" + tipoDocumento + "': " + numeroDocumento);
        documentoTextBoxLocator.fill(numeroDocumento);

        try {
            assertThat(documentoTextBoxLocator).hasValue(numeroDocumento, new LocatorAssertions.HasValueOptions().setTimeout(10000));
            System.out.println("✅ Validación exitosa: El campo de número de documento se llenó correctamente.");
        } catch (AssertionError e) {
            System.err.println("❌ Error de validación: El campo de número de documento no se llenó con el valor esperado.");
            System.err.println("Mensaje de error: " + e.getMessage());
        }
    }

    private int getDocumentLength(String tipoDocumento) {
        Map<String, Integer> documentLengths = Map.ofEntries(
                Map.entry("Cédula Extranjería", 7),
                Map.entry("Permiso por Protección Temporal", 8),
                Map.entry("Salvoconducto", 8),
                Map.entry("Adulto sin Identificacion", 10),
                Map.entry("Cedula Ciudadania", 10),
                Map.entry("Menor sin Identificación", 10),
                Map.entry("Tarjeta Identidad", 10),
                Map.entry("Registro Civil", 10),
                Map.entry("Carné Diplomático", 11),
                Map.entry("Certificado de nacido vivo", 14),
                Map.entry("Permiso Especial Permanencia", 15),
                Map.entry("Pasaporte", 16)
        );

        int longitud = documentLengths.getOrDefault(tipoDocumento, 10);

        if (longitud == 10 && !documentLengths.containsKey(tipoDocumento)) {
            System.err.println("Tipo de documento no reconocido, usando longitud por defecto: 10");
        }

        return longitud;
    }

    public void fillTextBox(String textToType, Locator textBoxLocator, String textBoxName) {
        textBoxLocator.fill(textToType);
        System.out.println("Rellenando campo " + textBoxName);

        try {
            assertThat(textBoxLocator).hasValue(textToType, new LocatorAssertions.HasValueOptions().setTimeout(10000));
            System.out.println("✅ Validación exitosa: El campo de " + textBoxName + " se llenó correctamente. Dato: " + textToType);
        } catch (AssertionError e) {
            System.err.println("❌ Error de validación: El campo de " + textBoxName + " no se llenó con el valor esperado.");
            System.err.println("Mensaje de error: " + e.getMessage());
        }
    }


    public int getAgeInYears(String fechaNacimiento) {
        LocalDate birthDate = LocalDate.parse(fechaNacimiento);
        LocalDate today = LocalDate.now();
        Period period = Period.between(birthDate, today);
        return period.getYears();
    }

    public String selectRandomOption(Locator dropdownLocator, String filterName) {
        System.out.println("Aplicando filtro de " + filterName + " con una opción aleatoria.");

        dropdownLocator.click();

        Locator opcionesVisibles = page.locator("ul[role='listbox'] li");

        try {
            opcionesVisibles.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000));
        } catch (Exception e) {

            System.out.println("⚠️ La lista desplegable no apareció rápidamente. Revisando el conteo...");
        }

        int count = opcionesVisibles.count();

        if (count < 2) {

            System.err.println("❌ Error: Se encontraron " + count + " opciones para el filtro '" + filterName + "'. Se requieren al menos dos opciones seleccionables.");
            dropdownLocator.click();
            return "";
        }

        Random random = new Random();
        int randomIndex = random.nextInt(count - 1) + 1;

        Locator targetOption = opcionesVisibles.nth(randomIndex);
        String selectedOptionText = targetOption.textContent().trim();

        System.out.println("Opción seleccionada al azar: '" + selectedOptionText + "' (Índice: " + randomIndex + ")");
        targetOption.click(new Locator.ClickOptions().setForce(true));

        try {
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        } catch (Exception e) {
            System.out.println("⚠️ No se encontró o el #overlay no se ocultó. Continuando...");
        }

        try {
            assertThat(dropdownLocator).hasText(selectedOptionText, new LocatorAssertions.HasTextOptions().setTimeout(10000));
            System.out.println("✅ Validación exitosa: El menú '" + filterName + "' ahora muestra la opción: '" + selectedOptionText + "'.");
        } catch (AssertionError e) {
            System.err.println("❌ Error de validación: El menú '" + filterName + "' no muestra la opción seleccionada: '" + selectedOptionText + "'.");
            System.err.println("Mensaje de error: " + e.getMessage());
        }

        return selectedOptionText;
    }

    public void verificaryLlenarCombobox(Locator locator, List<String> opciones, String nombreCampo) {
        if (locator.isEditable()) {
            fillDropDownMenu(
                    opciones,
                    locator,
                    nombreCampo
            );
        }
    }
}
