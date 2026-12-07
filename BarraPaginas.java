void main() {
    int total = Integer.parseInt(IO.readln("Entre com o total de páginas: "));
    int atual = Integer.parseInt(IO.readln("Entre com a página atual: "));
    int p0 = primeiraPagina(atual, total);
    int p1 = ultimaPagina(atual, total);
    for (int i = p0; i <= p1; i++) {
        if (i == atual) {
            IO.print("[" + i + "] ");
        } else {
        IO.print(i + " ");
        }
    }
    IO.println();
}

int primeiraPagina(int atual, int total) {
    if (atual <= 3) {
        return 1;
    } else if (atual >= total - 2) {
        return total - 4;
    } else {
        return atual - 2;
    }
}

int ultimaPagina(int atual, int total) {
    return primeiraPagina(atual, total) + 4;
}