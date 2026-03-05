package com.nomina.comando.fabrica;

import com.nomina.comando.ComandoNomina;
import com.nomina.modelo.entidad.Nomina;
import org.springframework.stereotype.Component;

@Component
public class FabricaNomina {

    public Nomina crear(ComandoNomina comandoNomina) {
        return new Nomina(
                comandoNomina.getId(),
                comandoNomina.getIdEmpleado(),
                comandoNomina.getFechaPago(),
                comandoNomina.getPagoEmpleado()
        );
    }

}
