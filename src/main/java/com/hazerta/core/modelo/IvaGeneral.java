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
public class IvaGeneral implements Impuesto{
    @Override
    public double calcularImpuesto(Producto p1) {
        return p1.getPrecio() + (p1.getPrecio() *0.19);
    }
}
