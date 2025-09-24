package com.gestaoprojetos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        ProjetoDAO projetoDAO = new ProjetoDAO();
        EquipeDAO equipeDAO = new EquipeDAO();

        while (true) {
            System.out.println("\n=== Sistema de Gestão de Projetos ===");
            System.out.println("1 - Usuários");
            System.out.println("2 - Projetos");
            System.out.println("3 - Equipes");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            int opcaoPrincipal = sc.nextInt(); sc.nextLine();

            if (opcaoPrincipal == 1) {
                System.out.println("\n--- Usuários ---");
                System.out.println("1 - Cadastrar usuário");
                System.out.println("2 - Listar usuários");
                System.out.println("3 - Atualizar usuário");
                System.out.println("4 - Deletar usuário");
                System.out.print("Opção: ");
                int uOp = sc.nextInt(); sc.nextLine();

                if (uOp == 1) {
                    Usuario u = new Usuario();
                    System.out.print("Nome: "); u.setNome(sc.nextLine());
                    System.out.print("CPF: "); u.setCpf(sc.nextLine());
                    System.out.print("Email: "); u.setEmail(sc.nextLine());
                    System.out.print("Cargo: "); u.setCargo(sc.nextLine());
                    System.out.print("Login: "); u.setLogin(sc.nextLine());
                    System.out.print("Senha: "); u.setSenha(sc.nextLine());
                    System.out.print("Perfil (administrador/gerente/colaborador): "); u.setPerfil(sc.nextLine());
                    usuarioDAO.salvar(u);

                } else if (uOp == 2) {
                    System.out.println("\n=== Lista de Usuários ===");
                    for (Usuario u : usuarioDAO.listar()) {
                        System.out.println(u.getId() + " - " + u.getNome() + " - " + u.getEmail() + " - " + u.getPerfil());
                    }

                } else if (uOp == 3) {
                    System.out.print("Digite o ID do usuário a atualizar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    Usuario u = new Usuario();
                    u.setId(id);
                    System.out.print("Novo nome: "); u.setNome(sc.nextLine());
                    System.out.print("Novo CPF: "); u.setCpf(sc.nextLine());
                    System.out.print("Novo Email: "); u.setEmail(sc.nextLine());
                    System.out.print("Novo Cargo: "); u.setCargo(sc.nextLine());
                    System.out.print("Novo Login: "); u.setLogin(sc.nextLine());
                    System.out.print("Nova Senha: "); u.setSenha(sc.nextLine());
                    System.out.print("Novo Perfil: "); u.setPerfil(sc.nextLine());
                    usuarioDAO.atualizar(u);

                } else if (uOp == 4) {
                    System.out.print("Digite o ID do usuário a deletar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    usuarioDAO.deletar(id);
                }

            } else if (opcaoPrincipal == 2) {
                System.out.println("\n--- Projetos ---");
                System.out.println("1 - Cadastrar projeto");
                System.out.println("2 - Listar projetos");
                System.out.println("3 - Atualizar projeto");
                System.out.println("4 - Deletar projeto");
                System.out.print("Opção: ");
                int pOp = sc.nextInt(); sc.nextLine();

                if (pOp == 1) {
                    Projeto p = new Projeto();
                    System.out.print("Nome: "); p.setNome(sc.nextLine());
                    System.out.print("Descrição: "); p.setDescricao(sc.nextLine());
                    System.out.print("Data de início (DD-MM-AAAA): "); p.setDataInicio(LocalDate.parse(sc.nextLine(), fmt));
                    System.out.print("Status: "); p.setStatus(sc.nextLine());
                    System.out.print("ID do gerente responsável: "); p.setGerenteId(sc.nextInt()); sc.nextLine();
                    projetoDAO.salvar(p);

                } else if (pOp == 2) {
                    System.out.println("\n=== Lista de Projetos ===");
                    for (Projeto p : projetoDAO.listar()) {
                        System.out.println(p.getId() + " - " + p.getNome() + " - " + p.getStatus() + " - Gerente ID: " + p.getGerenteId());
                    }

                } else if (pOp == 3) {
                    System.out.print("Digite o ID do projeto a atualizar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    Projeto p = new Projeto();
                    p.setId(id);
                    System.out.print("Novo nome: "); p.setNome(sc.nextLine());
                    System.out.print("Nova descrição: "); p.setDescricao(sc.nextLine());
                    System.out.print("Nova data de início (DD-MM-AAAA): "); p.setDataInicio(LocalDate.parse(sc.nextLine(), fmt));
                    System.out.print("Novo status: "); p.setStatus(sc.nextLine());
                    System.out.print("Novo gerente ID: "); p.setGerenteId(sc.nextInt()); sc.nextLine();
                    projetoDAO.atualizar(p);

                } else if (pOp == 4) {
                    System.out.print("Digite o ID do projeto a deletar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    projetoDAO.deletar(id);

            } } else if (opcaoPrincipal == 3) {
                System.out.println("\n--- Equipes ---");
                System.out.println("1 - Cadastrar equipe");
                System.out.println("2 - Listar equipes");
                System.out.println("3 - Atualizar equipe");
                System.out.println("4 - Deletar equipe");
                System.out.print("Opção: ");
                int eOp = sc.nextInt(); sc.nextLine();

                if (eOp == 1) {
                    Equipe e = new Equipe();
                    System.out.print("Nome da equipe: "); e.setNome(sc.nextLine());
                    System.out.print("Descrição: "); e.setDescricao(sc.nextLine());

                    List<Integer> membros = new ArrayList<>();
                    System.out.println("Digite os IDs dos membros (0 para terminar):");
                    while (true) {
                        int id = sc.nextInt(); sc.nextLine();
                        if (id == 0) break;
                        membros.add(id);
                    }
                    e.setMembrosIds(membros);
                    equipeDAO.salvar(e);

                } else if (eOp == 2) {
                    System.out.println("\n=== Lista de Equipes ===");
                    for (Equipe e : equipeDAO.listar()) {
                        System.out.println(e.getId() + " - " + e.getNome() + " - " + e.getDescricao());
                    }

                } else if (eOp == 3) {
                    System.out.print("Digite o ID da equipe a atualizar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    Equipe e = new Equipe();
                    e.setId(id);
                    System.out.print("Novo nome: "); e.setNome(sc.nextLine());
                    System.out.print("Nova descrição: "); e.setDescricao(sc.nextLine());
                    equipeDAO.atualizar(e);

                } else if (eOp == 4) {
                    System.out.print("Digite o ID da equipe a deletar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    equipeDAO.deletar(id);
                }

            } else if (opcaoPrincipal == 0) {
                System.out.println("Saindo...");
                break;
            } else {
                System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}