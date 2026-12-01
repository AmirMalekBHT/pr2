package de.bht.pr2.lab02.part1;

public class Student {

    //-------------------------------------------
    // Attribute
    private String name = "";

    // Matrikelnummer
    private int registrationNumber = 0;

    // Medieninformatik, Technische Informatik, Druck- und Medientechnik und Screen Based Media
    private String courseOfStudies = "";

    // Rückmeldegebühr
    public static final int TUITION_FEE = 312;

    String[] gueltigeStudiengaenge = {"Medieninformatik", "Technische Informatik",
            "Druck- und Medientechnik","Screen Based Media"};

    int semesterbeitrag;
    /**
     * This contructor parses a comma-separated row describing a student object.
     *
     * @param dataRow a comma-separated row describing a student object
     */
    // Z.B.:"Anna Alt,70001,Medieninformatik,312"
    public Student(String dataRow) throws StudentParseException, NotPaidTuitionFeeException,
            RegistrationNumberException, WrongCourseOfStudiesException, NumberFormatException {

        // TODO: Here goes your code ...

        String[] daten;
        daten = dataRow.split(",");

        //Auf korrekte Input prüfen
        if (daten.length > 4) {
            StudentParseException spE = new StudentParseException("StudentParseException:\n" +
                    "Daten-Zeile kann nicht verarbeitet werden,\n" +
                    "Es sind zuviele daten eingegeben worden.\n" +
                    "Format:<Name Nachname>,<Martikelnummer>,<Studiengang>,<Beitrag>");
            throw spE;
        }
        if (daten.length < 4) {
            StudentParseException spE = new StudentParseException("StudentParseException:\n" +
                    "Daten-Zeile kann nicht verarbeitet werden,\n" +
                    "Es sind zuwenig daten eingegeben worden.\n" +
                    "Format:<Name Nachname>,<Martikelnummer>,<Studiengang>,<Beitrag>");
            throw spE;
        }
        // daten.length == 4


        //die folgende if abfrage, habe ich mit ChatGPT gemacht (bzw. gefragt) :)
        //[] für möglice Inputs
        //A-Za-zÖÖÜäöü für alle mögliche buchstaben
        //vor und nachname muss mindestens 5 buchstaben lang sein

        if (daten[0].matches("[A-Za-zÄÖÜäöü ]+") && daten[0].length() >4) {
            this.name = daten[0];
        }else{
            throw new RegistrationNameFormat("Die Name darf kein SonderZeichen enthalten");
        }

        try{
            int martikelnummer = Integer.parseInt(daten[1]);
            this.registrationNumber = martikelnummer;
        }catch (NumberFormatException e){
            throw new NumberFormatException("Martikelnummer ist nicht gueltig");
        }

        // überprüfung auf gültige Studiengang
        this.courseOfStudies = daten[2];
        boolean gueltigeStuidengang = false;
        for (String studiengang : gueltigeStudiengaenge){
            if (courseOfStudies.equals(studiengang)){
                gueltigeStuidengang = true;
                break;
            }
        }
        if (!gueltigeStuidengang){
            throw new WrongCourseOfStudiesException(courseOfStudies +
                    " gehört nicht zu Fachbereich VI");
        }

        try {
            this.semesterbeitrag = Integer.parseInt(daten[3]);
        }catch (NumberFormatException e){
            throw new NumberFormatException("Semsterbeitrag muss als ein Ganzzahlige " +
                    "zahl gegeben werden");
        }
        /*

        //---Auch möglich aber try catch ist einfacher-------------------------------
        // die folgende if bediningung habe ich mit chatGPT gemacht :)
        // die matches Mehode gibt ein boolean wert
        // true wenn die Rex. stimmt
        // \d  ==> eine Ziffer von 0 bis
        // erste \ verwendet Java als Sonderzeichen in Strings9
        // +   ==> mindestens einmal, beliebig oft


        if (!daten[3].matches("\\d+")) {
            NumberFormatException nfE = new NumberFormatException("NumberFormatException:\n" +
                    "ungültige Semesterbeitrag, Die Format stimmt nicht");
        }

        */

        if (Integer.parseInt(daten[3]) != 312) {
            throw new NotPaidTuitionFeeException(
                    "Semesterbeitrag wurde nicht vollständig bezahlt."
            );
        }

    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(int registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCourseOfStudies() {
        return courseOfStudies;
    }

    public void setCourseOfStudies(String courseOfStudies) {
        this.courseOfStudies = courseOfStudies;
    }



    @Override
    public String toString() {

        return "Student{" +
                "name='" + name + '\'' +
                ", registrationNumber = " + registrationNumber + "\n" +
                ", courseOfStudies = '" + courseOfStudies + "' \n" +
                "Semesterbeitrag = " + semesterbeitrag + "\n" +
                '}';
    }
}
