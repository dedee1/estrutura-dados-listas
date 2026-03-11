public class Main {
    public static void main(String[] args) {

        ListaSimples lista = new ListaSimples(10);

        lista.adicionarElemento("Ana");
        lista.adicionarElemento("Carlos");
        lista.adicionarElemento("Ana");
        lista.adicionarElemento("Pedro");

        System.out.println("---- LISTA SIMPLES ----");
        lista.exibirElementos();

        System.out.println("Removidos: " + lista.removerTodas("Ana"));
        lista.exibirElementos();

        System.out.println("Inseriu Maria na posição 1? " + lista.inserir(1, "Maria"));
        lista.exibirElementos();

        System.out.println("Elemento da posição 1: " + lista.obter(1));
        System.out.println("Removido da posição 1: " + lista.removerPorIndice(1));
        lista.exibirElementos();

        System.out.println("Quantidade de elementos: " + lista.contar());
        System.out.println("Último índice de Pedro: " + lista.ultimoIndiceDe("Pedro"));
        System.out.println("Ocorrências de Carlos: " + lista.contarOcorrencias("Carlos"));
        System.out.println("Substituições: " + lista.substituir("Carlos", "Bruno"));
        lista.exibirElementos();

        System.out.println();
        System.out.println("---- LISTA DINÂMICA ----");

        ListaDinamica lista2 = new ListaDinamica();
        lista2.adicionarElemento("Ana");
        lista2.adicionarElemento("Carlos");
        lista2.adicionarElemento("Ana");
        lista2.adicionarElemento("Pedro");

        lista2.exibir();

        System.out.println("Removidos: " + lista2.removerTodas("Ana"));
        lista2.exibir();

        System.out.println("Inseriu Maria na posição 1? " + lista2.inserir(1, "Maria"));
        lista2.exibir();

        System.out.println("Elemento da posição 1: " + lista2.obter(1));
        System.out.println("Removido da posição 1: " + lista2.removerPorIndice(1));
        lista2.exibir();
    }
}