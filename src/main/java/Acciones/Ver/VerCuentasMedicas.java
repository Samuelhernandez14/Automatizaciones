package Acciones.Ver;

import com.microsoft.playwright.Page;
import Utils.genericos.CrearUtils;
import Locators.cuentasMedicas;

public class VerCuentasMedicas {
    private final cuentasMedicas.AuditoriaLocatorsAcciones locatorsAuditoriaAcciones;
    private final CrearUtils crearUtils;

    public VerCuentasMedicas(Page page) {
        this.locatorsAuditoriaAcciones = new cuentasMedicas.AuditoriaLocatorsAcciones(page);
        this.crearUtils = new CrearUtils(page);
    }


}
