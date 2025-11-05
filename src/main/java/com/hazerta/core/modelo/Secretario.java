package com.hazerta.core.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Component
public class Secretario implements Empleado{
    @Autowired
    private InterfaceInforme informe;

    @Override
    public String getTareas() {
        return "El secretario no tiene tareas";
    }

    @Override
    public String getInforme() {
        return informe.verInforme();
    }
}
