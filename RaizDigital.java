void main() {
    int numero = Integer.parseInt(IO.readln("Entre com um inteiro positivo: "));
    int persistencia = 0;
    IO.print(numero);
    while (numero >= 10) {
        IO.print(" -> ");
        IO.print(somaDigitos(numero));
        numero = somaDigitos(numero);
        persistencia++;
    }
    IO.println();
    IO.println("Persistência aditiva: " + persistencia);
    IO.println("Raiz digital: " + numero);
}

int somaDigitos(int numero) {
    int soma = 0;
    while (numero > 0) {
        soma += numero % 10;
        numero /= 10;
    }
    return soma;
}