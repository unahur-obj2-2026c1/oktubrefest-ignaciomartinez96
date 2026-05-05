package ar.edu.unahur.obj2.jarras;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.marcas.JarraLoca;
import ar.edu.unahur.obj2.marcas.Marca;
import ar.edu.unahur.obj2.marcas.Rubia;
import ar.edu.unahur.obj2.pais.Pais;
import ar.edu.unahur.obj2.persona.Persona;

public class JarraTest {


    @Test
    void dadaUnaJarraDeCervezaDeMedioLitroCon8PorcientoDeGraduacionAlcohólica_CuandoConsultamosSuCantidadDeAlcohol_EntoncesObtenemos004Litros() {
        Marca patagonia = new Rubia(4.0, new Pais("Argentina"), 8.0);
        JarraLoca jarra = new JarraLoca(patagonia, 0.5);
        assert jarra.cantidadDeAlcohol() == 0.04;
    }
    
    @Test
    void dadoUnaPersonaQueCompróCincoJarrasPatagoniaRubias_CuandoConsultamosCuántoAlcoholIngerió_EntoncesObtenemos02Litros() {
        Marca patagonia = new Rubia(4.0, new Pais("Argentina"), 8.0);
        JarraLoca jarra1 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra2 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra3 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra4 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra5 = new JarraLoca(patagonia, 0.5);
        Persona nacho = new Persona(110.0, true, 2, new Pais("Argentina"));
        nacho.tomarJarra(jarra1);
        nacho.tomarJarra(jarra2);
        nacho.tomarJarra(jarra3);
        nacho.tomarJarra(jarra4);
        nacho.tomarJarra(jarra5);
        assert nacho.alcoholIngerido() == 0.2;
    }


    @Test
    void dadoUnaPersonaQueCompróCincoJarrasPatagoniaRubias_CuandoSeLasTomeTodas_EntoncesEstaEbria() {
        Marca patagonia = new Rubia(4.0, new Pais("Argentina"), 8.0);
        JarraLoca jarra1 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra2 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra3 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra4 = new JarraLoca(patagonia, 0.5);
        JarraLoca jarra5 = new JarraLoca(patagonia, 0.5);
        Persona nacho = new Persona(110.0, true, 2, new Pais("Argentina"));
        nacho.tomarJarra(jarra1);
        nacho.tomarJarra(jarra2);
        nacho.tomarJarra(jarra3);
        nacho.tomarJarra(jarra4);
        nacho.tomarJarra(jarra5);
        assert nacho.estaEbria();
    }

}
