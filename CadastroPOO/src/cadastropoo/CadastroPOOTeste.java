package cadastropoo;

import java.io.IOException;
import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOOTeste {
    public static void main(String[] args) {
        String arquivoFisica = "pessoas_fisicas.bin";
        String arquivoJuridica = "pessoas_juridicas.bin";

        System.out.println("====== TESTANDO PESSOAS FÍSICAS (repo1 -> persistir -> repo2 -> recuperar) ======");
        
        // 1. Instanciar um repositório de pessoas físicas (repo1)
        PessoaFisicaRepo repo1 = new PessoaFisicaRepo();
        
        // 2. Adicionar duas pessoas físicas, utilizando o construtor completo
        PessoaFisica pf1 = new PessoaFisica(1, "João da Silva", "123.456.789-00", 25);
        PessoaFisica pf2 = new PessoaFisica(2, "Maria de Souza", "987.654.321-11", 30);
        repo1.inserir(pf1);
        repo1.inserir(pf2);
        
        System.out.println("Pessoas físicas inseridas no repo1. Salvando no arquivo: " + arquivoFisica);
        
        try {
            // 3. Invocar o método de persistência em repo1, fornecendo um nome de arquivo fixo
            repo1.persistir(arquivoFisica);
            System.out.println("Dados persistidos com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao persistir dados: " + e.getMessage());
        }

        // 4. Instanciar outro repositório de pessoas físicas (repo2)
        PessoaFisicaRepo repo2 = new PessoaFisicaRepo();
        
        try {
            // 5. Invocar o método de recuperação em repo2, fornecendo o mesmo nome de arquivo
            System.out.println("Recuperando dados no repo2 a partir do arquivo: " + arquivoFisica);
            repo2.recuperar(arquivoFisica);
            
            // 6. Exibir os dados de todas as pessoas físicas recuperadas
            System.out.println("\n--- Pessoas Físicas Recuperadas ---");
            for (PessoaFisica pf : repo2.obterTodos()) {
                pf.exibir();
                System.out.println();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao recuperar dados: " + e.getMessage());
        }

        System.out.println("====== TESTANDO PESSOAS JURÍDICAS (repo3 -> persistir -> repo4 -> recuperar) ======");
        
        // 7. Instanciar um repositório de pessoas jurídicas (repo3)
        PessoaJuridicaRepo repo3 = new PessoaJuridicaRepo();
        
        // 8. Adicionar duas pessoas jurídicas, utilizando o construtor completo
        PessoaJuridica pj1 = new PessoaJuridica(3, "Empresa A Ltda", "11.222.333/0001-44");
        PessoaJuridica pj2 = new PessoaJuridica(4, "Comércio B S.A.", "55.666.777/0002-88");
        repo3.inserir(pj1);
        repo3.inserir(pj2);
        
        System.out.println("Pessoas jurídicas inseridas no repo3. Salvando no arquivo: " + arquivoJuridica);
        
        try {
            // 9. Invocar o método de persistência em repo3, fornecendo um nome de arquivo fixo
            repo3.persistir(arquivoJuridica);
            System.out.println("Dados persistidos com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao persistir dados: " + e.getMessage());
        }

        // 10. Instanciar outro repositório de pessoas jurídicas (repo4)
        PessoaJuridicaRepo repo4 = new PessoaJuridicaRepo();
        
        try {
            // 11. Invocar o método de recuperação em repo4, fornecendo o mesmo nome de arquivo
            System.out.println("Recuperando dados no repo4 a partir do arquivo: " + arquivoJuridica);
            repo4.recuperar(arquivoJuridica);
            
            // 12. Exibir os dados de todas as pessoas jurídicas recuperadas
            System.out.println("\n--- Pessoas Jurídicas Recuperadas ---");
            for (PessoaJuridica pj : repo4.obterTodos()) {
                pj.exibir();
                System.out.println();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao recuperar dados: " + e.getMessage());
        }
    }
}
