public class Student {
    private String name;
    private int credits;
    private double gpa;
    private double qualityPoints;

    public Student(String name, int credits, double qualityPoints) {
        this.name = name;
        this.credits = credits;
        this.qualityPoints = qualityPoints;
        updateGPA();
    }

    private void updateGPA() {
        if (credits > 0) {
            this.gpa = this.qualityPoints / this.credits;
        } else {
            this.gpa = 0.0;
        }
    }

    //4a. Mengembalikan nilai rata-rata IP (GPA) saat ini
    public double getGPA() {
        return gpa;
    }

    //4b. Memperbarui kredit, poin mutu, dan IP saat menerima input baru
    public void addCourse(int newCredits, double newQualityPoints) {
        this.credits += newCredits;
        this.qualityPoints += newQualityPoints;
        updateGPA();
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public double getQualityPoints() {
        return qualityPoints;
    }

    public static void main(String[] args) {
        //Soal Nomor 5: Membuat 3 instance Student
        Student mary = new Student("Mary Jones", 14, 46);
        Student john = new Student("John Stiner", 60, 173);
        Student ari = new Student("Ari Samala", 31, 69);

        //Soal Nomor 6: Tambahkan 13 kredit dan 52 poin mutu ke Ari Samala

        ari.addCourse(13, 52);

        System.out.println(mary.getName() + " | Kredit: " + mary.getCredits() + " | Poin Mutu: " + mary.getQualityPoints() + " | IP: " + String.format("%.2f", mary.getGPA()));
        System.out.println(john.getName() + " | Kredit: " + john.getCredits() + " | Poin Mutu: " + john.getQualityPoints() + " | IP: " + String.format("%.2f", john.getGPA()));
        System.out.println(ari.getName() + " | Kredit: " + ari.getCredits() + " | Poin Mutu: " + ari.getQualityPoints() + " | IP: " + String.format("%.2f", ari.getGPA()));
    }
}