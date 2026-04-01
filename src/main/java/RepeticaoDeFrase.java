import javax.swing.JOptionPane;

public class RepeticaoDeFrase {   

public static void main(String[] args) {
    String frase;
    

    frase = (JOptionPane.showInputDialog("Digite uma frase:"));
    int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro:"));

    for(int i = 1; i <= numero; i++) {
    System.out.println(frase);
        }
    }
}
