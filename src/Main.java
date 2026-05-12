public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arvoreBinaria = new ArvoreBinaria();
        arvoreBinaria.inserir(0);
        arvoreBinaria.inserir(-3);
        arvoreBinaria.inserir(-5);
        arvoreBinaria.inserir(-4);
        arvoreBinaria.inserir(5);
        arvoreBinaria.inserir(3);
        arvoreBinaria.inserir(4);
        arvoreBinaria.inserir(10);
        arvoreBinaria.inserir(7);
        arvoreBinaria.inserir(9);

        System.out.println("\n--- Em-Ordem antes das remoções ---");
        arvoreBinaria.exibir("Em");

        // Caso 1: remoção de nó folha
        System.out.println("\n>>> Removendo -4 (folha)");
        arvoreBinaria.remover(-4);
        System.out.println("--- Em-Ordem ---");
        arvoreBinaria.exibir("Em");

        // Caso 2: remoção de nó com um filho
        System.out.println("\n>>> Removendo -3 (um filho)");
        arvoreBinaria.remover(-3);
        System.out.println("--- Em-Ordem ---");
        arvoreBinaria.exibir("Em");

        // Caso 3: remoção de nó com dois filhos (usa sucessor)
        System.out.println("\n>>> Removendo 5 (dois filhos)");
        arvoreBinaria.remover(5);
        System.out.println("--- Em-Ordem ---");
        arvoreBinaria.exibir("Em");

        // Caso extra: tentar remover um nó inexistente
        System.out.println("\n>>> Tentando remover 99 (não existe)");
        arvoreBinaria.remover(99);

        // Caso extra: removendo a raiz (também com dois filhos)
        System.out.println("\n>>> Removendo 0 (raiz com dois filhos)");
        arvoreBinaria.remover(0);
        System.out.println("--- Em-Ordem final ---");
        arvoreBinaria.exibir("Em");
    }
}
