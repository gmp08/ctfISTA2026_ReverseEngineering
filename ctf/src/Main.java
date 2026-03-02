import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("myst: ");
        String myst = br.readLine();

        System.out.println(Flag.decrypt(myst));
    }
}