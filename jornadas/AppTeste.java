public class AppTeste {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE FREQUÊNCIA MENSAL ===\n");
        
        // Instanciar objetos
        System.out.println("--- Criando objetos ---");
        FrequenciaMensal freq1 = new FrequenciaMensal("João Silva", "01/2025", 50.0);
        FrequenciaMensalDiferenciada freq2 = new FrequenciaMensalDiferenciada("Maria Santos", "01/2025", 60.0, 52);
        
        System.out.println("✓ FrequenciaMensal criada: " + freq1.getNomeFuncionario());
        System.out.println("✓ FrequenciaMensalDiferenciada criada: " + freq2.getNomeFuncionario());
        System.out.println();
        
        // Inserir 3 jornadas no objeto FrequenciaMensal
        System.out.println("--- Inserindo 3 jornadas ---");
        
        boolean resultado1 = freq1.inserirJornada(1, 8.0);
        if (resultado1) {
            System.out.println("✓ Jornada 1 inserida com sucesso! (Dia 1, 8 horas)");
        } else {
            System.out.println("✗ Erro ao inserir jornada 1");
        }
        
        boolean resultado2 = freq1.inserirJornada(2, 7.5);
        if (resultado2) {
            System.out.println("✓ Jornada 2 inserida com sucesso! (Dia 2, 7.5 horas)");
        } else {
            System.out.println("✗ Erro ao inserir jornada 2");
        }
        
        boolean resultado3 = freq1.inserirJornada(3, 8.0);
        if (resultado3) {
            System.out.println("✓ Jornada 3 inserida com sucesso! (Dia 3, 8 horas)");
        } else {
            System.out.println("✗ Erro ao inserir jornada 3");
        }
        System.out.println();
        
        // Remover a 2ª jornada inserida
        System.out.println("--- Removendo a 2ª jornada ---");
        
        // Precisamos descobrir o ID da 2ª jornada
        int idSegundaJornada = freq1.getJornadas().get(1).getId();
        
        boolean resultadoRemocao = freq1.removerJornada(idSegundaJornada);
        if (resultadoRemocao) {
            System.out.println("✓ Jornada removida com sucesso! (ID: " + idSegundaJornada + ")");
        } else {
            System.out.println("✗ Erro ao remover jornada");
        }
        System.out.println();
        
        // Finalizar (inativar) a FrequenciaMensal
        System.out.println("--- Inativando a FrequenciaMensal ---");
        
        boolean resultadoInativacao = freq1.inativar();
        if (resultadoInativacao) {
            System.out.println("✓ FrequenciaMensal inativada com sucesso!");
        } else {
            System.out.println("✗ Erro ao inativar (já estava inativa)");
        }
        System.out.println();
        
        // Mostrar o objeto FrequenciaMensal
        System.out.println("--- Dados da FrequenciaMensal ---");
        System.out.println("ID: " + freq1.getId());
        System.out.println("Funcionário: " + freq1.getNomeFuncionario());
        System.out.println("Mês/Ano: " + freq1.getMesAno());
        System.out.println("Salário/Hora: R$ " + freq1.getSalarioHora());
        System.out.println("Salário Mensal Acumulado: R$ " + String.format("%.2f", freq1.getSalarioMensal()));
        System.out.println("Ativa: " + (freq1.isAtivo() ? "Sim" : "Não"));
        System.out.println("Número de jornadas: " + freq1.getJornadas().size());
        
        System.out.println("\nJornadas restantes:");
        for (Jornada jornada : freq1.getJornadas()) {
            System.out.println("  - ID: " + jornada.getId() + 
                             " | Dia: " + jornada.getDia() + 
                             " | Horas: " + jornada.getNrHorasTrabalhadas());
        }
        
        System.out.println("\n=== FIM DO TESTE ===");
    }
}