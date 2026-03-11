public class ListaSimples implements ListaOperacoes {

    String[] lista;
    int tamanho;

    public ListaSimples(int capacidade) {
        if (capacidade <= 0) {
            capacidade = 10;
        }

        this.lista = new String[capacidade];
        this.tamanho = 0;

        System.out.println("Lista criada com sucesso! Existem " + capacidade + " posições disponíveis.");
    }

    public void adicionarElemento(String elemento) {
        if (elemento == null) {
            System.out.println("Não é permitido adicionar elemento nulo.");
            return;
        }

        if (!estaCheia()) {
            this.lista[tamanho] = elemento;
            tamanho++;
            System.out.println("Elemento " + elemento + " adicionado com sucesso!");
        }
    }

    public boolean estaCheia() {
        if (tamanho == lista.length) {
            System.out.println("Não há espaço disponível na lista.");
            return true;
        }
        return false;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void exibirElementos() {
        if (estaVazia()) {
            System.out.println("A lista está vazia.");
            return;
        }

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Lista[" + i + "] = " + this.lista[i]);
        }
    }

    public void removerElemento(String elemento) {
        if (elemento == null) {
            System.out.println("Elemento inválido.");
            return;
        }

        if (estaVazia()) {
            System.out.println("Não há elementos a serem removidos.");
            return;
        }

        for (int i = 0; i < tamanho; i++) {
            if (lista[i].equals(elemento)) {
                for (int j = i; j < tamanho - 1; j++) {
                    lista[j] = lista[j + 1];
                }

                lista[tamanho - 1] = null;
                tamanho--;

                System.out.println("O elemento " + elemento + " foi removido com sucesso!");
                return;
            }
        }

        System.out.println("O elemento " + elemento + " não existe na lista.");
    }

    public void buscarElemento(String elemento) {
        if (elemento == null) {
            System.out.println("Elemento inválido.");
            return;
        }

        if (estaVazia()) {
            System.out.println("Não há elementos a serem procurados.");
            return;
        }

        for (int i = 0; i < tamanho; i++) {
            if (lista[i].equals(elemento)) {
                System.out.println("O elemento " + elemento + " existe na lista!");
                return;
            }
        }

        System.out.println("O elemento " + elemento + " não existe na lista.");
    }

    @Override
    public int removerTodas(String elemento) {
        if (elemento == null || estaVazia()) {
            return 0;
        }

        int removidos = 0;
        int i = 0;

        while (i < tamanho) {
            if (lista[i].equals(elemento)) {
                for (int j = i; j < tamanho - 1; j++) {
                    lista[j] = lista[j + 1];
                }

                lista[tamanho - 1] = null;
                tamanho--;
                removidos++;
            } else {
                i++;
            }
        }

        return removidos;
    }

    @Override
    public int contar() {
        return tamanho;
    }

    @Override
    public int adicionarVarios(String[] elementos) {
        if (elementos == null) {
            return 0;
        }

        int adicionados = 0;

        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null && !estaCheia()) {
                lista[tamanho] = elementos[i];
                tamanho++;
                adicionados++;
            }
        }

        return adicionados;
    }

    @Override
    public String obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            return null;
        }

        return lista[indice];
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        if (elemento == null) {
            return false;
        }

        if (indice < 0 || indice > tamanho) {
            return false;
        }

        if (estaCheia()) {
            return false;
        }

        for (int i = tamanho; i > indice; i--) {
            lista[i] = lista[i - 1];
        }

        lista[indice] = elemento;
        tamanho++;
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            return null;
        }

        String removido = lista[indice];

        for (int i = indice; i < tamanho - 1; i++) {
            lista[i] = lista[i + 1];
        }

        lista[tamanho - 1] = null;
        tamanho--;

        return removido;
    }

    @Override
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            lista[i] = null;
        }

        tamanho = 0;
    }

    @Override
    public int ultimoIndiceDe(String elemento) {
        if (elemento == null) {
            return -1;
        }

        for (int i = tamanho - 1; i >= 0; i--) {
            if (lista[i].equals(elemento)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        if (elemento == null) {
            return 0;
        }

        int contador = 0;

        for (int i = 0; i < tamanho; i++) {
            if (lista[i].equals(elemento)) {
                contador++;
            }
        }

        return contador;
    }

    @Override
    public int substituir(String antigo, String novo) {
        if (antigo == null || novo == null) {
            return 0;
        }

        int substituicoes = 0;

        for (int i = 0; i < tamanho; i++) {
            if (lista[i].equals(antigo)) {
                lista[i] = novo;
                substituicoes++;
            }
        }

        return substituicoes;
    }
}