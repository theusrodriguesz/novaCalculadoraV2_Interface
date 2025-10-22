package input;
import java.util.Scanner;
public class Input implements InputInterface {
    public int recogerOpcionMenu(){
        Scanner scan = new Scanner(System.in);
        return Integer.parseInt(scan.nextLine());
    }

    public int recogerNumeros(){
        Scanner scan = new Scanner(System.in);
        return Integer.parseInt(scan.nextLine());
    }

    public float recogerComponentes(){
        Scanner scan = new Scanner(System.in);
        return Float.parseFloat(scan.nextLine());
    }
}
