import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        silnia(0);
    }
    public static Integer silnia(int liczba)
    {
        Integer silnia =1;
        if (liczba==0)
        {
            silnia=1;
            return silnia;
        }
        for (int i = 1; i <= liczba; i++) {
            silnia *= i;
        }
        return silnia;
    }
}