package com.empleado.puerto.dao;

import com.empleado.modelo.dto.DtoEmpleado;

import java.util.List;

public interface DaoEmpleado {

    /**
     * Permite listar empleados
     * @return los empleados
     */
    List<DtoEmpleado> listar();
    List<DtoEmpleado> consultar(Long id);

}
