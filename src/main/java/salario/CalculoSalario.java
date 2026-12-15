package salario;

public final class CalculoSalario {

    // 7 horas por 6 dias a la semana, unas 180 horas al mes
    static final double HORAS_MES = 180;

    private CalculoSalario() {
    }

    public static double valorHora(double salarioBase) {
        return salarioBase / HORAS_MES;
    }

    // Extra diurna +25 %, extra nocturna y festiva +75 %
    public static double total(double salarioBase, double auxilio, double extraDiurnas, double extraNocturnas, double festivas) {
        double hora = valorHora(salarioBase);
        return salarioBase + auxilio + extraDiurnas * hora * 1.25 + extraNocturnas * hora * 1.75 + festivas * hora * 1.75;
    }
}
