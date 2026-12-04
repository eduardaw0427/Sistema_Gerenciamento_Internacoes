package com.classes.main;

import java.util.Date;
import java.util.List;
import java.util.Scanner;
import com.classes.BO.*;
import com.classes.DAO.MySQL.*;
import com.classes.DTO.*;
import com.ENUM.CaraterInternacao;
import com.ENUM.FormaCusteio;
import com.classes.util.DataUtil;

public class InternacoesMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		EnderecoBO<Endereco> enderecoBO = new EnderecoBO<>(new EnderecoDAOMySQL());
		MedicoBO<Medico> medicoBO = new MedicoBO<>(new MedicoDAOMySQL());
		PacienteBO<Paciente> pacienteBO = new PacienteBO<>(new PacienteDAOMySQL());
		LeitoBO leitoBO = new LeitoBO(new LeitoDAOMySQL());
		InternacaoBO internacaoBO = new InternacaoBO(new InternacaoDAOMySQL());

		int opcao = -1;

		while (opcao != 0) {
			System.out.println("\n=======================================================");
			System.out.println("   SISTEMA DE GERENCIAMENTO DE INTERNAÇÕES HOSPITALARES");
			System.out.println("=======================================================");
			System.out.println("1 - Listar todos os pacientes cadastrados");
			System.out.println("2 - Cadastrar novo paciente");
			System.out.println("3 - Ver ocupação e disponibilidade de leitos");
			System.out.println("4 - Registrar nova internação (Entrada)");
			System.out.println("5 - Listar pacientes atualmente internados");
			System.out.println("6 - Registrar alta hospitalar");
			System.out.println("7 - Consultar histórico de internações de um paciente");
			System.out.println("8 - Relatórios Gerenciais (Setores, Média de Dias e Período)");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");

			opcao = sc.nextInt();
			sc.nextLine();

			switch (opcao) {
			case 1:
				System.out.println("\n--- PACIENTES CADASTRADOS ---");
				for (Paciente p : pacienteBO.pesquisarTodos()) {
					System.out.println(p);
				}
				break;

			case 2:
				System.out.println("\n--- CADASTRAR NOVO PACIENTE ---");
				System.out.print("Nome: ");
				String nome = sc.nextLine();
				System.out.print("Sobrenome: ");
				String sobrenome = sc.nextLine();
				System.out.print("CPF (ex: 123.456.789-00): ");
				String cpf = sc.nextLine();
				System.out.print("Telefone: ");
				String telefone = sc.nextLine();
				System.out.print("Data de Nascimento (dd/MM/yyyy): ");
				String dtNascStr = sc.nextLine();

				Endereco endPadrao = enderecoBO.procurarPorCodigo(new Endereco(1));
				Paciente novoPac = new Paciente(nome, sobrenome, cpf, telefone, DataUtil.StrTodate(dtNascStr),
						endPadrao);

				if (pacienteBO.inserir(novoPac)) {
					System.out.println(">> Paciente cadastrado com sucesso!");
				} else {
					System.out.println(">> Erro: Paciente já existe (CPF duplicado) ou falha no banco.");
				}
				break;

			case 3:
				System.out.println("\n--- OCUPAÇÃO E DISPONIBILIDADE DE LEITOS ---");
				List<Leito> livres = leitoBO.listarLeitosDisponiveis();
				List<Leito> ocupados = leitoBO.listarLeitosOcupados();

				System.out.println("Leitos LIVRES (" + livres.size() + "):");
				for (Leito l : livres) {
					System.out.println("  [LIVRE] ID: " + l.getIdLeito() + " | Leito: " + l.getNumeroLeito()
							+ " | Quarto ID: " + l.getQuarto().getIdQuarto());
				}

				System.out.println("\nLeitos OCUPADOS (" + ocupados.size() + "):");
				for (Leito l : ocupados) {
					System.out.println("  [OCUPADO] ID: " + l.getIdLeito() + " | Leito: " + l.getNumeroLeito()
							+ " | Quarto ID: " + l.getQuarto().getIdQuarto());
				}
				break;

			case 4:
				System.out.println("\n--- REGISTRAR NOVA INTERNAÇÃO ---");
				System.out.print("ID do Paciente: ");
				int idPac = sc.nextInt();
				System.out.print("ID do Leito disponível: ");
				int idLeito = sc.nextInt();
				System.out.print("ID do Médico responsável (1 a 6): ");
				int idMed = sc.nextInt();
				sc.nextLine();

				System.out.print("Motivo da Internação: ");
				String motivo = sc.nextLine();
				System.out.print("Caráter (ELETIVA / URGENCIA / EMERGENCIA): ");
				CaraterInternacao carater = CaraterInternacao.valueOf(sc.nextLine().toUpperCase());
				System.out.print("Forma de Custeio (SUS / CONVENIO / PARTICULAR): ");
				FormaCusteio custeio = FormaCusteio.valueOf(sc.nextLine().toUpperCase());

				Paciente pac = pacienteBO.procurarPorCodigo(new Paciente(idPac));
				Leito leito = leitoBO.procurarPorCodigo(new Leito(idLeito));
				Medico med = medicoBO.procurarPorCodigo(new Medico(idMed));

				if (pac != null && leito != null && med != null) {
					Internacao novaInt = new Internacao(motivo, new Date(), null, carater, custeio, pac, leito, med);
					if (internacaoBO.inserir(novaInt)) {
						System.out.println(">> Internação registrada com sucesso!");
					} else {
						System.out.println(">> Aviso: Este paciente já possui uma internação ativa!");
					}
				} else {
					System.out.println(">> Erro: Paciente, Leito ou Médico não encontrado!");
				}
				break;

			case 5:
				System.out.println("\n--- PACIENTES ATUALMENTE INTERNADOS ---");
				List<Internacao> ativas = internacaoBO.listarInternacoesAtivas();
				System.out.println("Total internados agora: " + ativas.size());
				for (Internacao i : ativas) {
					System.out.println(i);
				}
				break;

			case 6:
				System.out.println("\n--- REGISTRAR ALTA HOSPITALAR ---");
				System.out.print("Digite o ID da Internação para dar alta: ");
				int idIntAlta = sc.nextInt();
				sc.nextLine();

				if (internacaoBO.registrarAlta(idIntAlta, new Date())) {
					System.out.println(">> Alta hospitalar registrada com sucesso! O leito foi liberado.");
				} else {
					System.out.println(">> Erro ao registrar alta.");
				}
				break;

			case 7:
				System.out.println("\n--- HISTÓRICO DE INTERNAÇÕES POR PACIENTE ---");
				System.out.print("Digite o ID do Paciente: ");
				int idHist = sc.nextInt();
				sc.nextLine();

				List<Internacao> historico = internacaoBO.historicoPorPaciente(idHist);
				if (historico.isEmpty()) {
					System.out.println("Nenhuma internação encontrada para este paciente.");
				} else {
					for (Internacao h : historico) {
						System.out.println(h);
					}
				}
				break;

			case 8:
				System.out.println("\n--- RELATÓRIOS GERENCIAIS ---");
				System.out.println("1) Setores com maior número de internações:");
				for (String s : internacaoBO.relatorioInternacoesPorSetor()) {
					System.out.println("   - " + s);
				}

				double media = internacaoBO.calcularTempoMedioPermanencia();
				System.out.printf("\n2) Tempo médio de permanência dos pacientes: %.2f dias\n", media);

				System.out.print("\n3) Consultar internações por período - Data inicial (dd/MM/yyyy): ");
				String dtIni = sc.nextLine();
				System.out.print("   Data final (dd/MM/yyyy): ");
				String dtFim = sc.nextLine();

				List<Internacao> porPeriodo = internacaoBO.pesquisarPorPeriodo(DataUtil.StrTodate(dtIni),
						DataUtil.StrTodate(dtFim));
				System.out.println("   Total de internações no período: " + porPeriodo.size());
				for (Internacao ip : porPeriodo) {
					System.out.println("   -> " + ip);
				}
				break;

			case 0:
				System.out.println("Encerrando o sistema...");
				break;

			default:
				System.out.println("Opção inválida! Tente novamente.");
			}
		}
		sc.close();
	}

}
