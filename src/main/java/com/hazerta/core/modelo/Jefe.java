package com.hazerta.core.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Component
public class Jefe implements Empleado{
    @Autowired()
    @Qualifier("informeTrimestre3")
    private InterfaceInforme informe;

    @Override
    public String getTareas() {
        return "El jefe no tiene tareas";
    }

    @Override
    public String getInforme() {
        return informe.verInforme();
    }
}
