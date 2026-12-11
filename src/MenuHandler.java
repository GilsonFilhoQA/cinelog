import java.util.List;
import java.util.Scanner;
import java.util.Optional;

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

    private Long lerLong(String mensagem) {
        while(true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Long.parseLong(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um ID numérico válido");
            }
        }
    }

    private void buscarFilme() {
      System.out.println("--- Buscar filme pelo ID ---");
      Long id = lerLong("ID do filme: ");
      
      Optional<Movie> resultado = repositorio.buscarPorId(id);

      if (resultado.isPresent()) {
        System.out.println(resultado.get());
      } else {
        System.out.println("Filme não encontrado");
      }

    }

    private  int lerInteiro(String mensagem, int valorAtual) {
        while (true) {
            System.out.print(mensagem + " [" + valorAtual + "]: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty()) {
                return valorAtual;
            }
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido");
            }
        }
    }

    private double lerNota(String mensagem, Double valorAtual) {
        while (true) {
            System.out.print(mensagem + " [" + valorAtual + "]: ");
            String entrada = scanner.nextLine().trim().replace(',', '.');

            if (entrada.isEmpty()) {
                return valorAtual;
            }
            try {
                double nota = Double.parseDouble(entrada);
                if (Double.isNaN(nota) || nota < 0.00 || nota > 10.0) {
                    System.err.println("A nota deve estar entre 0 e 10");
                } else {
                    return nota;
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite uma nota válida");
            }
        }
    }

    private void editarFilme() {
        System.out.println("--- Editar filme ---");
        Long id = lerLong("ID do filme: ");

        Optional<Movie> resultado = repositorio.buscarPorId(id);

        if (resultado.isPresent()) {
            Movie filme = resultado.get();
            System.out.println("Deixe em branco para manter o valor atual");

            System.out.print("Título [" + filme.getTitulo() + "]: ");
            String titulo = scanner.nextLine().trim();
            if (!titulo.isEmpty()) {
            filme.setTitulo(titulo);
            }

            System.out.print("Diretor [" + filme.getDiretor() + "]: ");
            String diretor = scanner.nextLine().trim();
            if (!diretor.isEmpty()) {
            filme.setDiretor(diretor);
                }
            
            System.out.print("Gênero [" + filme.getGenero() + "]: ");
            String genero = scanner.nextLine().trim();
            if (!genero.isEmpty()) {
            filme.setGenero(genero);
                }

            filme.setAnoDeLancamento(lerInteiro("Ano de lançamento", filme.getAnoDeLancamento()));

            filme.setNota((lerNota("Nota (0 a 10)", filme.getNota())));

            repositorio.atualizar(filme);
            System.out.println("Filme atualizado com sucesso ");
        } else {
            System.out.println("Filme não encontrado ");
        }

    }

    private void removerFilme() {
        System.out.println("--- Remover filme ---");
        Long id = lerLong("ID do filme: ");

        Optional<Movie> resultado = repositorio.buscarPorId(id);

        if(resultado.isPresent()) {
            Movie filme = resultado.get();
            System.out.println(filme);
            System.out.print("Confirma a remoção? (S/N): ");
            String resposta = scanner.nextLine().trim();

            if (resposta.equalsIgnoreCase("S")) {
                repositorio.remover(id);
                favoritosService.remover(id);
                System.out.println("Filme removido com sucesso");
            } else {
                System.out.println("Remoção cancelada");
            } 
        } else {
            System.out.println("Filme não encontrado");
        }
    }

    private void verFavoritos() {
    }

    private void adicionarFavoritos() {
    }

    private void removerFavorito() {
    }
}
