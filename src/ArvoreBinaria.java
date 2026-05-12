public class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = new No(null);
        System.out.println("Árvore Binária criada com sucesso!");
    }

    public void inserir(Integer conteudo) {
        No novoNo = new No(conteudo);

        if (estaVazia()) {
            this.raiz = novoNo;
        } else {
            inserirRecursivo(novoNo, this.raiz);
        }
    }

    public void inserirRecursivo(No novoNo, No atual) {
        if (atual.getConteudo() > novoNo.getConteudo()) {
            if (atual.getEsquerda() == null) {
                atual.setEsquerda(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
                return;
            } else {
                inserirRecursivo(novoNo, atual.getEsquerda());
            }
        } else if (atual.getConteudo().equals(novoNo.getConteudo())) {
            System.out.println("Não é possível informar nós repetidos.");
            return;
        } else {
            if (atual.getDireita() == null) {
                atual.setDireita(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
                return;
            } else {
                inserirRecursivo(novoNo, atual.getDireita());
            }
        }
    }

    public void remover(Integer conteudo) {
        if (estaVazia()) {
            System.out.println("A árvore está vazia, nada para remover.");
            return;
        }
        this.raiz = removerRecursivo(this.raiz, conteudo);
    }

    private No removerRecursivo(No atual, Integer conteudo) {
        if (atual == null) {
            System.out.println("O nó " + conteudo + " não foi encontrado na Árvore.");
            return null;
        }

        if (conteudo < atual.getConteudo()) {
            atual.setEsquerda(removerRecursivo(atual.getEsquerda(), conteudo));
        } else if (conteudo > atual.getConteudo()) {
            atual.setDireita(removerRecursivo(atual.getDireita(), conteudo));
        } else {
            // Achei o nó que será removido

            // Caso 1: nó folha (sem filhos)
            if (atual.getEsquerda() == null && atual.getDireita() == null) {
                System.out.println("Removendo o nó folha " + atual.getConteudo() + ".");
                return null;
            }

            // Caso 2: nó com apenas um filho
            if (atual.getEsquerda() == null) {
                System.out.println("Removendo o nó " + atual.getConteudo() + " (possui apenas filho à direita).");
                return atual.getDireita();
            }
            if (atual.getDireita() == null) {
                System.out.println("Removendo o nó " + atual.getConteudo() + " (possui apenas filho à esquerda).");
                return atual.getEsquerda();
            }

            // Caso 3: nó com dois filhos
            // Usando o sucessor (menor dos maiores), que é o menor valor da subárvore direita
            No sucessor = encontrarMenor(atual.getDireita());
            System.out.println("Removendo o nó " + atual.getConteudo()
                    + " (dois filhos). Substituindo pelo sucessor " + sucessor.getConteudo() + ".");
            atual.setConteudo(sucessor.getConteudo());
            atual.setDireita(removerRecursivo(atual.getDireita(), sucessor.getConteudo()));
        }

        return atual;
    }

    private No encontrarMenor(No no) {
        No atual = no;
        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }
        return atual;
    }

    public boolean estaVazia() {
        if (this.raiz.getConteudo() == null) {
            return true;
        } else {
            return false;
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

    public void exibir(String percurso) {
        switch (percurso) {
            case ("Pre"):
                preOrdem(this.raiz);
                break;
            case ("Em"):
                emOrdem(this.raiz);
                break;
            case ("Pos"):
                posOrdem(this.raiz);
                break;
        }
    }
}
