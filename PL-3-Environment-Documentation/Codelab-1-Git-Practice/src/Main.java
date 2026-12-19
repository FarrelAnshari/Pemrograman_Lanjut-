/**
 * Modul 3 - Codelab 1: JavaVersionControlPractice
 * Proyek Java sederhana untuk mempraktikkan inisialisasi Git, commit bertahap, dan push ke GitHub.
 */
public class Main {
    public static void main(String[] args) {
        String projectName = "JavaVersionControlPractice";
        String version = "1.1.0";

        System.out.println("=== " + projectName + " ===");
        System.out.println("Versi: " + version);
        tampilkanStatusGit();
    }

    public static void tampilkanStatusGit() {
        System.out.println("Status: Proyek terhubung dengan repositori GitHub dan siap dikelola dengan version control.");
    }
}
