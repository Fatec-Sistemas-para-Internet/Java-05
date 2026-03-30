import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Lampada novaLampada = new Lampada(false);

        System.out.println("==PROGRAMA DE LIGAR LAMPADA==");
        System.out.println("HAHAHGAHAHAHAHAHAHAHA 🤡🤡");
        if(!novaLampada.isLigada()){
            System.out.println("LIGA SEU FILHO DA PUTA.");
        }else{
            System.out.println("PRECISA LIGAR NAO SEU LOCOOOONKJIKKKKKKK");
        }

        System.out.print("🔪🩸🩸 liga. a. lampada. digita 'ligar'. to mandando. -> ");
        String input = scan.next();
        if(Objects.equals(input, "ligar")){
            novaLampada.ligar();
        }else if(Objects.equals(input, "desligar")){
            novaLampada.desligar();
        }
    }
}