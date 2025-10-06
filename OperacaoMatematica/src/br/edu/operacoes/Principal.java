package br.edu.operacoes;

public class Principal {

	public static void main(String[] args) {
		//Instanciando as operações
		Soma soma = new Soma();
        Divisao divisao = new Divisao();
        
        // Testando a operação de soma
        System.out.println("=== TESTE DE SOMA ===");
        double resultadoSoma = soma.calcular(10, 5);
        System.out.println("Resultado da soma: " + resultadoSoma);
        
        System.out.println("\n=== TESTE DE DIVISÃO ===");
        
        // Teste 1: Divisão normal
        try {
            double resultadoDivisao1 = divisao.calcular(10, 2);
            System.out.println("Resultado da divisão (10/2): " + resultadoDivisao1);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        // Teste 2: Divisão por zero (deve lançar exceção)
        try {
            double resultadoDivisao2 = divisao.calcular(10, 0);
            System.out.println("Resultado da divisão (10/0): " + resultadoDivisao2);
        } catch (DivisaoPorZeroException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro genérico: " + e.getMessage());
        }
        
        // Teste 3: Outra divisão normal
        try {
            double resultadoDivisao3 = divisao.calcular(15, 3);
            System.out.println("Resultado da divisão (15/3): " + resultadoDivisao3);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        System.out.println("\n=== FIM DOS TESTES ===");
    }
}