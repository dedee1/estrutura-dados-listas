public class ListaDinamica implements ListaOperacoes {

    No inicio;
    int tamanho;

    public ListaDinamica() {
        this.inicio = null;
        this.tamanho = 0;
        System.out.println("Lista dinâmica criada com sucesso!");
    }

    public void adicionarElemento(String elemento) {
        if (elemento == null) {
            System.out.println("Não é permitido adicionar elemento nulo.");
            return;
        }

        No novoNo = new No(elemento);

        if (inicio == null) {
            inicio = novoNo;
        } else {
            No aux = inicio;

            while (aux.getProx() != null) {
                aux = aux.getProx();
            }

            aux.setProx(novoNo);
        }

        tamanho++;
        System.out.println("Elemento " + elemento + " adicionado com sucesso!");
    }

    public void exibir() {
        if (inicio == null) {
            System.out.println("Não existem elementos na lista dinâmica.");
            return;
        }

        No aux = inicio;
        int indice = 0;

        while (aux != null) {
            System.out.println("Lista[" + indice + "] = " + aux.getConteudo());
            aux = aux.getProx();
            indice++;
        }
    }

    public void removerElemento(String elemento) {
        if (elemento == null) {
            System.out.println("Elemento inválido.");
            return;
        }

        if (inicio == null) {
            System.out.println("Não há elementos a serem removidos.");
            return;
        }

        if (inicio.getConteudo().equals(elemento)) {
            inicio = inicio.getProx();
            tamanho--;
            System.out.println("Elemento " + elemento + " removido!");
            return;
        }

        No aux = inicio;

        while (aux.getProx() != null) {
            if (aux.getProx().getConteudo().equals(elemento)) {
                aux.setProx(aux.getProx().getProx());
                tamanho--;
                System.out.println("Elemento " + elemento + " removido!");
                return;
            }

            aux = aux.getProx();
        }

        System.out.println("Elemento " + elemento + " não existe na lista.");
    }

    public boolean procurarElemento(String elemento) {
        if (elemento == null) {
            return false;
        }

        No aux = inicio;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                return true;
            }

            aux = aux.getProx();
        }

        return false;
    }

    @Override
    public int removerTodas(String elemento) {
        if (elemento == null || inicio == null) {
            return 0;
        }

        int removidos = 0;

        while (inicio != null && inicio.getConteudo().equals(elemento)) {
            inicio = inicio.getProx();
            tamanho--;
            removidos++;
        }

        if (inicio == null) {
            return removidos;
        }

        No aux = inicio;

        while (aux.getProx() != null) {
            if (aux.getProx().getConteudo().equals(elemento)) {
                aux.setProx(aux.getProx().getProx());
                tamanho--;
                removidos++;
            } else {
                aux = aux.getProx();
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
            if (elementos[i] != null) {
                adicionarElemento(elementos[i]);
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

        No aux = inicio;
        int posicao = 0;

        while (aux != null) {
            if (posicao == indice) {
                return aux.getConteudo();
            }

            aux = aux.getProx();
            posicao++;
        }

        return null;
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        if (elemento == null) {
            return false;
        }

        if (indice < 0 || indice > tamanho) {
            return false;
        }

        No novoNo = new No(elemento);

        if (indice == 0) {
            novoNo.setProx(inicio);
            inicio = novoNo;
            tamanho++;
            return true;
        }

        No aux = inicio;
        int posicao = 0;

        while (aux != null && posicao < indice - 1) {
            aux = aux.getProx();
            posicao++;
        }

        if (aux == null) {
            return false;
        }

        novoNo.setProx(aux.getProx());
        aux.setProx(novoNo);
        tamanho++;
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        if (indice < 0 || indice >= tamanho || inicio == null) {
            return null;
        }

        if (indice == 0) {
            String removido = inicio.getConteudo();
            inicio = inicio.getProx();
            tamanho--;
            return removido;
        }

        No aux = inicio;
        int posicao = 0;

        while (aux.getProx() != null && posicao < indice - 1) {
            aux = aux.getProx();
            posicao++;
        }

        if (aux.getProx() == null) {
            return null;
        }

        String removido = aux.getProx().getConteudo();
        aux.setProx(aux.getProx().getProx());
        tamanho--;

        return removido;
    }

    @Override
    public void limpar() {
        inicio = null;
        tamanho = 0;
    }

    @Override
    public int ultimoIndiceDe(String elemento) {
        if (elemento == null) {
            return -1;
        }

        No aux = inicio;
        int indice = 0;
        int ultimo = -1;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                ultimo = indice;
            }

            aux = aux.getProx();
            indice++;
        }

        return ultimo;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        if (elemento == null) {
            return 0;
        }

        No aux = inicio;
        int contador = 0;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                contador++;
            }

            aux = aux.getProx();
            contador += 0;
        }

        return contador;
    }

    @Override
    public int substituir(String antigo, String novo) {
        if (antigo == null || novo == null) {
            return 0;
        }

        No aux = inicio;
        int substituicoes = 0;

        while (aux != null) {
            if (aux.getConteudo().equals(antigo)) {
                aux.setConteudo(novo);
                substituicoes++;
            }

            aux = aux.getProx();
        }

        return substituicoes;
    }
}