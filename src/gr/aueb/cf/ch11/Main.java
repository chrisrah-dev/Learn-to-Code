package gr.aueb.cf.ch11;

public class Main {

    public static void main(String[] args) {
        Student alice = new Student();
        Student bob = new Student();
        Student student = new Student(3, "John", "Lock");
        // Έχω φτιάξει την κλάση Student και την καλώ.
        // Επειδή η τρίτη επιλογή είναι υπερφορτωμένη δεν καλεί την default οπότε έπρεπε να την έχω γράψει.

        Teacher teacher = new Teacher();
        Teacher teacher2 = new Teacher(1, "Anna", "Smith"); // -
        // CTRL + P για να βλέπω το order που έχω δηλώσει είτε στην κλάση teacher είτε στη student.

        teacher2.setLastname("Smithou");

        System.out.printf("Teacher: id &d, firstname: &s, lastname: %s\n", teacher2.getLastname(),
                teacher.getLastname(), teacher.getLastname());

        student.setLastname("Don");

        alice.id = 1; // alice.setId(1);  Από τις κλάσεις που έφτιαξα στη Student
        alice.firstname = "Alice"; // alice.setFirstName("Alice");
        alice.lastname = "Wonderland"; // alice.setLastName("Wonderland");

        System.out.println("id: " + alice.getId());
        System.out.println("firstname: " + alice.getFirstname());
        System.out.println("lastname: " + alice.getLastname());
    }
}
