public class Jornada {
    // Contador estático para gerar IDs únicos automaticamente
    private static int gerarId = 1;
    private int id;
    private int dia;
    private double nrHorasTrabalhadas;
    
    public Jornada(int dia, double nrHorasTrabalhadas) {
        this.id = gerarId++;
        this.dia = dia;
        this.nrHorasTrabalhadas = nrHorasTrabalhadas;
    }

    public int getId() { 
        return id; 
    }
    
    public int getDia() { 
        return dia; 
    }
    
    public double getNrHorasTrabalhadas() {
        return nrHorasTrabalhadas; 
    }
}