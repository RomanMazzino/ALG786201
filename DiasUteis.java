void main() {
    int diasMes = Integer.parseInt(IO.readln("Entre com o número de dias do mês: "));
    int diaAtual = Integer.parseInt(IO.readln("Entre com o dia da semana do dia 1: "));
    int diasUteis = 0;
    int primeiroDiaUtil = 0;
    int ultimoDiaUtil = 0;

    for (int i = 1; i <= diasMes; i++) {
        if (ehDiaUtil(diaAtual)) {
            diasUteis++;
        if (primeiroDiaUtil == 0) {
            primeiroDiaUtil = i;
        }
        ultimoDiaUtil = i;
        }
        diaAtual = proximoDiaDaSemana(diaAtual);
    }
    IO.println("Dias úteis: " + diasUteis + " (do dia " + primeiroDiaUtil + " ao dia " + ultimoDiaUtil + ")");
}

boolean ehDiaUtil(int dia) {
    return dia >= 2 && dia <= 6;
}

int proximoDiaDaSemana(int dia) {
    if (dia < 7) {
        dia += 1;
    } else {
        dia = 1;
    }
    return dia;
}