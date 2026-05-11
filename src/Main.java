public class Main {

    public static void main(String[] args) {
        ArvoreBinaria arvoreBinaria = new ArvoreBinaria();

        arvoreBinaria.inserir(17);
        arvoreBinaria.inserir(5);
        arvoreBinaria.inserir(13);
        arvoreBinaria.inserir(6);
        arvoreBinaria.inserir(7);
        arvoreBinaria.inserir(78);
        arvoreBinaria.inserir(48);
        arvoreBinaria.inserir(42);
        arvoreBinaria.inserir(67);
        arvoreBinaria.inserir(122);

        System.out.println("Árvore inicial em ordem:");
        arvoreBinaria.exibir("Em");

        System.out.println("\nRemovendo nó folha: 7");
        arvoreBinaria.remover(7);
        arvoreBinaria.exibir("Em");

        System.out.println("\nRemovendo nó com um filho: 13");
        arvoreBinaria.remover(13);
        arvoreBinaria.exibir("Em");

        System.out.println("\nRemovendo nó com dois filhos: 78");
        arvoreBinaria.remover(78);
        arvoreBinaria.exibir("Em");

        System.out.println("\nPercurso pré-ordem:");
        arvoreBinaria.exibir("Pre");

        System.out.println("\nPercurso pós-ordem:");
        arvoreBinaria.exibir("Pos");
    }
}
