package com.hazerta.core.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Data
@Component("tm1")
public class TallerMecanica implements ITaller{
    @Override
    public String reparar(IVehiculo coche) {
        return "reparacion taller mecanica: "+ coche;
    }
}
