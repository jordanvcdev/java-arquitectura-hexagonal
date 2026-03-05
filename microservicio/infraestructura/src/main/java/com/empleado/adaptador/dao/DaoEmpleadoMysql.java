package com.empleado.adaptador.dao;

import com.infraestructura.jdbc.CustomNamedParameterJdbcTemplate;
import com.infraestructura.jdbc.sqlstatement.SqlStatement;
import com.empleado.modelo.dto.DtoEmpleado;
import com.empleado.puerto.dao.DaoEmpleado;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DaoEmpleadoMysql implements DaoEmpleado {

    private final CustomNamedParameterJdbcTemplate customNamedParameterJdbcTemplate;

    @SqlStatement(namespace="empleado", value="listar")
    private static String sqlListar;
    @SqlStatement(namespace="empleado", value="consultar")
    private static String sqlConsultar;

    public DaoEmpleadoMysql(CustomNamedParameterJdbcTemplate customNamedParameterJdbcTemplate) {
        this.customNamedParameterJdbcTemplate = customNamedParameterJdbcTemplate;
    }

    @Override
    public List<DtoEmpleado> listar() {
        return this.customNamedParameterJdbcTemplate.getNamedParameterJdbcTemplate().query(sqlListar, new MapeoEmpleado());
    }

    @Override
    public List<DtoEmpleado> consultar(Long id) {
        MapSqlParameterSource paramSource = new MapSqlParameterSource();
        paramSource.addValue("id", id);
        return this.customNamedParameterJdbcTemplate.getNamedParameterJdbcTemplate().query(sqlConsultar, paramSource, new MapeoEmpleado());
    }


}
