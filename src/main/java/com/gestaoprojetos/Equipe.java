package com.gestaoprojetos;

import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private String descricao;
    private List<Integer> membrosIds; // IDs dos usuários vinculados

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Integer> getMembrosIds() { return membrosIds; }
    public void setMembrosIds(List<Integer> membrosIds) { this.membrosIds = membrosIds; }
}