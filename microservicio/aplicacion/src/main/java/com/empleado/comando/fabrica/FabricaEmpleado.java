package com.empleado.comando.fabrica;

import com.empleado.comando.ComandoEmpleado;
import com.empleado.modelo.entidad.Empleado;
import org.springframework.stereotype.Component;

@Component
public class FabricaEmpleado {

    public Empleado crear(ComandoEmpleado comandoEmpleado) {
        return new Empleado(
                comandoEmpleado.getId(),
                comandoEmpleado.getNombre(),
                comandoEmpleado.getApellido(),
                comandoEmpleado.getCedula(),
                comandoEmpleado.getFechaNacimiento(),
                comandoEmpleado.getSalario(),
                comandoEmpleado.getCargo()
        );
    }

}
