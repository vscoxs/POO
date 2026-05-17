package listas;

import java.util.Scanner;

public class Lista2 {

 public static void main(String[] args) {
  // TODO Auto-generated method stub

  
// CONDICIONAIS

// Dicas Gerais
// 1. Ler dados → Scanner
// 2. Processar regras → if, else, switch
// 3. Exibir resultado → System.out.println()
  
// ----------------------------------------------------------
  
// Nível 1 — Básico
  
  
  // Exercício 1 - Número positivo, negativo ou zero
  
  Scanner ex1 = new Scanner(System.in);
  
  System.out.print("Número: ");
  
  int numeroex1 = ex1.nextInt();
  
  if (numeroex1 > 0) {
   System.out.println("Positivo");
  } else if (numeroex1 < 0) {
   System.out.println("Negativo");
  } else {
   System.out.println("Zero");
  }
	ex1.close();
  
  // Exercício 2 - Par ou ímpar
  
//  Scanner ex2 = new Scanner(System.in);
//  
//  System.out.print("Número: ");
//  
//  int numeroex2 = ex2.nextInt();
//  
//  if (numeroex2 % 2 == 0) {
//   System.out.println("O número " + numeroex2 + " é par" );
//  }
//  else {
//   System.out.println("O número " + numeroex2 + " é ímpar" );
//  }
//	ex2.close();

  // Exercício 3 - Maior de idade
  
//  Scanner ex3 = new Scanner(System.in);
//  
//  System.out.print("Idade: ");
//  
//  int idade = ex3.nextInt();
//  
//  if (idade >= 18) {
//   System.out.println("Maior de idade");
//  }
//  else {
//   System.out.println("Menor de idade");
//  }
//	ex3.close();

  // Exercício 4 - Maior número
  
//  Scanner ex4 = new Scanner(System.in);
//  
//     System.out.print("Digite o primeiro número: ");
//     int num1 = ex4.nextInt();
// 
//     System.out.print("Digite o segundo número: ");
//     int num2 = ex4.nextInt();
//
//     
//  if (num1 > num2) {
//   System.out.println(num1 + " > " + num2);
//  }
//  else if (num2 > num1) {
//   System.out.println(num2 + " > " + num1);
//  } else {
//   System.out.println("Os números são iguais");
//  }
//	ex4.close();
  
  // Exercício 5 - Número dentro de intervalo

//  Scanner ex5 = new Scanner(System.in);
//  
//  System.out.print("Número: ");
//  
//  int numeroex5 = ex5.nextInt();
//  
//  if (numeroex5 >= 10 && numeroex5 <= 50) {
//   System.out.println("Dentro do intervalo");
//  }
//  else {
//   System.out.println("Fora do intervalo");
//  }
//	ex5.close();
  
// ----------------------------------------------------------
   
// Nível 2 — Intermediário
  
  // Exercício 6 - Classificação por idade
  
//  Scanner ex6 = new Scanner(System.in);
//  
//  System.out.print("Idade: ");
//  
//  int idade6 = ex6.nextInt();
//  
//  if (idade6 >= 0 && idade6 <= 12) {
//   System.out.println("Criança");
//  } else if (idade6 >= 13 && idade6 <= 17) {
//   System.out.println("Adolescente");
//  } else if (idade6 >= 18 && idade6 <= 59) {
//   System.out.println("Adulto");
//  } else {
//   System.out.println("Idoso");
//  }
//	ex6.close();
  
  // Exercício 7 - Média Aluno
	 
//	 Scanner ex7 = new Scanner(System.in);
//	  
//	 System.out.print("Digite a primeira nota: ");
//	 int nota1 = ex7.nextInt();
//
//	 System.out.print("Digite a segunda nota: ");
//	 int nota2 = ex7.nextInt();
//
//	 int media = (nota1 + nota2) / 2;
//	 
//	 if (media >= 6) {
//		  System.out.println("Aprovado");
//	  }
//	  else if (media >= 4) {
//		  System.out.println("Recuperação");
//	  } else {
//		  System.out.println("Reprovado");
//	  }
//	 ex7.close();

  // Exercício 8 - Maior de três números
	  
//	 Scanner ex8 = new Scanner(System.in);
//  
//	 System.out.print("Digite o primeiro número: ");
//	 int num1 = ex8.nextInt();
//
//	 System.out.print("Digite o segundo número: ");
//	 int num2 = ex8.nextInt();
//	 
//	 System.out.print("Digite o terceiro número: ");
//	 int num3 = ex8.nextInt();
//	 
//	 if (num1 > num2) {
//		 if (num1 > num3) {
//			 System.out.println(num1);
//		 }
//		 else {
//			 System.out.println(num3);
//		 }
//	 } else if (num2 > num3) {
//		 System.out.println(num2);
//	 } else {
//		 System.out.println(num3);
//	 }
//	 ex8.close();
	 
  // Exercício 9 - Login simples
	 
//	 Scanner ex9 = new Scanner(System.in);
//	  
//	 System.out.print("Login: ");
//	 String log = ex9.nextLine();
//
//	 System.out.print("Senha: ");
//	 String senha = ex9.nextLine();
//	 
//	 if (log.equals("admin") && senha.equals("1234")) {
//	 System.out.println("Permitido");
//	 } else {
//	 System.out.println("Negado");
//	 }
//	 ex9.close();

  // Exercício 10 - Desconto em compra

//	 Scanner ex10 = new Scanner(System.in);
//	  
//	 System.out.print("Valor da compra: ");
//	 double valor = ex10.nextDouble();
//	 
//	 double desconto = valor * 0.1;
//	 
//	 if (valor >= 100) {
//		 System.out.println("Sua compra deu: " + (valor - desconto) + "R$");
//	 } else {
//		 System.out.println("Sua compra deu: " + valor + "R$");
//	 }

// ----------------------------------------------------------

// Nível 3 — Intermediário/Avançado


//	 Exercício 11 - Calculadora com switch
	 
//	 Scanner ex11 = new Scanner(System.in);
//
//   System.out.print("Digite o primeiro número: ");
//   double num1 = ex11.nextDouble();
//     
//   System.out.print("Selecione a operação (+, -, *, /): ");
//   String operacao = ex11.next();
//     
//   System.out.print("Digite o segundo número: ");
//   double num2 = ex11.nextDouble();
//
//   switch (operacao) {
//
//   case "+":
//       System.out.println("Resultado: " + (num1 + num2));
//       break;
//
//   case "-":
//       System.out.println("Resultado: " + (num1 - num2));
//       break;
//
//   case "*":
//       System.out.println("Resultado: " + (num1 * num2));
//       break;
//
//   case "/":
//    if (num2 != 0) {
//       System.out.println("Resultado: " + (num1 / num2));
//    } else {
//    	 System.out.println("Divisão por zero não é possível");
//    	}
//    break;
//
//    }
//
//    ex11.close();
	 
//	 Exercício 12 - Dia da semana
	 
//	 Scanner ex12 = new Scanner(System.in);
//	 
//	 System.out.print("Dia da Semana: ");
//	 int dia = ex12.nextInt();
//	 
//     switch (dia) {
//
//     case 1:
//         System.out.println("Domingo");
//         break;
//
//     case 2:
//         System.out.println("Segunda");
//         break;
//
//     case 3:
//         System.out.println("Terça");
//         break;
//
//     case 4:
//         System.out.println("Quarta");
//         break;
//
//     case 5:
//         System.out.println("Quinta");
//         break;
//
//     case 6:
//         System.out.println("Sexta");
//         break;
//
//     case 7:
//         System.out.println("Sábado");
//         break;
//
//     default:
//         System.out.println("Dia inválido");
//     }
//
//     ex12.close();


//	 Exercício 13 - Ano bissexto

//	 Scanner ex13 = new Scanner(System.in);
//	 
//	 System.out.print("Ano: ");
//	 int ano = ex13.nextInt();
//	 
//	 if (ano % 4 == 0 && ano % 100 != 0) {
//		 System.out.println("O ano de " + ano + " é bissexto");
//	 } else if (ano % 400 == 0) {
//		 System.out.println("O ano de " + ano + " é bissexto");
//	 } else {
//		 System.out.println("O ano de " + ano + " NÃO É bissexto");
//	 }
//	 
//	 ex13.close();
	 
//	 Exercício 14 - Tipo de triângulo
	 
//	 Scanner ex14 = new Scanner(System.in);
//	 
//	 System.out.print("Lado 1: ");
//	 double lado1 = ex14.nextDouble();
//	 
//	 System.out.print("Lado 2: ");
//	 double lado2 = ex14.nextDouble();
//	 
//	 System.out.print("Lado 3: ");
//	 double lado3 = ex14.nextDouble();
//	 
//	 if (lado1 != 0.0 && lado2 != 0.0 && lado3 != 0.0) {
//		 if (lado1 == lado2 && lado1 == lado3) {
//			 System.out.println("Triângulo Equilátero");
//			 } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
//				 System.out.println("Triângulo Isósceles");
//			 } else {
//			 System.out.println("Triângulo Escaleno");
//			 }
//	 } else {
//		 System.out.println("Isso não é uma forma");
//	 }
//	 
//	 ex14.close();
	 
//	 Exercício 15 - IMC (Índice de Massa Corporal)

//	 Scanner ex15 = new Scanner(System.in);
//	 
//	 System.out.print("Peso: ");
//	 double peso = ex15.nextDouble();
//	 
//	 System.out.print("Altura: ");
//	 double altura = ex15.nextDouble();
//	 
//	 double imc = peso / (altura*altura);
//	 
//	 if (imc < 18.5) {
//		 System.out.println("Abaixo do peso");
//	 } else if (imc < 24.9) {
//		 System.out.println("Normal");
//	 } else if (imc < 29.9) {
//		 System.out.println("Sobrepeso");
//	 } else {
//		 System.out.println("Obesidade");
//	 }
//	
//	 ex15.close();
	 

// ----------------------------------------------------------

// Nível 4 — Avançado (Desafios)

//	 Exercício 16 - Caixa eletrônico
// 	 Complicado demais não entendi rs
	 
//	 Exercício 17 - Login com tentativas
	 
//	 Scanner ex17 = new Scanner(System.in);
//
//	 String login = "admin";
//	 String senha = "1234";
//	 
//	 int tent;
//	 
//	 for (tent = 1; tent <= 3; tent++) {
//	 
//	 System.out.print("Login: ");
//	 String loginTyped = ex17.nextLine();
//	 
//	 System.out.print("Senha: ");
//	 String senhaTyped = ex17.nextLine();
//	 
//		 if (loginTyped.equals(login) && senhaTyped.equals(senha)) {
//			 System.out.println("Acesso permitido");
//			 break;
//			 } else {
//			 System.out.println("Dados incorretos");
//			 }
//	 }
//	 if (tent > 3) {
//	 System.out.println("Conta bloqueada");
//	 }
//     ex17.close();
     
//	 Exercício 18 - Menu interativo
	 
//	 Scanner ex18 = new Scanner(System.in);
//	 
//	 while (true) {
//		 
//	 System.out.println("1 - Somar");
//	 System.out.println("2 - Subtrair");
//	 System.out.println("3 - Sair");
// 
//	 System.out.print("Selecione uma opção: ");
//	 int opcao = ex18.nextInt();
//     
//	 switch (opcao) {
//	 
//	 case 1:
//		 
//		 System.out.print("Digite o primeiro número: ");
//		 double num1 = ex18.nextDouble(); 
//		 
//		 System.out.print("Digite o segundo número: ");
//	     double num2 = ex18.nextDouble();
//	     
//	     System.out.println("Soma = " + (num1 + num2));
//	     break;
//	     
//	 case 2:
//		 
//		 System.out.print("Digite o primeiro número: ");
//		 num1 = ex18.nextDouble(); 
//		 
//		 System.out.print("Digite o segundo número: ");
//	     num2 = ex18.nextDouble();
//	     
//	     System.out.println("Subtração = " + (num1 - num2));
//	     break;
//	     
//	 case 3:
//		 System.out.println("Você saiu");
//		 ex18.close();
//		 return;
//	 
//	 default:
//         System.out.println("Opção inválida");
//	 }
//	 
//	}
	 
//	 Exercício 19 - Classificação de temperatura
	 
//	 Scanner ex19 = new Scanner(System.in);
//  
//	 System.out.print("Temperatura: ");
//	 double temp = ex19.nextDouble();
//	 
//	 if (temp > 25) {
//			 System.out.println("Quente");
//	 } else if (temp >= 15) {
//		 System.out.println("Agradável");
//	 } else {
//		 System.out.println("Frio");
//	 }
//	 ex19.close();
	 
//	 Exercício 20 - Sistema de imposto
	 
//	 Scanner ex20 = new Scanner(System.in);
//  
//	 System.out.print("Salário: ");
//	 double salario = ex20.nextDouble();
//	 
//	 if (salario <= 2000) {
//			 System.out.println("Isento");
//	 } else if (salario <= 5000) {
//		 System.out.println("Você deve pagar " + (salario * 0.1) + " de imposto");
//	 } else {
//		 System.out.println("Você deve pagar " + (salario * 0.2) + " de imposto");
//	 }
//	 
//	 ex20.close();

// ----------------------------------------------------------

// Desafio Extra (Nível Projeto)

//	 Exercício 21 - Sistema completo (mini-projeto)

  
 }

}
 