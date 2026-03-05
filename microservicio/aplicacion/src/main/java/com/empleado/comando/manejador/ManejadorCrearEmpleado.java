package com.empleado.comando.manejador;

import com.ComandoRespuesta;
import com.manejador.ManejadorComandoRespuesta;
import com.empleado.comando.ComandoEmpleado;
import com.empleado.comando.fabrica.FabricaEmpleado;
import com.empleado.modelo.entidad.Empleado;
import com.empleado.servicio.ServicioCrearEmpleado;
import org.springframework.stereotype.Component;

@Component
public class ManejadorCrearEmpleado implements ManejadorComandoRespuesta<ComandoEmpleado, ComandoRespuesta<Long>> {

    private final FabricaEmpleado fabricaEmpleado;
    private final ServicioCrearEmpleado servicioCrearEmpleado;

    public ManejadorCrearEmpleado(FabricaEmpleado fabricaEmpleado, ServicioCrearEmpleado servicioCrearEmpleado) {
        this.fabricaEmpleado = fabricaEmpleado;
        this.servicioCrearEmpleado = servicioCrearEmpleado;
    }

    public ComandoRespuesta<Long> ejecutar(ComandoEmpleado comandoEmpleado) {
        Empleado empleado = this.fabricaEmpleado.crear(comandoEmpleado);
        return new ComandoRespuesta<>(this.servicioCrearEmpleado.ejecutar(empleado));
    }
}
