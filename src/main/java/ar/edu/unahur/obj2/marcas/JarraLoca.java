package ar.edu.unahur.obj2.marcas;

import ar.edu.unahur.obj2.carpas.Carpa;

public class JarraLoca {
    private Marca marca;
    private Double litros;
    private Carpa carpaServida;

    public JarraLoca(Marca marca, Double litros, Carpa carpaServida) {
        this.marca = marca;
        this.litros = litros;
        this.carpaServida = carpaServida;
    }

    public Marca getMarca() {
        return marca;
    }

    public Double getLitros() {
        return litros;
    }

    public Double cantidadDeAlcohol(){
        return litros * marca.graduacion() / 100;
    }

    public Carpa getCarpaServida() {
        return carpaServida;
    }
 
}
