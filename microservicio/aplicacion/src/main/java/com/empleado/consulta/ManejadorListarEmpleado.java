package com.empleado.consulta;

import com.empleado.modelo.dto.DtoEmpleado;
import com.empleado.puerto.dao.DaoEmpleado;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ManejadorListarEmpleado {

    private final DaoEmpleado daoEmpleado;

    public ManejadorListarEmpleado(DaoEmpleado daoEmpleado){
        this.daoEmpleado = daoEmpleado;
    }

    public List<DtoEmpleado> ejecutar(){ return this.daoEmpleado.listar(); }
}
