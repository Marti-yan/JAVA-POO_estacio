package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaFisicaRepo {
    private final List<PessoaFisica> listaPessoasFisicas;

    // Construtor
    public PessoaFisicaRepo() {
        this.listaPessoasFisicas = new ArrayList<>();
    }

    // Método para inserir
    public void inserir(PessoaFisica pf) {
        listaPessoasFisicas.add(pf);
    }

    // Método para alterar
    public void alterar(PessoaFisica pf) {
        for (int i = 0; i < listaPessoasFisicas.size(); i++) {
            if (listaPessoasFisicas.get(i).getId() == pf.getId()) {
                listaPessoasFisicas.set(i, pf);
                return;
            }
        }
    }

    // Método para excluir
    public void excluir(int id) {
        for (int i = 0; i < listaPessoasFisicas.size(); i++) {
            if (listaPessoasFisicas.get(i).getId() == id) {
                listaPessoasFisicas.remove(i);
                return;
            }
        }
    }

    // Método para obter uma entidade pelo ID
    public PessoaFisica obter(int id) {
        for (PessoaFisica pf : listaPessoasFisicas) {
            if (pf.getId() == id) {
                return pf;
            }
        }
        return null;
    }

    // Método para obter todas as entidades
    public List<PessoaFisica> obterTodos() {
        return listaPessoasFisicas;
    }

    // Método para persistir dados no disco (Serialização)
    public void persistir(String nomeArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(listaPessoasFisicas);
        }
    }

    // Método para recuperar dados do disco (Desserialização)
    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            List<PessoaFisica> dados = (List<PessoaFisica>) ois.readObject();
            listaPessoasFisicas.clear();
            listaPessoasFisicas.addAll(dados);
        }
    }
}
