public class ArvoreBinaria {

    private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(Integer conteudo) {
        if (conteudo == null) {
            return;
        }

        No novoNo = new No(conteudo);
        inserirIterativo(novoNo);
    }

    private void inserirIterativo(No no) {
        if (estaVazia()) {
            this.raiz = no;
            return;
        }

        No atual = this.raiz;

        while (true) {
            if (no.getConteudo() > atual.getConteudo()) {
                if (atual.getDireita() == null) {
                    atual.setDireita(no);
                    return;
                }
                atual = atual.getDireita();
            } else {
                if (atual.getEsquerda() == null) {
                    atual.setEsquerda(no);
                    return;
                }
                atual = atual.getEsquerda();
            }
        }
    }

    public boolean estaVazia() {
        return this.raiz == null;
    }

    public boolean remover(Integer conteudo) {
        if (conteudo == null || estaVazia()) {
            return false;
        }

        ResultadoRemocao resultado = removerRecursivo(this.raiz, conteudo);
        this.raiz = resultado.no;
        return resultado.removeu;
    }

    private ResultadoRemocao removerRecursivo(No atual, Integer conteudo) {
        if (atual == null) {
            return new ResultadoRemocao(null, false);
        }

        if (conteudo < atual.getConteudo()) {
            ResultadoRemocao resultado = removerRecursivo(atual.getEsquerda(), conteudo);
            atual.setEsquerda(resultado.no);
            return new ResultadoRemocao(atual, resultado.removeu);
        }

        if (conteudo > atual.getConteudo()) {
            ResultadoRemocao resultado = removerRecursivo(atual.getDireita(), conteudo);
            atual.setDireita(resultado.no);
            return new ResultadoRemocao(atual, resultado.removeu);
        }

        // Caso 1: nó folha.
        if (atual.getEsquerda() == null && atual.getDireita() == null) {
            return new ResultadoRemocao(null, true);
        }

        // Caso 2: nó com apenas um filho.
        if (atual.getEsquerda() == null) {
            return new ResultadoRemocao(atual.getDireita(), true);
        }

        if (atual.getDireita() == null) {
            return new ResultadoRemocao(atual.getEsquerda(), true);
        }

        // Caso 3: nó com dois filhos.
        // Estratégia adotada: sucessor em ordem, isto é, o menor valor da subárvore direita.
        No sucessor = encontrarMenor(atual.getDireita());
        atual.setConteudo(sucessor.getConteudo());

        ResultadoRemocao resultado = removerRecursivo(atual.getDireita(), sucessor.getConteudo());
        atual.setDireita(resultado.no);

        return new ResultadoRemocao(atual, true);
    }

    private No encontrarMenor(No no) {
        No atual = no;

        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }

        return atual;
    }

    public void exibir(String percurso) {
        switch (percurso) {
            case "Pre":
                preOrdem(this.raiz);
                break;
            case "Em":
                emOrdem(this.raiz);
                break;
            case "Pos":
                posOrdem(this.raiz);
                break;
            default:
                System.out.println("Percurso inválido. Use: Pre, Em ou Pos.");
        }
    }

    private void preOrdem(No no) {
        if (no == null) {
            return;
        }

        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerda());
        preOrdem(no.getDireita());
    }

    private void emOrdem(No no) {
        if (no == null) {
            return;
        }

        emOrdem(no.getEsquerda());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }

    private void posOrdem(No no) {
        if (no == null) {
            return;
        }

        posOrdem(no.getEsquerda());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    private static class ResultadoRemocao {
        private final No no;
        private final boolean removeu;

        private ResultadoRemocao(No no, boolean removeu) {
            this.no = no;
            this.removeu = removeu;
        }
    }
}
