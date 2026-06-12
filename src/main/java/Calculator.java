public class Calculator {

    public static int dodajLiczby(int a, int b) {
        return a + b;
    }

    public static boolean czyParzysta(int liczba) {
        return liczba % 2 == 0;
    }

    public static double zamienCelsjuszeNaFahrenheit(double celsjusze) {
        return celsjusze * 9 / 5.0 + 32;
    }

    public static long obliczSilnie(int liczba) {
        if (liczba < 0) {
            throw new IllegalArgumentException("Silnia nie jest zdefiniowana dla liczb ujemnych");
        }

        long wynik = 1;
        for (int i = 2; i <= liczba; i++) {
            wynik *= i;
        }
        return wynik;
    }

    public static boolean czyLiczbaPierwsza(int liczba) {
        if (liczba < 2) {
            return false;
        }

        if (liczba == 2) {
            return true;
        }

        if (liczba % 2 == 0) {
            return false;
        }

        for (int i = 3; i * i <= liczba; i += 2) {
            if (liczba % i == 0) {
                return false;
            }
        }

        return true;
    }
}