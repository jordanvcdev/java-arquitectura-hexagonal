package com.empleado.comando.manejador;

import com.manejador.ManejadorComando;
import com.empleado.servicio.ServicioEliminarEmpleado;
import org.springframework.stereotype.Component;

@Component
public class ManejadorEliminarEmpleado implements ManejadorComando<Long> {

    private final ServicioEliminarEmpleado servicioEliminarEmpleado;

    public ManejadorEliminarEmpleado(ServicioEliminarEmpleado servicioEliminarEmpleado) {
        this.servicioEliminarEmpleado = servicioEliminarEmpleado;
    }

    public void ejecutar(Long idEmpleado) {
        this.servicioEliminarEmpleado.ejecutar(idEmpleado);
    }
}
