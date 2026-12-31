package gr.aueb.cf.ch11;

/**
 * POJO (Plain Old Java Object) class that represents a Student.
 * Java Bean are data classes that represents a Student.
 * Data class με τουλάχιστον ένα default constructor, getters and setters
 * με σύμβαση.
 */
public class Student {
    public int id;
    public String firstname;
    public String lastname;
    // Άμα τα πεδία αυτά τα δηλώσω private δεν μπορεί μετά η κλάση Main να τα πειράξει, μόνο να τα δει
    // εφόσον παραμένει Public η Student

    // Right click-Generate-Constructor-Επιλογή όλα για να μου γράψει αυτό.
    public Student(int id, String lastname, String firstname) {
        this.id = id;
        this.lastname = lastname;
        this.firstname = firstname;
    }

    // Default constructor πάντα ισχύει και χωρίς να το γράψω / Αρχικοποίηση, το κάλεσα ήδη στο Main ως Student
    // πριν καν γράψω αυτό. Ουσιαστικά είναι μέθοδος που παρέχει ήδη η Java
    public Student() {
    }

    public int getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    // όλα αυτά με δεξί κλικ generate-getters-click all.


    public void setId(int id) {
        this.id = id;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    // Ομοίως με setters
}
