void main() {
    int[] v1 = { 42, 7, 42, 13 };
    int[] t1 = { 2, 3, 1, 1 };
    int[] a = expandeBlocos(v1, t1);
    IO.println(Arrays.toString(a)); // Deve imprimir [42, 42, 7, 7, 7, 42, 13]
    int[] v2 = { 5 };
    int[] t2 = { 4 };
    int[] b = expandeBlocos(v2, t2);
    IO.println(Arrays.toString(b)); // Deve imprimir [5, 5, 5, 5]
    int[] v3 = { 9, 4, 9 };
    int[] t3 = { 1, 3, 2 };
    int[] c = expandeBlocos(v3, t3);
    IO.println(Arrays.toString(c)); // Deve imprimir [9, 4, 4, 4, 9, 9]
}

int[] expandeBlocos(int[] valores, int[] tamanhos) {
    int tamanho = 0;
    for (int i = 0; i < tamanhos.length; i++) {
        tamanho += tamanhos[i];
    }
    int[] listaOriginal = new int[tamanho];
    int posicao = 0;
    for (int i = 0; i < valores.length; i++) {
        for (int j = 0; j < tamanhos[i]; j++) {
            listaOriginal[posicao] = valores[i];
            posicao++;
        }
    }
    return listaOriginal;
}
