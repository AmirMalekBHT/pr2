package de.bht.pr2.lab02.part1;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestStudent {
    @Test
    void testeGueltigeMain(){
        List<String> data = new ArrayList<String>();
        data.add("Anna Alt,70001,Medieninformatik,312");
        data.add("Bob Berg,70002,Technische Informatik,312");
        data.add("Carla Castor,70003,Druck- und Medientechnik,312");
        data.add("Daniel Dorf,70004,Screen Based Media,312");
        data.add("Florian Fein,70005,Technische Informatik,312");
        List<Student> list = Lab2Main.method(data);

        assertTrue(list != null);
        assertEquals(5, list.size());
        assertEquals(70002, list.get(1).getRegistrationNumber());
    }

    @Test
    void testeUngueltigeMain(){
        List<String> data = new ArrayList<String>();
        data.add("Anna Alt,70001,Medieninformatik,312");
        data.add("Bob Berg,70002,Technische Informatik,312");
        data.add("Carla Castor,70003,Druck- und Medientechnik,312");
        data.add("Daniel Dorf,70004,Screen Based Media,312");
        data.add("Florian-Fein,70005,Technische Informatik,3");
        List<Student> list = Lab2Main.method(data);
        assertAll(
                () -> assertTrue(list != null),
                () -> assertEquals(4, list.size())
                );
    }



    @Test
    void testeGetterUndSetter(){

        Student s = assertDoesNotThrow(
                () -> new Student("Amir Malek,110757,Medieninformatik,312")
        );

        s.setName("Davis Schulz");
        s.setRegistrationNumber(123456);
        s.setCourseOfStudies("Technische Informatik");
        assertAll(
                () -> assertEquals("Davis Schulz", s.getName()),
                () -> assertEquals("Technische Informatik", s.getCourseOfStudies()),
                () -> assertEquals(123456,s.getRegistrationNumber())
        );
    }


    @Test
    void testeGueltigeStudent(){
        Student s = assertDoesNotThrow(
                () -> new Student("Amir Malek,110757,Medieninformatik,312")
        );

        assertAll(
                () -> assertEquals("Amir Malek", s.getName()),
                () -> assertEquals(110757, s.getRegistrationNumber()),
                () -> assertEquals("Medieninformatik", s.getCourseOfStudies())
        );

    }

    @Test
    void testeZuWenigDaten(){
        assertThrows(StudentParseException.class,
                () -> new Student("Walter Welt,70023,Medieninformatik"));

    }
    @Test
    void testeUngueltigeName(){
        assertThrows(RegistrationNameFormat.class,
                () -> new Student("Amir-Malek,110757,Medieninformatik,312"));
    }

    @Test
    void testeFalscheMartikelNummer(){
        assertThrows(NumberFormatException.class,
                () -> new Student("Greta Graf,7-00-06,Medieninformatik,312"));
    }


}
