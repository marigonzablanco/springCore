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
public class SeguroCoche {
    private String aseguradora;

    @Autowired
    @Qualifier("tm1")
    private ITaller taller;

    public String repararCoche(IVehiculo coche){
       return taller.reparar(coche);
    }
}
