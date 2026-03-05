package com.empleado.comando.manejador;

import com.manejador.ManejadorComando;
import com.empleado.comando.ComandoEmpleado;
import com.empleado.comando.fabrica.FabricaEmpleado;
import com.empleado.modelo.entidad.Empleado;
import com.empleado.servicio.ServicioActualizarEmpleado;
import org.springframework.stereotype.Component;

@Component
public class ManejadorActualizarEmpleado implements ManejadorComando<ComandoEmpleado> {

    private FabricaEmpleado fabricaEmpleado;
    private final ServicioActualizarEmpleado servicioActualizarEmpleado;

    public ManejadorActualizarEmpleado(FabricaEmpleado fabricaEmpleado, ServicioActualizarEmpleado servicioActualizarEmpleado) {
        this.fabricaEmpleado = fabricaEmpleado;
        this.servicioActualizarEmpleado = servicioActualizarEmpleado;
    }

    @Override
    public void ejecutar(ComandoEmpleado comandoEmpleado) {
        Empleado empleado = this.fabricaEmpleado.crear(comandoEmpleado);
        this.servicioActualizarEmpleado.ejecutar(empleado);
    }

}
