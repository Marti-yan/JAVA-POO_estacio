package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaJuridicaRepo {
    private final List<PessoaJuridica> listaPessoasJuridicas;

    // Construtor
    public PessoaJuridicaRepo() {
        this.listaPessoasJuridicas = new ArrayList<>();
    }

    // Método para inserir
    public void inserir(PessoaJuridica pj) {
        listaPessoasJuridicas.add(pj);
    }

    // Método para alterar
    public void alterar(PessoaJuridica pj) {
        for (int i = 0; i < listaPessoasJuridicas.size(); i++) {
            if (listaPessoasJuridicas.get(i).getId() == pj.getId()) {
                listaPessoasJuridicas.set(i, pj);
                return;
            }
        }
    }

    // Método para excluir
    public void excluir(int id) {
        for (int i = 0; i < listaPessoasJuridicas.size(); i++) {
            if (listaPessoasJuridicas.get(i).getId() == id) {
                listaPessoasJuridicas.remove(i);
                return;
            }
        }
    }

    // Método para obter uma entidade pelo ID
    public PessoaJuridica obter(int id) {
        for (PessoaJuridica pj : listaPessoasJuridicas) {
            if (pj.getId() == id) {
                return pj;
            }
        }
        return null;
    }

    // Método para obter todas as entidades
    public List<PessoaJuridica> obterTodos() {
        return listaPessoasJuridicas;
    }

    // Método para persistir dados no disco (Serialização)
    public void persistir(String nomeArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(listaPessoasJuridicas);
        }
    }

    // Método para recuperar dados do disco (Desserialização)
    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            List<PessoaJuridica> dados = (List<PessoaJuridica>) ois.readObject();
            listaPessoasJuridicas.clear();
            listaPessoasJuridicas.addAll(dados);
        }
    }
}
