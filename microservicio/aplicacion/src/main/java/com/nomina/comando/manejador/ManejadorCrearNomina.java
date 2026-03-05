package com.nomina.comando.manejador;

import com.ComandoRespuesta;
import com.manejador.ManejadorComandoRespuesta;
import com.nomina.comando.ComandoNomina;
import com.nomina.comando.fabrica.FabricaNomina;
import com.nomina.modelo.entidad.Nomina;
import com.nomina.servicio.ServicioCrearNomina;
import org.springframework.stereotype.Component;

@Component
public class ManejadorCrearNomina implements ManejadorComandoRespuesta<ComandoNomina, ComandoRespuesta<Long>> {

    private final FabricaNomina fabricaNomina;
    private final ServicioCrearNomina servicioCrearNomina;

    public ManejadorCrearNomina(FabricaNomina fabricaNomina, ServicioCrearNomina servicioCrearNomina) {
        this.fabricaNomina = fabricaNomina;
        this.servicioCrearNomina = servicioCrearNomina;
    }

    public ComandoRespuesta<Long> ejecutar(ComandoNomina comandoNomina) {
        Nomina nomina = this.fabricaNomina.crear(comandoNomina);
        return new ComandoRespuesta<>(this.servicioCrearNomina.ejecutar(nomina));
    }
}
