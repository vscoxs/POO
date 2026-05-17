package listas;

public class Lista1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	        // Exercício 1 — Nome e idade
	 
	 
	        String nome = "Victória";
	        int idade = 21;
	 
	        System.out.println("Meu nome é " + nome + " e tenho " + idade + " anos.");
	 
	 
	        // Exercício 2 — Soma de dois números
	 
	        int a = 15;
	        int b = 25;
	 
	        System.out.println("Resultado: " + a + b);
	 
	 
	        // Exercício 3 — Média de três números
	 
	        double n1 = 9.0;
	        double n2 = 8.0;
	        double n3 = 6.0;
	 
	        System.out.println("A média é: " + (n1 * n2 * n3) / 3);
	 
	 
	 
	        // Exercício 4 — Área de um retângulo
	 
	 
	        double largura = 5.0;
	        double altura = 8.0;
	        
	        System.out.println("A área é: " + largura * altura);
	 
	 
	        // Exercício 5 — Conversão de temperatura
	 
	        
	        double c = 18.0;
	        double f = (c * 9 / 5) + 32;
	        
	        System.out.println("Em Fahrenheit é: " + f);
	 
			
	        // Exercício 6 — Salário mensal
	        
	        
	        double salarioHora = 31.25;
	        int horasTrabalhadas = 8;
	        
	        System.out.println("O salário mensal é: " + (salarioHora * horasTrabalhadas) * 20);
	        
	        
	        // Exercício 7 — Antecessor e sucessor
	        
	        int numero = 8;
	        
	        System.out.println("Número: " + numero);
	        
	        int numeroAnt = --numero;
	        int numeroSuc = ++numero + 1;
	        
	 
	        System.out.println("Antecessor: " + numeroAnt);    
	        System.out.println("Sucessor: " + numeroSuc);
	        
	        
	        // Exercício 8 — Conversão de metros
	        
	        double metros = 11.40;
	        
	        System.out.println("O valor em centímetros é: " + metros * 100);
	        System.out.println("O valor em milímetros é: " + metros *1000);
	        
	        
	        // Exercício 9 — Troca de valores
	 
	        
	        int a1 = 5;
	        int b1 = 10;
	        
	        int x = a1;
	 
	        a1 = b1;
	        b1 = x;
	 
	        System.out.println("A: " + a1);
	        System.out.println("B: " + b1);
	 
	        
	        // Exercício 10 — Cálculo de idade
	 
	 
	        int anoNascimento = 2005;
	        int anoAtual = 2026;
	        int idade2 = anoAtual - anoNascimento;
	        
	        System.out.println("Idade:" + idade2);
	 
	        
	        // Desafio extra (opcional)
	        
	        String nomeProduto = "Canetas";
	        double preco = 1.99;
	        int qtd = 500;
	        
	        System.out.println("O valor total de " + nomeProduto + " é: " + preco * qtd);
	        
		}
		 
	}