//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Pessoa ps = new Pessoa();
        Pessoa ps2 = new Pessoa();

        ps.nome = "Maria";
        ps.idade = 24;

        ps2.nome = "Joao";
        ps2.idade = 16;

        System.out.println(ps);

        System.out.println(ps2);

    }
}