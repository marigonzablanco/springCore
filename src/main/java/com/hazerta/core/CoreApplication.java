package com.hazerta.core;

import com.hazerta.core.modelo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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
    }
}
