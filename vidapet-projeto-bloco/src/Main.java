package vidapet;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		// Dados simples em memória usando apenas tipos primitivos e arrays (sem OO)
		String[] nomesAnimais = new String[10];
		String[] especiesAnimais = new String[10];
		int[] idadesAnimais = new int[10];
		String[] tutoresAnimais = new String[10];
		int totalAnimais = 0;

		String[] nomesVets = new String[5];
		String[] crmvsVets = new String[5];
		int totalVets = 0;

		// Dados da agenda de consultas (até 20 consultas no protótipo inicial)
		String[] consultaAnimal = new String[20];
		String[] consultaCrmvVet = new String[20];
		int[] consultaDiaSemana = new int[20]; // 1=Seg, 2=Ter, 3=Qua, 4=Qui, 5=Sex
		int[] consultaHora = new int[20];      // ex: 8 a 17
		int[] consultaMinuto = new int[20];    // 0 ou 30
		int[] consultaStatus = new int[20];    // 1=Agendada, 2=Realizada, 3=Cancelada
		String[] consultaObs = new String[20];
		int totalConsultas = 0;

		// Pré-cadastro básico para facilitar os testes na execução
		nomesAnimais[0] = "Thor";
		especiesAnimais[0] = "Cão";
		idadesAnimais[0] = 4;
		tutoresAnimais[0] = "Lucas Almeida";
		totalAnimais = 1;

		nomesVets[0] = "Dra. Camila";
		crmvsVets[0] = "CRMV-1020";
		totalVets = 1;

		int opcao = -1;

		while (opcao != 0) {
			System.out.println("\n=== SISTEMA VIDAPET (PROTÓTIPO TP1) ===");
			System.out.println("1 - Cadastrar Animal");
			System.out.println("2 - Cadastrar Veterinário");
			System.out.println("3 - Agendar Consulta");
			System.out.println("4 - Cancelar Consulta");
			System.out.println("5 - Registrar Consulta Realizada (Veterinário)");
			System.out.println("6 - Listar Agenda");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = entrada.nextInt();
			entrada.nextLine();

			switch (opcao) {
			case 1:
				if (totalAnimais >= nomesAnimais.length) {
					System.out.println("Limite de cadastro atingido.");
					break;
				}
				System.out.print("Nome do animal: ");
				String nomePet = entrada.nextLine();

				System.out.print("Espécie (1 - Cão | 2 - Gato): ");
				int tipoEspecie = entrada.nextInt();
				entrada.nextLine();

				if (tipoEspecie != 1 && tipoEspecie != 2) {
					System.out.println("Espécie inválida! A clínica atende apenas cães e gatos.");
					break;
				}

				System.out.print("Idade do animal (em anos): ");
				int idadePet = entrada.nextInt();
				entrada.nextLine();

				System.out.print("Nome do tutor: ");
				String tutorPet = entrada.nextLine();

				nomesAnimais[totalAnimais] = nomePet;
				especiesAnimais[totalAnimais] = (tipoEspecie == 1) ? "Cão" : "Gato";
				idadesAnimais[totalAnimais] = idadePet;
				tutoresAnimais[totalAnimais] = tutorPet;
				totalAnimais++;

				System.out.println("Animal cadastrado com sucesso!");
				break;

			case 2:
				if (totalVets >= nomesVets.length) {
					System.out.println("Limite de veterinários atingido.");
					break;
				}
				System.out.print("Nome do veterinário: ");
				String nomeVet = entrada.nextLine();

				System.out.print("CRMV: ");
				String crmv = entrada.nextLine();

				nomesVets[totalVets] = nomeVet;
				crmvsVets[totalVets] = crmv;
				totalVets++;

				System.out.println("Veterinário cadastrado com sucesso!");
				break;

			case 3:
				if (totalAnimais == 0 || totalVets == 0) {
					System.out.println("Cadastre ao menos um animal e um veterinário antes de agendar.");
					break;
				}

				System.out.print("Nome do animal: ");
				String petBusca = entrada.nextLine();

				System.out.print("CRMV do veterinário: ");
				String crmvBusca = entrada.nextLine();

				// Verifica se o veterinário existe
				boolean vetExiste = false;
				for (int i = 0; i < totalVets; i++) {
					if (crmvsVets[i].equalsIgnoreCase(crmvBusca)) {
						vetExiste = true;
						break;
					}
				}
				if (!vetExiste) {
					System.out.println("Veterinário não encontrado.");
					break;
				}

				System.out.print("Dia da semana (1-Seg, 2-Ter, 3-Qua, 4-Qui, 5-Sex, 6-Sáb, 7-Dom): ");
				int dia = entrada.nextInt();

				System.out.print("Hora de início (8 a 17): ");
				int hora = entrada.nextInt();

				System.out.print("Minuto de início (0 ou 30): ");
				int minuto = entrada.nextInt();
				entrada.nextLine();

				// Regra 1: Segunda a sexta, das 08:00 às 18:00 (último início às 17:30)
				boolean diaValido = (dia >= 1 && dia <= 5);
				boolean minutoValido = (minuto == 0 || minuto == 30);
				boolean horarioValido = (hora >= 8 && hora <= 17) && minutoValido;

				if (!diaValido || !horarioValido) {
					System.out.println("Horário inválido! Atendimento somente de seg a sex, das 08:00 às 17:30 (duração 30 min).");
					break;
				}

				System.out.print("A data informada já passou? (1 - Sim | 2 - Não): ");
				int dataPassada = entrada.nextInt();
				entrada.nextLine();

				if (dataPassada == 1) {
					System.out.println("Não é permitido agendar em datas que já passaram.");
					break;
				}

				// Regra 2: Conflito de horário para o mesmo veterinário em consultas agendadas
				boolean conflito = false;
				for (int i = 0; i < totalConsultas; i++) {
					if (consultaStatus[i] == 1
							&& consultaCrmvVet[i].equalsIgnoreCase(crmvBusca)
							&& consultaDiaSemana[i] == dia
							&& consultaHora[i] == hora
							&& consultaMinuto[i] == minuto) {
						conflito = true;
						break;
					}
				}

				if (conflito) {
					System.out.println("Conflito de agenda! Esse veterinário já tem consulta agendada nesse horário.");
					break;
				}

				consultaAnimal[totalConsultas] = petBusca;
				consultaCrmvVet[totalConsultas] = crmvBusca;
				consultaDiaSemana[totalConsultas] = dia;
				consultaHora[totalConsultas] = hora;
				consultaMinuto[totalConsultas] = minuto;
				consultaStatus[totalConsultas] = 1; // Agendada
				consultaObs[totalConsultas] = "";
				totalConsultas++;

				System.out.println("Consulta agendada com sucesso (duração: 30 minutos)!");
				break;

			case 4:
				System.out.print("Informe o índice da consulta para cancelar (0 a " + (totalConsultas - 1) + "): ");
				int idxCancelar = entrada.nextInt();
				entrada.nextLine();

				if (idxCancelar < 0 || idxCancelar >= totalConsultas) {
					System.out.println("Consulta inexistente.");
					break;
				}

				// Regra 4: Só pode cancelar se estiver Agendada (status == 1)
				if (consultaStatus[idxCancelar] != 1) {
					System.out.println("Operação negada! Apenas consultas com status Agendada podem ser canceladas.");
					break;
				}

				consultaStatus[idxCancelar] = 3; // Cancelada
				System.out.println("Consulta cancelada com sucesso.");
				break;

			case 5:
				System.out.print("Informe o índice da consulta para finalizar (0 a " + (totalConsultas - 1) + "): ");
				int idxFinalizar = entrada.nextInt();
				entrada.nextLine();

				if (idxFinalizar < 0 || idxFinalizar >= totalConsultas) {
					System.out.println("Consulta inexistente.");
					break;
				}

				System.out.print("Digite seu CRMV para confirmar: ");
				String crmvInformado = entrada.nextLine();

				// Regra 5: Somente agendadas e apenas pelo veterinário da consulta
				if (!consultaCrmvVet[idxFinalizar].equalsIgnoreCase(crmvInformado)) {
					System.out.println("Acesso negado! Apenas o veterinário responsável pela consulta pode finalizá-la.");
					break;
				}

				if (consultaStatus[idxFinalizar] != 1) {
					System.out.println("Operação negada! Apenas consultas agendadas podem ser marcadas como realizadas.");
					break;
				}

				System.out.print("Observações do atendimento: ");
				String obs = entrada.nextLine();

				consultaStatus[idxFinalizar] = 2; // Realizada
				consultaObs[idxFinalizar] = obs;
				System.out.println("Consulta marcada como REALIZADA!");
				break;

			case 6:
				if (totalConsultas == 0) {
					System.out.println("Nenhuma consulta registrada.");
					break;
				}

				for (int i = 0; i < totalConsultas; i++) {
					String textoStatus = (consultaStatus[i] == 1) ? "Agendada"
							: (consultaStatus[i] == 2 ? "Realizada" : "Cancelada");
					String minFormatado = (consultaMinuto[i] == 0) ? "00" : "30";

					System.out.println("[" + i + "] Pet: " + consultaAnimal[i]
							+ " | Vet CRMV: " + consultaCrmvVet[i]
							+ " | Dia: " + consultaDiaSemana[i]
							+ " às " + consultaHora[i] + ":" + minFormatado
							+ " | Status: " + textoStatus
							+ (consultaObs[i].isEmpty() ? "" : " | Obs: " + consultaObs[i]));
				}
				break;

			case 0:
				System.out.println("Encerrando o sistema VidaPet...");
				break;

			default:
				System.out.println("Opção inválida.");
				break;
			}
		}

		entrada.close();
	}
}