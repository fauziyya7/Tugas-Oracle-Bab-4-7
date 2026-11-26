public class Fish {
    // Nomor 1: instance variable tanpa nilai awal
    public String typeOfFish;
    public int friendliness;
    public String name;

    // Nomor 2: constructor tanpa parameter
    public Fish() {
        this.typeOfFish = "Unknown";
        this.friendliness = 3;
        this.name = "Tanpa Nama";
    }

    // Nomor 3: constructor dengan parameter String t dan int f
    public Fish(String t, int f) {
        this.typeOfFish = t;
        this.friendliness = f;
        this.name = "Tanpa Nama";
    }

    // Constructor tambahan untuk menyertakan nama ikan (dipakai di soal 6)
    public Fish(String name, String t, int f) {
        this.name = name;
        this.typeOfFish = t;
        this.friendliness = f;
    }

    // Nomor 5: mengembalikan tingkat keramahan ikan
    public int getFriendliness() {
        return friendliness;
    }

    public String getName() {
        return name;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }

    // Nomor 7: membandingkan dua ikan dan mengembalikan yang keramahan lebih tinggi
    public static Fish nicestFish(Fish fish1, Fish fish2) {
        if (fish1.getFriendliness() >= fish2.getFriendliness()) {
            return fish1;
        } else {
            return fish2;
        }
    }

    // Nomor 8: overloading nicestFish dengan variable argument (varargs)
    public static Fish nicestFish(Fish... fishes) {
        Fish temp = fishes[0];
        for (Fish f : fishes) {
            if (f.getFriendliness() > temp.getFriendliness()) {
                temp = f;
            }
        }
        return temp;
    }

    @Override
    public String toString() {
        return name + " (" + typeOfFish + ", keramahan: " + friendliness + ")";
    }

    public static void main(String[] args) {
        // Nomor 6: inisialisasi 2 ikan baru
        Fish ikan1 = new Fish("Amber", "AngelFish", 5);
        Fish ikan2 = new Fish("James", "Guppy", 3);

        // Nomor 7: uji nicestFish(Fish, Fish)
        Fish palingRamahDua = nicestFish(ikan1, ikan2);
        System.out.println("Hasil nicestFish (2 ikan): " + palingRamahDua);

        // Nomor 9: uji nicestFish(Fish...) dengan varargs
        Fish ikan3 = new Fish("Budi", "Betta", 1);
        Fish palingRamahVarargs = nicestFish(ikan1, ikan2, ikan3);
        System.out.println("Hasil nicestFish (varargs) mengembalikan: " + palingRamahVarargs);
    }
}