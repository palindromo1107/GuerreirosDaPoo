import java.util.Random;

public class Guerreiro {

    Random gerador = new Random();

    // a) os atributos são privativos.
    private int codigo;
    private String nome;
    private int energia = 5;

    // b) no construtor, o código e o nome são carregados por parâmetro e a energia
    // é inicializada com o valor 5.
    public Guerreiro(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    // c) há um método de acesso para a energia.
    public int getEnergia() {
        return energia;
    }

    // d) há um método chamado incremento, que aumenta a energia em 1 ponto, mas
    // esta não pode passar do máximo (5).
    public void incremento() {
        if (energia < 5) {
            this.energia++;
        } else {
            System.out.println("a energia esta no maximo!");
        }
    }

    // e) há um método chamado decremento que reduz em 1 ponto a energia do
    // Guerreiro. Caso esta chegue a zero, uma mensagem será emitida dizendo que o
    // mesmo está sem energia.
    public void decremento() {
        if (energia > 0) {
            this.energia--;
        } else {
            System.out.println("o guerreiro esta sem energia!");
        }
    }

    // f) o método alimentar-se deve aumentar a energia em 1 ponto (use o método
    // incremento do item d).
    public void alimentar() {
        incremento();
    }

    // g) o método atacar consiste na geração e retorno de um número aleatório entre
    // 0 e 1 (0 – sem sucesso, 1- com sucesso) . O método atacar só deve ser chamado
    // dentro do método lutar do item h.
    public int atacar() {
        return gerador.nextInt(2);
    }

    // h) o método lutar recebe por parâmetro o guerreiro oponente e deve reduzir a
    // energia de um guerreiro a cada ataque com sucesso de seu oponente (use o
    // método decremento do item e). O método lutar deve chamar o método atacar de
    // cada guerreiro e exibir o vencedor quando a energia de um dos guerreiros
    // chegar a zero.
    public void lutar1(Guerreiro oponente) {

        boolean lutando = true;

        while (lutando) {

            if (atacar() == 1) {
                oponente.decremento();
            }
            if (oponente.getEnergia() == 0) {
                System.out.printf("%s ganhou!\n", oponente.nome);
                lutando = false;
            }

            if (oponente.atacar() == 1) {
                decremento();
            }
            if (energia == 0) {
                System.out.printf("%S perdeu!\n", nome);
                lutando = false;
            }
        }
    }

    public void lutar2(Guerreiro oponente) {

        if (oponente.getEnergia() == 0) {
            System.out.printf("%s ganhou!\n", oponente.nome);
            return;
        }
        if (atacar() == 1) {
            oponente.decremento();
        }

        if (energia == 0) {
            System.out.printf("%S perdeu!\n", nome);
            return;
        }
        if (oponente.atacar() == 1) {
            decremento();
        }

        lutar2(oponente);

    }

    // i) o método toString deve mostrar o “estado” do guerreiro.
    public String toString() {
        return "Nome: " + nome + "\nCodigo: " + codigo + "\nEnergia: " + energia;
    }

}