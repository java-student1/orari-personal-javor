public class Main {
    public static void main(String[] args) {

        OrariJavor orariIm = new OrariJavor();

        orariIm.shtoAktivitet("E Hënë", "09:00 - 11:00", "Ligjërata");
        orariIm.shtoAktivitet("E Hënë", "11:30 - 13:00", "Ushtrime");
        orariIm.shtoAktivitet("E Hënë", "13:00 - 15:00", "Pushim");
        orariIm.shtoAktivitet("E Hënë", "18:00 - 20:00", "Mësimi");

        orariIm.shtoAktivitet("E Martë", "10:00 - 12:00", "Ligjërata");
        orariIm.shtoAktivitet("E Martë", "15:00 - 17:00", "Punë në projekte");
        orariIm.shtoAktivitet("E Martë", "19:00 - 21:00", "Argëtimi");

        orariIm.shtoAktivitet("E Mërkurë", "09:00 - 12:00", "Ushtrime");
        orariIm.shtoAktivitet("E Mërkurë", "13:00 - 15:00", "Pushimi");
        orariIm.shtoAktivitet("E Mërkurë", "17:00 - 18:30", "Sport");

        orariIm.shtoAktivitet("E Enjte", "10:00 - 13:00", "Ligjërata");
        orariIm.shtoAktivitet("E Enjte", "16:00 - 18:00", "Mësimi");

        orariIm.shtoAktivitet("E Premte", "09:00 - 11:00", "Ushtrime");
        orariIm.shtoAktivitet("E Premte", "12:00 - 14:00", "Pushimi");
        orariIm.shtoAktivitet("E Premte", "20:00 - 23:00", "Argëtimi");

        orariIm.shtoAktivitet("E Shtunë", "11:00 - 13:00", "Lexim dhe përsëritje");
        orariIm.shtoAktivitet("E Shtunë", "15:00 - 19:00", "Argëtimi");

        orariIm.shtoAktivitet("E Diel", "Gjatë gjithë ditës", "Pushim");

        orariIm.shfaqOrarin();
    }
}
