package de.bht.pr2.lab04;

import de.bht.pr2.lab04.Modell.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CertificateSerdeTest {

  @Test
  public void test1() {

    final Course prog1 = new Course("Programmierung 1", "Medieninformatik");
    final Student siamak = new Student("Siamak", 12345);
    final Subscription siamakProg1 = new Subscription(siamak, prog1);
    final Grade grade = new Grade(siamakProg1, 2.0);

    final Certificate certificate = new Certificate(siamak);
    certificate.addGrade(grade);

    final String path = "src/test/resources/certificate.txt";
    final ObjectSerde objectSerde = new ObjectSerde();
    objectSerde.serialize(certificate, path);
    Certificate certificate1 = (Certificate) objectSerde.deserialize(path);

    assertEquals(certificate, certificate1);

  }

  @Test
  public void testeSerialisierung() {

    // Arrange: Objekte erzeugen
    Student student = new Student("Max Mustermann", 123456);

    Course course = new Course(
            "Programmierung 2", "Medieninformatik"
    );

    Subscription subscription = new Subscription(student, course);

    Grade grade = new Grade(subscription, 1.7);

    Certificate certificate = new Certificate(student);

    certificate.addGrade(grade);

    ObjectSerde serde = new ObjectSerde();

    // Act: Speichern und wieder einlesen
    serde.serialize(certificate, "zeugnis.ser");

    Certificate geladenesZeugnis = serde.deserialize("zeugnis.ser");

    // Assert: Überprüfen, ob die Daten übereinstimmen
    assertNotNull(geladenesZeugnis);

    assertEquals("Max Mustermann", geladenesZeugnis.getStudent().getName());

    assertEquals(123456, geladenesZeugnis.getStudent().getMatrikelnummer());

    assertEquals(1, geladenesZeugnis.getGrades().size());

    assertEquals(1.7, geladenesZeugnis.getGrades().get(0).getGrade());

    assertEquals("Programmierung 2",
            geladenesZeugnis.getGrades().get(0).getSubscription().getCourse().getName());
  }

}

