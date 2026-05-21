class Patient {

    int id;
    String name;
    String disease;

    void setPatient(int i, String n, String d) {
        id = i;
        name = n;
        disease = d;
    }

    void display() {
        System.out.println("Patient ID = " + id);
        System.out.println("Patient Name = " + name);
        System.out.println("Disease = " + disease);
    }

    public static void main(String[] args) {

        Patient p1 = new Patient();

        p1.setPatient(1, "Meet", "Fever");

        p1.display();
    }
}