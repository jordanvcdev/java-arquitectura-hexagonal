package com.nomina.consulta;

import com.nomina.modelo.dto.DtoNomina;
import com.nomina.puerto.dao.DaoNomina;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ManejadorListarNomina {

    private final DaoNomina daoNomina;

    public ManejadorListarNomina(DaoNomina daoNomina){
        this.daoNomina = daoNomina;
    }

    public List<DtoNomina> ejecutar(){ return this.daoNomina.listar(); }
}
