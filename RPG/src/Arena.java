public class Arena {

    // Atributos
    // O vetor "lugares" guarda os personagens
    private Personagem[] lugares = new Personagem[10];
    private int DanoTotal = 0;

    // Métodos
    // Lê o nome dos personagens em cada índice
    public int buscar(String nome) {
        for (int i = 0; i < lugares.length; i++) {
            // Ignora letras maiúsculas/minúsculas no índice do personagem
            if (lugares[i] != null && lugares[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        // Caso contrário, irá ser retornado um indice inexistente
        return -1;
    }

    public Personagem getPersonagem(int posicao) {
    return lugares[posicao];
}

    // Criação de personagem
    public void cadastrar(Personagem personagem) {

        if (buscar(personagem.getNome()) != -1) {
            System.out.println("Personagem já cadastrado!");
            return;
        }

        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
                lugares[i] = personagem;
                System.out.println("Personagem cadastrado!");
                return;
            }
        }
        System.out.println("Arena cheia!");
    }

    // Faz uma impressão do vetor "lugares[]"
    public void listar() {
        //for (int i = 0; i < lugares.length; i++) {
        for (Personagem p : lugares) {
            if (p != null) {
                System.out.println(p);
            }
        }
    }

    public void congelar(String nomeXama, String nomeAlvo) {

        int posXama = buscar(nomeXama);
        int posAlvo = buscar(nomeAlvo);

        if (posXama == -1 || posAlvo == -1) {
            System.out.println("Personagem não encontrado!");
            return;
        }

        Personagem atacante = lugares[posXama];
        Personagem alvo = lugares[posAlvo];

        if (!(atacante instanceof Xama)) {
            System.out.println("Somente o Xamã pode usar essa habilidade!");
            return;
        }

        ((Xama) atacante).congelarInimigo(alvo);
    }

    // Sistema de ataque (dano, vida)
    public void atacar(String atacante, String alvo) {
        // Utiliza o método "buscar"
        int indiceAlvo = buscar(alvo);
        int indiceAtacante = buscar(atacante);

        if (indiceAlvo == -1 || indiceAtacante == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }

        if (indiceAtacante == indiceAlvo) {
            System.out.println("Não se mate e lute pela vitória!");
            return;
        }

        // Define quem ataca e quem apanha
        Personagem pAtacante = lugares[indiceAtacante];
        Personagem pAlvo = lugares[indiceAlvo];

        if (pAtacante.getVida() <= 0) {
            System.out.println("Derrota do atacante!");
            return;
        }

        if (pAlvo.getVida() <= 0) {
            System.out.println("Alvo derrotado!");
            return;
        }

        // Verifica se o atacante está congelado
        if (pAtacante.isCongelado()) {
            System.out.println(pAtacante.getNome() + 
                            " está congelado e perdeu seu turno!");
            pAtacante.descongelar();
            return;
        }

        // Sistema de vida
        int vidaAntes = pAlvo.getVida();
        int dano = pAtacante.calcularDano();

        pAlvo.receberDano(dano);
        int vidaDepois = pAlvo.getVida();

        int danoReal = vidaAntes - vidaDepois;

        DanoTotal += danoReal;

        System.out.println(pAtacante.getNome() + " ataca " + pAlvo.getNome());
        System.out.println("Esse ataque custou " + danoReal + " de vida!!");
        System.out.println("O inimigo chora sua derrota em sangue.");
    }

    public void usarHabilidade(String nomeAtacante, String nomeAlvo, int habilidade) {
        int indiceAtacante = buscar(nomeAtacante);

        if (indiceAtacante == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }

        Personagem personagemAtacante = lugares[indiceAtacante];
        if (!(personagemAtacante instanceof Mago)) {
            System.out.println("Somente o Mago pode usar essas habilidades!");
            return;
        }

        Mago mago = (Mago) personagemAtacante;
        if (mago.getVida() <= 0) {
            System.out.println("Derrota do atacante!");
            return;
        }

        if (mago.isCongelado()) {
            System.out.println(mago.getNome() + " está congelado e perdeu seu turno!");
            mago.descongelar();
            return;
        }

        if (habilidade == 2) {
            mago.ativarEgide();
            return;
        }

        int indiceAlvo = buscar(nomeAlvo);
        if (indiceAlvo == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }

        if (indiceAtacante == indiceAlvo) {
            System.out.println("Não se mate e lute pela vitória!");
            return;
        }

        Personagem alvo = lugares[indiceAlvo];
        if (alvo.getVida() <= 0) {
            System.out.println("Alvo derrotado!");
            return;
        }

        int vidaAntes = alvo.getVida();
        if (habilidade == 1) {
            alvo.receberDano(mago.calcularDanoChama(),
                    mago.calcularPenetracaoDefesa(alvo.getDefesa()));
        } else if (habilidade == 3) {
            alvo.receberDano(mago.calcularDanoPulso());
            if (alvo.getVida() > 0) {
                alvo.congelar();
                System.out.println(alvo.getNome() + " foi atingido pelo pulso e perderá o próximo turno!");
            }
        } else {
            System.out.println("Habilidade inválida.");
            return;
        }

        int danoReal = vidaAntes - alvo.getVida();
        DanoTotal += danoReal;
        System.out.println(mago.getNome() + " atinge " + alvo.getNome());
        System.out.println("Esse ataque custou " + danoReal + " de vida!!");
    }

    // Impressão de informações
    public void relatorio() {

        System.out.println("\n===== RELATÓRIO DA ARENA =====");
        System.out.println("Dano total causado: " + DanoTotal);
        System.out.println("==============================");
    }
}
