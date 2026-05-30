package cadastropoo;

import java.io.IOException;
import java.util.Scanner;
import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOO {
    private static final Scanner scanner = new Scanner(System.in);
    private static final PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
    private static final PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Por favor, digite um número.");
                continue;
            }

            switch (opcao) {
                case 1:
                    executarIncluir();
                    break;
                case 2:
                    executarAlterar();
                    break;
                case 3:
                    executarExcluir();
                    break;
                case 4:
                    executarExibirPorId();
                    break;
                case 5:
                    executarExibirTodos();
                    break;
                case 6:
                    executarSalvar();
                    break;
                case 7:
                    executarRecuperar();
                    break;
                case 0:
                    System.out.println("\nFinalizando o programa. Até mais!");
                    break;
                default:
                    System.out.println("Opção inexistente! Escolha um valor de 0 a 7.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("            CADASTRO POO");
        System.out.println("========================================");
        System.out.println(" 1 - Incluir");
        System.out.println(" 2 - Alterar");
        System.out.println(" 3 - Excluir");
        System.out.println(" 4 - Exibir pelo ID");
        System.out.println(" 5 - Exibir todos");
        System.out.println(" 6 - Salvar dados");
        System.out.println(" 7 - Recuperar dados");
        System.out.println(" 0 - Finalizar execução");
        System.out.println("========================================");
    }

    // Retorna 'F' ou 'J' com validação
    private static char obterTipoPessoa() {
        while (true) {
            System.out.print("Tipo (F - Física, J - Jurídica): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            if (entrada.length() > 0) {
                char tipo = entrada.charAt(0);
                if (tipo == 'F' || tipo == 'J') {
                    return tipo;
                }
            }
            System.out.println("Tipo inválido! Por favor, digite F ou J.");
        }
    }

    private static void executarIncluir() {
        System.out.println("\n--- INCLUIR CADASTRO ---");
        char tipo = obterTipoPessoa();

        try {
            System.out.print("Digite o ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            // Verifica se o ID já existe
            if (tipo == 'F') {
                if (repoFisica.obter(id) != null) {
                    System.out.println("Erro: Já existe uma Pessoa Física com este ID!");
                    return;
                }
            } else {
                if (repoJuridica.obter(id) != null) {
                    System.out.println("Erro: Já existe uma Pessoa Jurídica com este ID!");
                    return;
                }
            }

            System.out.print("Digite o Nome: ");
            String nome = scanner.nextLine().trim();

            if (tipo == 'F') {
                System.out.print("Digite o CPF: ");
                String cpf = scanner.nextLine().trim();
                System.out.print("Digite a Idade: ");
                int idade = Integer.parseInt(scanner.nextLine().trim());
                
                PessoaFisica pf = new PessoaFisica(id, nome, cpf, idade);
                repoFisica.inserir(pf);
                System.out.println("Pessoa Física incluída com sucesso!");
            } else {
                System.out.print("Digite o CNPJ: ");
                String cnpj = scanner.nextLine().trim();
                
                PessoaJuridica pj = new PessoaJuridica(id, nome, cnpj);
                repoJuridica.inserir(pj);
                System.out.println("Pessoa Jurídica incluída com sucesso!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro de entrada: O ID e a idade devem ser números inteiros.");
        }
    }

    private static void executarAlterar() {
        System.out.println("\n--- ALTERAR CADASTRO ---");
        char tipo = obterTipoPessoa();

        try {
            System.out.print("Digite o ID do registro que deseja alterar: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (tipo == 'F') {
                PessoaFisica pfAtual = repoFisica.obter(id);
                if (pfAtual == null) {
                    System.out.println("Pessoa Física não encontrada.");
                    return;
                }
                System.out.println("\nDados atuais:");
                pfAtual.exibir();
                System.out.println("\nInsira os novos dados:");
                System.out.print("Novo Nome: ");
                String nome = scanner.nextLine().trim();
                System.out.print("Novo CPF: ");
                String cpf = scanner.nextLine().trim();
                System.out.print("Nova Idade: ");
                int idade = Integer.parseInt(scanner.nextLine().trim());

                PessoaFisica pfNovo = new PessoaFisica(id, nome, cpf, idade);
                repoFisica.alterar(pfNovo);
                System.out.println("Cadastro alterado com sucesso!");
            } else {
                PessoaJuridica pjAtual = repoJuridica.obter(id);
                if (pjAtual == null) {
                    System.out.println("Pessoa Jurídica não encontrada.");
                    return;
                }
                System.out.println("\nDados atuais:");
                pjAtual.exibir();
                System.out.println("\nInsira os novos dados:");
                System.out.print("Novo Nome: ");
                String nome = scanner.nextLine().trim();
                System.out.print("Novo CNPJ: ");
                String cnpj = scanner.nextLine().trim();

                PessoaJuridica pjNovo = new PessoaJuridica(id, nome, cnpj);
                repoJuridica.alterar(pjNovo);
                System.out.println("Cadastro alterado com sucesso!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro de entrada: O ID e a idade devem ser números inteiros.");
        }
    }

    private static void executarExcluir() {
        System.out.println("\n--- EXCLUIR CADASTRO ---");
        char tipo = obterTipoPessoa();

        try {
            System.out.print("Digite o ID do registro que deseja excluir: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (tipo == 'F') {
                PessoaFisica pf = repoFisica.obter(id);
                if (pf == null) {
                    System.out.println("Pessoa Física não encontrada.");
                    return;
                }
                repoFisica.excluir(id);
                System.out.println("Pessoa Física excluída com sucesso.");
            } else {
                PessoaJuridica pj = repoJuridica.obter(id);
                if (pj == null) {
                    System.out.println("Pessoa Jurídica não encontrada.");
                    return;
                }
                repoJuridica.excluir(id);
                System.out.println("Pessoa Jurídica excluída com sucesso.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro de entrada: O ID deve ser um número inteiro.");
        }
    }

    private static void executarExibirPorId() {
        System.out.println("\n--- EXIBIR PELO ID ---");
        char tipo = obterTipoPessoa();

        try {
            System.out.print("Digite o ID do registro: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (tipo == 'F') {
                PessoaFisica pf = repoFisica.obter(id);
                if (pf == null) {
                    System.out.println("Pessoa Física não encontrada.");
                    return;
                }
                System.out.println("\n--- Dados da Pessoa Física ---");
                pf.exibir();
            } else {
                PessoaJuridica pj = repoJuridica.obter(id);
                if (pj == null) {
                    System.out.println("Pessoa Jurídica não encontrada.");
                    return;
                }
                System.out.println("\n--- Dados da Pessoa Jurídica ---");
                pj.exibir();
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro de entrada: O ID deve ser um número inteiro.");
        }
    }

    private static void executarExibirTodos() {
        System.out.println("\n--- EXIBIR TODOS ---");
        char tipo = obterTipoPessoa();

        if (tipo == 'F') {
            var todos = repoFisica.obterTodos();
            if (todos.isEmpty()) {
                System.out.println("Nenhuma Pessoa Física cadastrada.");
            } else {
                System.out.println("\nLista de Pessoas Físicas:");
                for (PessoaFisica pf : todos) {
                    pf.exibir();
                    System.out.println("--------------------");
                }
            }
        } else {
            var todos = repoJuridica.obterTodos();
            if (todos.isEmpty()) {
                System.out.println("Nenhuma Pessoa Jurídica cadastrada.");
            } else {
                System.out.println("\nLista de Pessoas Jurídicas:");
                for (PessoaJuridica pj : todos) {
                    pj.exibir();
                    System.out.println("--------------------");
                }
            }
        }
    }

    private static void executarSalvar() {
        System.out.println("\n--- SALVAR DADOS ---");
        System.out.print("Digite o prefixo do arquivo (ex: dados): ");
        String prefixo = scanner.nextLine().trim();
        if (prefixo.isEmpty()) {
            System.out.println("Prefixo inválido!");
            return;
        }

        String arqFisica = prefixo + ".fisica.bin";
        String arqJuridica = prefixo + ".juridica.bin";

        try {
            repoFisica.persistir(arqFisica);
            repoJuridica.persistir(arqJuridica);
            System.out.println("Dados salvos com sucesso nos arquivos:");
            System.out.println("- " + arqFisica);
            System.out.println("- " + arqJuridica);
        } catch (IOException e) {
            System.out.println("Erro ao persistir dados no disco: " + e.getMessage());
        }
    }

    private static void executarRecuperar() {
        System.out.println("\n--- RECUPERAR DADOS ---");
        System.out.print("Digite o prefixo do arquivo (ex: dados): ");
        String prefixo = scanner.nextLine().trim();
        if (prefixo.isEmpty()) {
            System.out.println("Prefixo inválido!");
            return;
        }

        String arqFisica = prefixo + ".fisica.bin";
        String arqJuridica = prefixo + ".juridica.bin";

        try {
            repoFisica.recuperar(arqFisica);
            repoJuridica.recuperar(arqJuridica);
            System.out.println("Dados recuperados com sucesso dos arquivos:");
            System.out.println("- " + arqFisica);
            System.out.println("- " + arqJuridica);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar dados do disco: " + e.getMessage() + ". Certifique-se de que os arquivos existem.");
        }
    }
}
