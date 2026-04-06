package br.com.gestaoFornecedores;

import br.com.gestaoFornecedores.dao.EquipamentoDAO;
import br.com.gestaoFornecedores.dao.FornecedorDAO;
import br.com.gestaoFornecedores.model.Equipamento;
import br.com.gestaoFornecedores.model.Fornecedor;

import java.util.List;
import java.util.Scanner;

public class Main {
    static final Scanner SC = new Scanner(System.in);
    static final FornecedorDAO FORNECEDORDAO = new FornecedorDAO();
    static final EquipamentoDAO EQUIPAMENTODAO = new EquipamentoDAO();

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        while (true) {
            System.out.println("""
                    
                    1 - Cadastrar Fornecedor
                    2 - Buscar Fornecedor por ID
                    3 - Listar todos os Fornecedores
                    4 - Atualizar Fornecedor
                    5 - Deletar Fornecedor
                    6 - Cadastrar Equipamento
                    7 - Buscar Equipamento por ID
                    8 - Listar Equipamentos por Fornecedor
                    9 - Atualizar Equipamento
                    10 - Deletar Equipamento
                    0 - Sair
                    
                    Insira a opção desejada:
                    """);
            int opcao = SC.nextInt();
            switch (opcao) {
                case 1: {
                    cadastrarFornecedor();
                    break;
                }
                case 2: {
                    buscarFornecedor();
                    break;
                }
                case 3: {
                    listarFornecedores();
                    break;
                }
                case 4: {
                    atualizarFornecedor();
                    break;
                }
                case 5: {
                    deletarFornecedor();
                    break;
                }
                case 6: {
                    cadastrarEquipamento();
                    break;
                }
                case 7: {
                    buscarEquipamento();
                    break;
                }
                case 8: {
                    listarEquipamentosPorFornecedor();
                    break;
                }
                case 9: {
                    atualizarEquipamento();
                    break;
                }
                case 10: {
                    deletarEquipamento();
                    break;
                }
                case 0: {
                    System.exit(0);
                    break;
                }
                default: {
                    System.out.println("ERRO!!!");
                }
            }
        }
    }

    public static void cadastrarFornecedor() {
        System.out.println("Tem certeza que deseja cadastrar um novo fornecedor?" +
                "\n1 - SIM" +
                "\n2 - NÃO");
        int opcao = SC.nextInt();
        switch (opcao) {
            case 1: {
                SC.nextLine();
                System.out.println("Insira o nome do fornecedor:");
                String nome = SC.nextLine();
                System.out.println("Insira o CNPJ do fornecedor:");
                String cnpj = SC.nextLine();
                Fornecedor fornecedor = new Fornecedor(nome, cnpj);
                try {
                    FORNECEDORDAO.cadastrarFornecedor(fornecedor);
                    System.out.println("Fornecedor cadastrado!");
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao conectar com o banco de dados!");
                }
                break;
            }
            case 2: {
                System.out.println("Retornando ao menu...");
                return;
            }
            default: {
                System.out.println("ERRO!!!");
                break;
            }
        }
    }

    public static void buscarFornecedor() {
        System.out.println("Insira o ID do fornecedor:");
        int id = SC.nextInt();
        try {
            Fornecedor f = FORNECEDORDAO.buscarPorId(id);
            System.out.println(f);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao conectar com o banco de dados!");
        }
    }

    public static void listarFornecedores() {
        try {
            List<Fornecedor> lista = FORNECEDORDAO.listarTodos();
            if (lista.isEmpty()) {
                System.out.println("Nenhum fornecedor cadastrado.");
            } else {
                lista.forEach(System.out::println);
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao conectar com o banco de dados!");
        }
    }

    public static void atualizarFornecedor() {
        System.out.println("Tem certeza que deseja atualizar um fornecedor?" +
                "\n1 - SIM" +
                "\n2 - NÃO");
        int opcao = SC.nextInt();
        switch (opcao) {
            case 1: {
                System.out.println("Insira o ID do fornecedor a atualizar:");
                int id = SC.nextInt();
                SC.nextLine();
                System.out.println("Novo Nome:");
                String nome = SC.nextLine();
                System.out.println("Novo CNPJ:");
                String cnpj = SC.nextLine();
                try {
                    FORNECEDORDAO.atualizar(new Fornecedor(id, nome, cnpj));
                    System.out.println("Fornecedor atualizado!");
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao conectar com o banco de dados!");
                }
                break;
            }
            case 2: {
                System.out.println("Retornando ao menu...");
                return;
            }
            default: {
                System.out.println("ERRO!!!");
                break;
            }
        }
    }

    public static void deletarFornecedor() {
        System.out.println("Tem certeza que deseja deletar um fornecedor?" +
                "\n1 - SIM" +
                "\n2 - NÃO");
        int opcao = SC.nextInt();
        switch (opcao) {
            case 1: {
                System.out.println("Insira o ID do fornecedor a deletar:");
                int id = SC.nextInt();
                try {
                    FORNECEDORDAO.deletar(id);
                    System.out.println("Fornecedor deletado!");
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao conectar com o banco de dados!");
                }
                break;
            }
            case 2: {
                System.out.println("Retornando ao menu...");
                return;
            }
            default: {
                System.out.println("ERRO!!!");
                break;
            }
        }
    }

    public static void cadastrarEquipamento() {
        System.out.println("Tem certeza que deseja cadastrar um novo equipamento?" +
                "\n1 - SIM" +
                "\n2 - NÃO");
        int opcao = SC.nextInt();
        switch (opcao) {
            case 1: {
                SC.nextLine();
                System.out.println("Nome do Equipamento:");
                String nome = SC.nextLine();
                System.out.println("Número de Série:");
                String serie = SC.nextLine();
                System.out.println("ID do Fornecedor:");
                int fornecedorId = SC.nextInt();
                try {
                    EQUIPAMENTODAO.cadastrarEquipamento(new Equipamento(nome, serie, fornecedorId));
                    System.out.println("Equipamento cadastrado!");
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao conectar com o banco de dados!");
                }
                break;
            }
            case 2: {
                System.out.println("Retornando ao menu...");
                return;
            }
            default: {
                System.out.println("ERRO!!!");
                break;
            }
        }
    }

    public static void buscarEquipamento() {
        System.out.println("Insira o ID do equipamento:");
        int id = SC.nextInt();
        try {
            Equipamento e = EQUIPAMENTODAO.buscarPorId(id);
            System.out.println(e);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao conectar com o banco de dados!");
        }
    }

    public static void listarEquipamentosPorFornecedor() {
        System.out.println("Insira o ID do fornecedor:");
        int id = SC.nextInt();
        try {
            List<Equipamento> lista = EQUIPAMENTODAO.listarPorFornecedor(id);
            if (lista.isEmpty()) {
                System.out.println("Nenhum equipamento encontrado para este fornecedor.");
            } else {
                lista.forEach(System.out::println);
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao conectar com o banco de dados!");
        }
    }

    public static void atualizarEquipamento() {
        System.out.println("Tem certeza que deseja atualizar um equipamento?" +
                "\n1 - SIM" +
                "\n2 - NÃO");
        int opcao = SC.nextInt();
        switch (opcao) {
            case 1: {
                System.out.println("Insira o ID do equipamento a atualizar:");
                int id = SC.nextInt();
                SC.nextLine();
                System.out.println("Novo Nome:");
                String nome = SC.nextLine();
                System.out.println("Novo Número de Série:");
                String serie = SC.nextLine();
                System.out.println("Novo ID do Fornecedor:");
                int fornecedorId = SC.nextInt();
                try {
                    EQUIPAMENTODAO.atualizar(new Equipamento(id, nome, serie, fornecedorId));
                    System.out.println("Equipamento atualizado!");
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao conectar com o banco de dados!");
                }
                break;
            }
            case 2: {
                System.out.println("Retornando ao menu...");
                return;
            }
            default: {
                System.out.println("ERRO!!!");
                break;
            }
        }
    }

    public static void deletarEquipamento() {
        System.out.println("Tem certeza que deseja deletar um equipamento?" +
                "\n1 - SIM" +
                "\n2 - NÃO");
        int opcao = SC.nextInt();
        switch (opcao) {
            case 1: {
                System.out.println("Insira o ID do equipamento a deletar:");
                int id = SC.nextInt();
                try {
                    EQUIPAMENTODAO.deletar(id);
                    System.out.println("Equipamento deletado!");
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao conectar com o banco de dados!");
                }
                break;
            }
            case 2: {
                System.out.println("Retornando ao menu...");
                return;
            }
            default: {
                System.out.println("ERRO!!!");
                break;
            }
        }
    }
}
