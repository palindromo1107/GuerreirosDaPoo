public class Main {
    public static void main(String[] args) {

        // Cadastrar dois guerreiros;
        Guerreiro jordailson = new Guerreiro(123, "jordailson");
        Guerreiro clebin = new Guerreiro(456, "clebin");

        // Iniciar uma luta (com laço);
        jordailson.lutar1(clebin);

        // Iniciar uma luta (com recursividade);
        clebin.lutar2(jordailson);

        // Alimentar um guerreiro;
        clebin.alimentar();

        // Exibir as informações de um guerreiro.
        System.out.println(clebin.toString());
    }
}