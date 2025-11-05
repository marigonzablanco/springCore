package com.hazerta.core.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Data
@Component
@Primary
public class InformeTrimestre1 implements InterfaceInforme {
    @Override
    public String verInforme() {
        return "Informe trimestre 1";
    }
}
