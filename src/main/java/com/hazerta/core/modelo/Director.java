package com.hazerta.core.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Component
@Primary
public class Director implements Empleado{
    @Autowired
    @Qualifier("informeTrimestre3")
    private InterfaceInforme informe;


    @Override
    public String getTareas() {
        return "El Director no tiene Tareas";
    }

    @Override
    public String getInforme() {
        return informe.verInforme();
    }
}
