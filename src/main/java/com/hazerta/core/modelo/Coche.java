package com.hazerta.core.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Component
public class Coche implements IVehiculo{
    private int deposito;
    private String marca;
    private String modelo;

    @Override
    public String moverse() {
        if(deposito > 0){
            return "El coche se ha movido";
        }else{
            return "ir a la gasolinera";
        }
    }
}
