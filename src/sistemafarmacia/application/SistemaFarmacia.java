package sistemafarmacia.application;

import sistemafarmacia.domain.Medicamento;
import sistemafarmacia.repository.MedicamentoRepository;
import sistemafarmacia.repository.VendaRepository;

import java.util.Scanner;

public class SistemaFarmacia {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MedicamentoRepository medicamentoRepository = new MedicamentoRepository();

        VendaRepository vendaRepository = new VendaRepository();

        int opcao = 0;

        while (opcao != 9){

            System.out.println();
            System.out.println("===== SISTEMA FARMÁCIA =====");

            System.out.println("1 - Cadastrar medicamento");
            System.out.println("2 - Listar medicamentos");
            System.out.println("3 - Buscar medicamento");
            System.out.println("4 - Entrada de estoque");
            System.out.println("5 - Saída de estoque");
            System.out.println("6 - Registrar venda");
            System.out.println("7 - Remover medicamento");
            System.out.println("8 - Histórico de Vendas");
            System.out.println("9 - Sair");

            System.out.print("Opção: ");
            try {
                opcao = scanner.nextInt();

            } catch (Exception e){
                System.out.println("Digite apenas números.");
                scanner.nextLine();
                continue;
            }

            switch (opcao){

                case 1:

                    scanner.nextLine();

                    System.out.println("\n=== CADASTRAR MEDICAMENTO ===");

                    System.out.println("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.println("Fabricante: ");
                    String fabricante = scanner.nextLine();

                    System.out.println("Categoria: ");
                    String categoria = scanner.nextLine();

                    System.out.println("Preço: ");
                    double preco = scanner.nextDouble();

                    System.out.println("Quantidade: ");
                    int quantidade = scanner.nextInt();

                    scanner.nextLine();

                    Medicamento medicamento = new Medicamento(nome, fabricante, categoria, preco, quantidade, true);

                    medicamentoRepository.salvarMedicamento(medicamento);

                break;

                case 2:

                    medicamentoRepository.listarMedicamentos();

                break;

                case 3:

                    System.out.println("ID: ");
                    int id = scanner.nextInt();

                    System.out.println(medicamentoRepository.buscarMedicamento(id));

                break;

                case 4:

                    System.out.println("ID: ");
                    int idEntrada = scanner.nextInt();

                    System.out.println("Quantidade: ");
                    int quantEntrada = scanner.nextInt();

                    medicamentoRepository.atualizarEstoque(idEntrada, quantEntrada);

                break;

                case 5:

                    System.out.println("ID: ");
                    int idSaida = scanner.nextInt();

                    System.out.println("Quantidade: ");
                    int quantSaida = scanner.nextInt();

                    medicamentoRepository.saidaEstoque(idSaida, quantSaida);

                break;

                case 6:

                    System.out.println("ID: ");
                    int idVenda = scanner.nextInt();

                    System.out.println("Quantidade: ");
                    int quantVenda = scanner.nextInt();

                    medicamentoRepository.registrarVenda(idVenda, quantVenda);

                break;

                case 7:

                    System.out.println("ID: ");

                    int idRemover = scanner.nextInt();

                    medicamentoRepository.removerMedicamento(idRemover);

                break;

                case 8:

                   if (vendaRepository.listarVendas().isEmpty()){
                       System.out.println("Nenhuma venda encontrada.");

                   } else {
                       System.out.println();
                       System.out.println("=== HISTÓRICO DE VENDAS ===");
                       vendaRepository.listarVendas().forEach(System.out::println);
                   }

                break;

                case 9:

                    System.out.println("Encerrando sistema...");

                break;

                default:

                    System.out.println("Opção inválida");

            }

        }

        scanner.close();

    }
}
