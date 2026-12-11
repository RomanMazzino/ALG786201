void main() {
     int[] i1 = { 1, 7, 10 };
     int[] f1 = { 3, 8, 13 };
     int[] a = expandeIntervalos(i1, f1);
     IO.println(Arrays.toString(a)); // Deve imprimir [1, 2, 3, 7, 8, 10, 11, 12, 13]
     int[] i2 = { 5 };
     int[] f2 = { 9 };
     int[] b = expandeIntervalos(i2, f2);
     IO.println(Arrays.toString(b)); // Deve imprimir [5, 6, 7, 8, 9]
     int[] i3 = { 2, 6, 9 };
     int[] f3 = { 3, 6, 11 };
     int[] c = expandeIntervalos(i3, f3);
     IO.println(Arrays.toString(c)); // Deve imprimir [2, 3, 6, 9, 10, 11]
}

int[] expandeIntervalos(int[] inicios, int[] finais) {
    int paginasTotais = 0;
    for (int i = 0; i < finais.length; i++) {
        paginasTotais += finais [i] - inicios[i] + 1;
    }
    int[] totalPaginas = new int[paginasTotais];
    int posicao = 0;
    for (int i = 0; i < inicios.length; i++) {
        for (int pagina = inicios[i]; pagina <= finais[i]; pagina++) {
            totalPaginas[posicao] = pagina;
            posicao++;
        }
    }
    return totalPaginas;
}
