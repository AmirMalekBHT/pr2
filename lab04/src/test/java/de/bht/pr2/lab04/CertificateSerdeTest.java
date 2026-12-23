package de.bht.pr2.lab04;

import de.bht.pr2.lab04.Modell.*;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CertificateSerdeTest {

  @Test
  public void test1() {

    final Course prog1 = new Course("Programmierung 1", "Medieninformatik");
    final Student siamak = new Student("Siamak", 12345);
    final Subscription siamakProg1 = new Subscription(siamak, prog1);
    final Grade grade = new Grade(siamakProg1, 2.0);

    final Certificate certificate = new Certificate(siamak);
    certificate.addGrade(grade);

    final String path = "certificate.txt";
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


  @Test
  public void testeTextExport() throws IOException {

    // Arrange: Objekte erzeugen
    Student student = new Student("Amir Malek", 110757);

    Course prog2 = new Course("Programmierung 2", "Medieninformatik");
    Course mathe = new Course("Mathematik 1", "Medieninformatik");

    Subscription belegung1 = new Subscription(student, prog2);
    Subscription belegung2 = new Subscription(student, mathe);

    Grade note1 = new Grade(belegung1, 1.7);
    Grade note2 = new Grade(belegung2, 2.3);

    Certificate certificate = new Certificate(student);

    certificate.addGrade(note1);
    certificate.addGrade(note2);

    ObjectSerde serde = new ObjectSerde();

    // Act: Zeugnis als Textdatei speichern
    String path = "zeugnis-test.txt";

    serde.exportiereAlsText(certificate, path);

    // Assert: Überprüfen, ob die Datei existiert
    assertTrue(Files.exists(Path.of(path)));

    // Alle Zeilen aus der Datei einlesen
    List<String> inhalt = Files.readAllLines(Path.of(path));

    // Erwarteter Inhalt
    List<String> erwartung = List.of(
            "Zeugnis",
            "Name: Amir Malek",
            "Matrikelnummer: 110757",
            "",
            "Programmierung 2: 1.7",
            "Mathematik 1: 2.3"
    );

    // Inhalt vergleichen
    assertEquals(erwartung, inhalt);

    // Inhalt in der Konsole anzeigen
    for (String zeile : inhalt) {
      System.out.println(zeile);
    }

    System.out.println("Speicherort: "
            + Path.of(path).toAbsolutePath());
  }

}

