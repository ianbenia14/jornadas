import java.util.ArrayList;
import java.util.List;

public class FrequenciaMensal implements IFrequencia {
    private int id;
    private String nomeFuncionario;
    private String mesAno;
    private double salarioHora;
    private double salarioMensal;
    private boolean ativo;
    private List<Jornada> jornadas;
    
    // Contador estático para gerar IDs únicos automaticamente
    private static int contadorId = 1;
    
    public FrequenciaMensal(String nomeFuncionario, String mesAno, double salarioHora) {
        this.id = contadorId++;
        this.nomeFuncionario = nomeFuncionario;
        this.mesAno = mesAno;
        this.salarioHora = salarioHora;
        this.salarioMensal = 0.0;
        this.ativo = true;
        this.jornadas = new ArrayList<>();
    }
    
    // Calcula o salário de uma jornada específica (salário/hora * horas * 1.2)
    @Override
    public double calcularSalarioDaJornada(Jornada jornada) {
        return jornada.getNrHorasTrabalhadas() * salarioHora * 1.2;
    } 
    
    // Insere uma nova jornada e atualiza o salário mensal
    public boolean inserirJornada(int dia, double nrHorasTrabalhadas) {
        if (ativo) {
            Jornada novaJornada = new Jornada(dia, nrHorasTrabalhadas);
            jornadas.add(novaJornada);
            
            double salarioDaJornada = calcularSalarioDaJornada(novaJornada);
            salarioMensal += salarioDaJornada;
            
            return true;
        }

        return false;
    }
    
    // Remove uma jornada pelo ID e atualiza o salário mensal
    public boolean removerJornada(int idJornada) {
        if (ativo) {
            for (Jornada jornada : jornadas) {
                if (jornada.getId() == idJornada) {
                    double salarioDaJornada = calcularSalarioDaJornada(jornada);
                    salarioMensal -= salarioDaJornada;
                    jornadas.remove(jornada);
                    
                    return true;
                }
            }
        }
        
        return false;
    }
    
    // Inativa a frequência mensal (impede inserções/remoções futuras)
    public boolean inativar() {
        if (ativo) {
            ativo = false;
            return true;
        }
        
        return false;
    }
    
    public int getId() {
        return id;
    }
    
    public String getNomeFuncionario() {
        return nomeFuncionario;
    }
    
    public String getMesAno() {
        return mesAno;
    }
    
    public double getSalarioHora() {
        return salarioHora;
    }
    
    public double getSalarioMensal() {
        return salarioMensal;
    }
    
    public boolean isAtivo() {
        return ativo;
    }
    
    public List<Jornada> getJornadas() {
        return jornadas;
    }
}