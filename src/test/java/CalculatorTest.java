import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

public class CalculatorTest {

    @Test
    public void dodawanieDwochLiczbDodatnich() {
        assertThat(Calculator.dodajLiczby(3, 10)).isEqualTo(13);
    }

    @Test
    public void dodawanieLiczbyDodatniejIUjemnej() {
        assertThat(Calculator.dodajLiczby(10, -4)).isEqualTo(6);
    }

    @Test
    public void dodawanieDwochLiczbUjemnych() {
        assertThat(Calculator.dodajLiczby(-5, -8)).isEqualTo(-13);
    }

    @Test
    public void dodawanieGdyJednaLiczbaToZero() {
        assertThat(Calculator.dodajLiczby(0, 7)).isEqualTo(7);
        assertThat(Calculator.dodajLiczby(9, 0)).isEqualTo(9);
    }

    @Test
    public void sprawdzanieLiczbParzystych() {
        assertThat(Calculator.czyParzysta(4)).isTrue();
        assertThat(Calculator.czyParzysta(10)).isTrue();
        assertThat(Calculator.czyParzysta(0)).isTrue();
    }

    @Test
    public void sprawdzanieLiczbNieparzystych() {
        assertThat(Calculator.czyParzysta(3)).isFalse();
        assertThat(Calculator.czyParzysta(7)).isFalse();
        assertThat(Calculator.czyParzysta(-1)).isFalse();
    }

    @Test
    public void sprawdzanieZeraJakoParzystej() {
        assertThat(Calculator.czyParzysta(0)).isTrue();
    }

    @Test
    public void sprawdzanieDuzejLiczbyParzystej() {
        assertThat(Calculator.czyParzysta(1000000)).isTrue();
    }

    @Test
    public void konwersjaStandardowejTemperatury() {
        assertThat(Calculator.zamienCelsjuszeNaFahrenheit(0)).isCloseTo(32.0, within(0.0001));
        assertThat(Calculator.zamienCelsjuszeNaFahrenheit(100)).isCloseTo(212.0, within(0.0001));
    }

    @Test
    public void konwersjaUjemnejTemperatury() {
        assertThat(Calculator.zamienCelsjuszeNaFahrenheit(-10)).isCloseTo(14.0, within(0.0001));
    }

    @Test
    public void konwersjaDuzejWartosciTemperatury() {
        assertThat(Calculator.zamienCelsjuszeNaFahrenheit(1000)).isCloseTo(1832.0, within(0.0001));
    }

    @Test
    public void konwersjaZeraStopni() {
        assertThat(Calculator.zamienCelsjuszeNaFahrenheit(0)).isCloseTo(32.0, within(0.0001));
    }

    @Test
    public void silniaDlaMalychLiczb() {
        assertThat(Calculator.obliczSilnie(0)).isEqualTo(1);
        assertThat(Calculator.obliczSilnie(1)).isEqualTo(1);
        assertThat(Calculator.obliczSilnie(2)).isEqualTo(2);
    }

    @Test
    public void silniaDlaWiekszychLiczb() {
        assertThat(Calculator.obliczSilnie(5)).isEqualTo(120);
        assertThat(Calculator.obliczSilnie(10)).isEqualTo(3628800);
    }

    @Test
    public void silniaDlaLiczbyUjemnejPowinnaRzucicWyjatek() {
        assertThatThrownBy(() -> Calculator.obliczSilnie(-3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ujemnych");
    }

    @Test
    public void silniaDlaWiekszejLiczby() {
        assertThat(Calculator.obliczSilnie(15)).isEqualTo(1307674368000L);
    }

    @Test
    public void sprawdzanieLiczbPierwszych() {
        assertThat(Calculator.czyLiczbaPierwsza(2)).isTrue();
        assertThat(Calculator.czyLiczbaPierwsza(3)).isTrue();
        assertThat(Calculator.czyLiczbaPierwsza(5)).isTrue();
        assertThat(Calculator.czyLiczbaPierwsza(7)).isTrue();
    }

    @Test
    public void sprawdzanieLiczbNiepierwszych() {
        assertThat(Calculator.czyLiczbaPierwsza(4)).isFalse();
        assertThat(Calculator.czyLiczbaPierwsza(6)).isFalse();
        assertThat(Calculator.czyLiczbaPierwsza(8)).isFalse();
        assertThat(Calculator.czyLiczbaPierwsza(9)).isFalse();
    }

    @Test
    public void sprawdzanieLiczbMniejszychNizDwa() {
        assertThat(Calculator.czyLiczbaPierwsza(1)).isFalse();
        assertThat(Calculator.czyLiczbaPierwsza(0)).isFalse();
        assertThat(Calculator.czyLiczbaPierwsza(-7)).isFalse();
    }

    @Test
    public void sprawdzanieDuzejLiczbyPierwszej() {
        assertThat(Calculator.czyLiczbaPierwsza(104729)).isTrue();
    }
}