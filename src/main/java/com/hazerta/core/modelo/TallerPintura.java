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
public class TallerPintura implements ITaller{
    @Override
    public String reparar(IVehiculo coche) {
        return "reparacion taller pintura: "+ coche;
    }
}
