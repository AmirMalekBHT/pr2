package de.bht.pr2.lab04;

import de.bht.pr2.lab04.Modell.Certificate;

import java.io.*;

public class ObjectSerde {


    //TODO
    public void serialize(Certificate certificate, String path) {

        try (
                FileOutputStream fos = new FileOutputStream(path);
                ObjectOutputStream oos = new ObjectOutputStream(fos)){

            oos.writeObject(certificate);

        } catch (IOException e) {
            throw new RuntimeException("Speichern fehlgeschlagen", e);
        }
    }


    public Certificate deserialize(String path) {

        try (
                FileInputStream fis = new FileInputStream(path);
                ObjectInputStream ois = new ObjectInputStream(fis)){

            Certificate certificate = (Certificate) ois.readObject();

            return certificate;

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Lesen fehlgeschlagen", e);
        }
    }

}
