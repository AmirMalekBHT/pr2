package de.bht.pr2.lession04.example07;

import java.util.*;

/**
 * Collection als Attribut.
 *
 * Neue Konzepte in dieser Klasse:
 * - Die Map steckt im Auto-Objekt. main() greift nie direkt auf sie zu,
 *   sondern aendert sie nur ueber Methoden des Autos (Kapselung).
 * - Jedes Auto-Objekt hat seine eigene Map, weil sie im Konstruktor neu
 *   erzeugt wird. Aenderungen an annasAuto betreffen kein anderes Auto.
 * - Die Ausgaben zeigen, wie sich der Zustand (Inhalt der Map) aendert:
 *   - ausruestungEntfernen("Ersatzrad"): vorhandener Schluessel, Wert wird false
 *   - ausruestungInstallieren("Starthilfeset"): neuer Schluessel wird angelegt
 */
public class MainProgramm7 {

  // Collection als Attribut

  public static void main(String[] args) {
    Auto annasAuto = new Auto("rot", 4, true, AutoMarke.AUDI);
    Auto BobsAuto = new Auto("blau", 2, true, AutoMarke.PORSCHE);
    Auto ChrisAuto = new Auto("grün", 4, false, AutoMarke.AUDI);
    Auto DanielsAuto = new Auto("gelb", 3, false, AutoMarke.MERCEDES_BENZ);

    List<Auto> autos = new ArrayList<>();
    autos.add(annasAuto);
    autos.add(BobsAuto);
    autos.add(ChrisAuto);
    autos.add(DanielsAuto);

    HashMap<String, List<Auto>> map = new HashMap<>();
    for(Auto a : autos){
      if (map.containsKey(a.getFarbe())){
        List<Auto> c = map.get(a.getFarbe());
        c.add(a);
      }else {
        List<Auto> c = new ArrayList<>();
        c.add(a);
        map.put(a.getFarbe(),c);
      }
      System.out.println(map);
    }

    // Ersatzrad=true, Warndreieck=true, Eiskratzer=false
    System.out.println(annasAuto);

    // Vorhandener Schluessel: Wert true --> false
    annasAuto.ausruestungEntfernen("Ersatzrad");

    System.out.println(annasAuto);

    // Neuer Schluessel: Paar wird hinzugefuegt
    annasAuto.ausruestungInstallieren("Starthilfeset");

    System.out.println(annasAuto);
  }
}
