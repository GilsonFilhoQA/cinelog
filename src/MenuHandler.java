import java.util.List;
import java.util.Scanner;

public class MenuHandler {

    private MovieRepository repositorio;
    private FavoritesService favoritosService;
    private Scanner scanner = new Scanner(System.in);

    public MenuHandler(MovieRepository repositorio, FavoritesService favoritosService) {
        this.repositorio = repositorio;
        this.favoritosService = favoritosService;
    }

    public void iniciar() {
        while (true) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    cadastrarFilme();
                    break;
                case "2":
                    listarFilmes();
                    break;
                case "3":
                    buscarFilme();
                    break;
                case "4":
                    editarFilme();
                    break;
                case "5":
                    removerFilme();
                    break;
                case "6":
                    verFavoritos();
                    break;
                case "7":
                    adicionarFavoritos();
                    break;
                case "8":
                    removerFavorito();
                    break;
                case "0":
                    System.out.println("Encerrando o CineLog. Até logo!");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void exibirMenu() {
        System.out.println();
        System.out.println("===== CineLog =====");
        System.out.println("[1] Cadastrar filme");
        System.out.println("[2] Listar todos os filmes");
        System.out.println("[3] Buscar filme por ID");
        System.out.println("[4] Editar filme");
        System.out.println("[5] Remover filme");
        System.out.println("--- Favoritos ---");
        System.out.println("[6] Ver favoritos");
        System.out.println("[7] Adicionar favorito(s)");
        System.out.println("[8] Remover dos favoritos");
        System.out.println("[0] Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void cadastrarFilme() {
        System.out.println("--- Cadastrar filme ---");

        String titulo = lerTextoObrigatorio("Título: ");
        String diretor = lerTextoObrigatorio("Diretor: ");
        int ano = lerInteiro("Ano de lançamento: ");
        System.out.print("Gênero: ");
        String genero = scanner.nextLine().trim();
        double nota = lerNota("Nota (0 a 10): ");

        Movie filme = new Movie(titulo, diretor, ano, genero, nota);
        Movie salvo = repositorio.salvar(filme);

        System.out.println("Filme cadastrado com ID " + salvo.getId());
    }

    private String lerTextoObrigatorio(String mensagem) {
        while(true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("Campo obrigatório. Tente novamente");
            } else {
                return entrada;
            }
        }
    }

    private int lerInteiro(String mensagem) {
        while(true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido");
            }
        }
    }

    private double lerNota(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                double nota = Double.parseDouble(entrada);
                if (nota < 0.00 || nota > 10.0 ) {
                    System.out.println("A nota deve ser entre 0 a 10");
                } else {
                    return nota ;
                }
            } catch ( NumberFormatException e) {
                System.out.println("Digite uma nota válida (ex: 8)");
            }
        }
    }


    private void listarFilmes() {
        List<Movie> filmes = repositorio.listarTodos();

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
        } else {
            for (Movie f : filmes) {
                System.out.println(f);
            }
        }
    }

    private void buscarFilme() {
    }

    private void editarFilme() {
    }

    private void removerFilme() {
    }

    private void verFavoritos() {
    }

    private void adicionarFavoritos() {
    }

    private void removerFavorito() {
    }
}
