package com.hazerta.core;

import com.hazerta.core.modelo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class CoreApplication implements CommandLineRunner {
    @Autowired
    private Conductor conductor;

    @Autowired
    private ITaller taller;

    @Autowired
    private SeguroCoche seguro;

    @Autowired
    @Qualifier("jefe")
    private Empleado empleado;

    @Autowired
    @Qualifier("ivaSuperReducido")
    private Impuesto impuesto;

    @Autowired
    private Factura factura;


	public static void main(String[] args) {
		SpringApplication.run(CoreApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
       /* System.out.println("hola mundo");
        System.out.println(conductor.conducir());
        System.out.println(taller.reparar(new Coche(1,"marca","modelo")));
        System.out.println(seguro.repararCoche(new Coche(1,"marca","modelo")));
        */
        System.out.println(empleado.getInforme());
        factura.setListProducto(Arrays.asList(new Producto("peras", 2.22)));
        factura.setImpuesto(impuesto);
        System.out.println(factura.getImpuesto());

    }
}
