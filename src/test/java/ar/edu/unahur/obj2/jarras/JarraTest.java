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
        JarraLoca jarra = new JarraLoca(patagonia, 0.5, null);
        assert jarra.cantidadDeAlcohol() == 0.04;
    }
    
    @Test
    void dadoUnaPersonaQueCompróCincoJarrasPatagoniaRubias_CuandoConsultamosCuántoAlcoholIngerió_EntoncesObtenemos02Litros() {
        Marca patagonia = new Rubia(4.0, new Pais("Argentina"), 8.0);
        JarraLoca jarra1 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra2 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra3 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra4 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra5 = new JarraLoca(patagonia, 0.5, null);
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
        JarraLoca jarra1 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra2 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra3 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra4 = new JarraLoca(patagonia, 0.5, null);
        JarraLoca jarra5 = new JarraLoca(patagonia, 0.5, null);
        Persona nacho = new Persona(110.0, true, 2, new Pais("Argentina"));
        nacho.tomarJarra(jarra1);
        nacho.tomarJarra(jarra2);
        nacho.tomarJarra(jarra3);
        nacho.tomarJarra(jarra4);
        nacho.tomarJarra(jarra5);
        assert nacho.estaEbria();
    }

    @Test
    void dadaUnaPersonaBelga_CuandoLePreguntamosSiLeGustaLaCervezaCorona_EntoncesLeGusta() {
        Marca corona = new Rubia(5.0, new Pais("Bélgica"), 4.0);
        Persona stromae = new Persona(70.0, true, 3, new Pais("Bélgica"));
        assert stromae.leGusta(corona);
    }


    @Test
    void dadasDosPersonasQueTomaronAlgunasJarrasIguales_CuandoConsultamosSiSonCompatibles_EntoncesLoSon() {
        Marca corona = new Rubia(5.0, new Pais("Bélgica"), 4.0);
        Marca patagonia = new Rubia(4.0, new Pais("Argentina"), 8.0);
        JarraLoca jarra1 = new JarraLoca(corona, 0.5, null);
        JarraLoca jarra2 = new JarraLoca(corona, 0.5, null);
        JarraLoca jarra3 = new JarraLoca(patagonia, 0.5, null);
        Persona stromae = new Persona(70.0, true, 3, new Pais("Bélgica"));
        Persona nacho = new Persona(80.0, false, 4, new Pais("Argentina"));
        stromae.tomarJarra(jarra1);
        nacho.tomarJarra(jarra1);
        stromae.tomarJarra(jarra2);
        nacho.tomarJarra(jarra2);
        assert stromae.esCompatible(nacho);
    }


}
