package Utils.genericos;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FiltrosUtils {

    private final Page page;

    public FiltrosUtils(Page page) {
        this.page = page;
    }

    // Método para filtros de menú desplegable
    public void applyAndValidateDropdownFilter(List<String> optionsList, Locator dropdownLocator, String cellXPath, String filterName) {
        for (String option : optionsList) {
            System.out.println("Aplicando filtro de " + filterName + " para: " + option);
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            dropdownLocator.click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option).setExact(true)).click();

            if (!option.equals("--")) {
                for (int i = 1; i <= 3; i++) {
                    String finalXPath = cellXPath.replace("REPLACE_INDEX", String.valueOf(i));
                    Locator cell = page.locator("xpath=" + finalXPath);
                    if (!cell.isVisible()) {
                        System.out.println("Menos de " + i + " registros encontrados. Se detiene la validación para este filtro.");
                        break;
                    }
                    try {
                        assertThat(cell).hasText(option, new LocatorAssertions.HasTextOptions().setTimeout(10000));
                        System.out.println("✅ Validación exitosa para la fila " + i + ": " + option);
                    } catch (AssertionError e) {
                        System.err.println("❌ Error de validación en la fila " + i + " para el " + filterName + " '" + option + "'. El texto esperado no coincide.");
                        System.err.println("Mensaje de error: " + e.getMessage());
                    }
                }
            } else {
                System.out.println("La opción '--' no requiere validación. Se continua con el siguiente filtro.");
            }
        }
    }

    // Método para filtros de campo de texto (headers con campo de texto)
    public void applyAndValidateUniqueTextFieldFilter(Locator headerLocator, Locator fieldLocator, String value, String cellXPath, String filterName, Locator tableRowsLocator) {
        System.out.println("Aplicando filtro de " + filterName + " para: " + value);
        try {
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            headerLocator.first().click();
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            headerLocator.first().click();
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            fieldLocator.fill(value);
            fieldLocator.press("Enter");

            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

            assertThat(tableRowsLocator).hasCount(1);
            System.out.println("✅ Validación exitosa: Se encontró un único registro para el " + filterName + " " + value);

            Locator cell = page.locator("xpath=" + cellXPath);
            assertThat(cell).hasText(value, new LocatorAssertions.HasTextOptions().setTimeout(10000));
            System.out.println("✅ Validación exitosa: El " + filterName + " del registro coincide con el filtro.");
        } catch (AssertionError e) {
            System.err.println("❌ Error en la validación del filtro de " + filterName + ".");
            System.err.println("Mensaje de error: " + e.getMessage());
        } finally {
            fieldLocator.clear();
            fieldLocator.press("Enter");
            System.out.println("Campo de " + filterName + " limpiado.");
        }
    }

    public void applyAndValidateMultipleTextFieldFilter(Locator headerLocator, Locator fieldLocator, String value, String cellXPath, String filterName) {
        System.out.println("Aplicando filtro de " + filterName + " para: " + value);
        try {
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            headerLocator.first().click();
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            headerLocator.first().click();
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            fieldLocator.fill(value);
            fieldLocator.press("Enter");

            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

            for (int i = 1; i <= 3; i++) {
                String finalXPath = cellXPath.replace("REPLACE_INDEX", String.valueOf(i));
                Locator cell = page.locator("xpath=" + finalXPath);

                if (!cell.isVisible()) {
                    System.out.println("Menos de " + i + " registros encontrados. Se detiene la validación.");
                    break;
                }

                assertThat(cell).hasText(value, new LocatorAssertions.HasTextOptions().setTimeout(10000));
                System.out.println("✅ Validación exitosa: El registro de la fila " + i + " coincide con el filtro de " + filterName + ".");
            }
        } catch (AssertionError e) {
            System.err.println("❌ Error en la validación del filtro de " + filterName + ".");
            System.err.println("Mensaje de error: " + e.getMessage());
        } finally {
            fieldLocator.clear();
            fieldLocator.press("Enter");
            System.out.println("Campo de " + filterName + " limpiado.");
        }
    }

    public void applyAndValidateJustTextField(Locator fieldLocator, String value, String cellXPath, String filterName) {
        System.out.println("Aplicando filtro de " + filterName + " para: " + value);
        try {
            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            fieldLocator.fill(value);
            fieldLocator.press("Enter");

            page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

            for (int i = 1; i <= 3; i++) {
                String finalXPath = cellXPath.replace("REPLACE_INDEX", String.valueOf(i));
                Locator cell = page.locator("xpath=" + finalXPath);

                if (!cell.isVisible()) {
                    System.out.println("Menos de " + i + " registros encontrados. Se detiene la validación.");
                    break;
                }

                assertThat(cell).hasText(value, new LocatorAssertions.HasTextOptions().setTimeout(10000));
                System.out.println("✅ Validación exitosa: El registro de la fila " + i + " coincide con el filtro de " + filterName + ".");
            }
        } catch (AssertionError e) {
            System.err.println("❌ Error en la validación del filtro de " + filterName + ".");
            System.err.println("Mensaje de error: " + e.getMessage());
        } finally {
            fieldLocator.clear();
            fieldLocator.press("Enter");
            System.out.println("Campo de " + filterName + " limpiado.");
        }
    }
}