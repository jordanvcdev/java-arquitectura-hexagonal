package com.nomina.servicio;

import com.dominio.excepcion.ExcepcionSalario;
import com.nomina.modelo.entidad.Nomina;
import com.nomina.puerto.repositorio.RepositorioNomina;

public class ServicioCrearNomina {

    private static final String ERROR_SALARIO = "El salario debe ser igual al registrado o al ultimo actualizado";

    private final RepositorioNomina repositorioNomina;

    public ServicioCrearNomina(RepositorioNomina repositorioNomina) {
        this.repositorioNomina = repositorioNomina;
    }

    public Long ejecutar(Nomina nomina) {
        validarSalario(nomina);
        return this.repositorioNomina.crear(nomina);
    }

    public void validarSalario(Nomina nomina) {
        if(!this.repositorioNomina.validarSalario(nomina)) {
            throw new ExcepcionSalario(ERROR_SALARIO);
        }
    }

}
