public class SoalArray3 {
    public static void main(String[] args) {
        String[] Hewan = {"Kucing", "Anjing", "Kelinci", "Hamster", "Burung", "Ikan", "Kura-kura"};

        for (int i = 0; i < Hewan.Length; i++) {
            if (Hewan[i].startsWith("K")) {
                System.out.println(Hewan[i]);
            }
        }
    }
}
