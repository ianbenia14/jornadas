public class FrequenciaMensalDiferenciada extends FrequenciaMensal {
    private int minutosHorasDiferenciadas;
    
    // Construtor que chama o construtor da classe pai e inicializa o atributo específico
    public FrequenciaMensalDiferenciada(String nomeFuncionario, String mesAno, double salarioHora, int minutosHorasDiferenciadas) {
        super(nomeFuncionario, mesAno, salarioHora);
        this.minutosHorasDiferenciadas = minutosHorasDiferenciadas;
    }
    
    // Sobrescreve o cálculo do salário considerando minutos ao invés de horas padrão
    @Override
    public double calcularSalarioDaJornada(Jornada jornada) {
        return jornada.getNrHorasTrabalhadas() / minutosHorasDiferenciadas * getSalarioHora() * 1.2;
    }
    
    public int getMinutosHorasDiferenciadas() {
        return minutosHorasDiferenciadas;
    }
}