public class Mago extends Personagem {

    // Atributo próprio do mago
    private int arcano;
    private boolean egideAtiva;

    // Vida inicial (40 + nivel * 10) e defesa (4) são fixas da classe Mago
    public Mago(String nome, int nivel, int arcano) {
        super(nome, nivel, 40 + nivel * 10, 4);
        this.arcano = arcano;
        this.egideAtiva = false;
    }

    public int getArcano() {
        return arcano;
    }

    // Dano do ataque comum específico da classe
    @Override
    public int calcularDano() {
        System.out.println(getNome() + " lança um projétil arcano!");
        return getNivel() * 2 + arcano * 2;
    }

    public int calcularDanoChama() {
        System.out.println(getNome() + " conjura Chama Arcana!");
        return getNivel() * 3 + arcano * 4;
    }

    public int calcularPenetracaoDefesa(int defesaAlvo) {
        return defesaAlvo / 2;
    }

    public void ativarEgide() {
        egideAtiva = true;
        System.out.println(getNome() + " invoca Égide Etérea para absorver o próximo golpe!");
    }

    // A Égide absorve um golpe completo e então se dissipa
    @Override
    public void receberDano(int dano) {
        receberDano(dano, 0);
    }

    @Override
    public void receberDano(int dano, int penetracaoDefesa) {
        if (egideAtiva) {
            egideAtiva = false;
            System.out.println("A Égide Etérea de " + getNome() + " absorve o golpe!");
            return;
        }

        super.receberDano(dano, penetracaoDefesa);
    }

    public int calcularDanoPulso() {
        System.out.println(getNome() + " libera um Pulso de Força!");
        return getNivel() * 2 + arcano * 2;
    }

    @Override
    public String toString() {
        return "Mago | " + super.toString() + " | Arcano: " + arcano;
    }
}
