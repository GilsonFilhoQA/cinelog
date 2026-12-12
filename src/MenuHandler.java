import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

public class MenuHandler {

    private static final int ANO_MINIMO = 1888;

    private final MovieRepository repositorio;
    private final FavoritesService favoritosService;
    private final Scanner scanner = new Scanner(System.in);

    public MenuHandler(MovieRepository repositorio, FavoritesService favoritosService) {
        this.repositorio = repositorio;
        this.favoritosService = favoritosService;
    }

    public void iniciar() {
        try {
            executarMenu();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Encerrando o CineLog. Até logo!");
        }
    }

    private void executarMenu() {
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
                case "9":
                    buscarPorTitulo();
                    break;
                case "10":
                    listarPorNota();
                    break;
                case "11":
                    listarPorGenero();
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
        System.out.println("--- Extras ---");
        System.out.println("[9] Buscar filme por título");
        System.out.println("[10] Listar filmes por nota (maior para menor)");
        System.out.println("[11] Listar filmes por gênero");
        System.out.println("[0] Sair");
        System.out.print("Escolha uma opção: ");
    }

    private String lerTextoObrigatorio(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("Campo obrigatório. Tente novamente.");
            } else {
                return entrada;
            }
        }
    }

    private String lerTexto(String rotulo, String valorAtual) {
        System.out.print(rotulo + " [" + valorAtual + "]: ");
        String entrada = scanner.nextLine().trim();
        return entrada.isEmpty() ? valorAtual : entrada;
    }

    private Long lerLong(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Long.parseLong(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um ID numérico válido.");
            }
        }
    }

    private int lerAno(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            Integer ano = converterAno(scanner.nextLine().trim());
            if (ano != null) {
                return ano;
            }
        }
    }

    private int lerAno(String rotulo, int valorAtual) {
        while (true) {
            System.out.print(rotulo + " [" + valorAtual + "]: ");
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                return valorAtual;
            }
            Integer ano = converterAno(entrada);
            if (ano != null) {
                return ano;
            }
        }
    }

    private Integer converterAno(String entrada) {
        int anoAtual = Year.now().getValue();
        try {
            int ano = Integer.parseInt(entrada);
            if (ano < ANO_MINIMO || ano > anoAtual) {
                System.out.println("O ano deve estar entre " + ANO_MINIMO + " e " + anoAtual + ".");
                return null;
            }
            return ano;
        } catch (NumberFormatException e) {
            System.out.println("Digite um número inteiro válido.");
            return null;
        }
    }

    private double lerNota(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            Double nota = converterNota(scanner.nextLine().trim());
            if (nota != null) {
                return nota;
            }
        }
    }

    private double lerNota(String rotulo, Double valorAtual) {
        while (true) {
            System.out.print(rotulo + " [" + String.format(Locale.US, "%.1f", valorAtual) + "]: ");
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                return valorAtual;
            }
            Double nota = converterNota(entrada);
            if (nota != null) {
                return nota;
            }
        }
    }

    private Double converterNota(String entrada) {
        try {
            double nota = Double.parseDouble(entrada.replace(',', '.'));
            if (Double.isNaN(nota) || nota < 0.0 || nota > 10.0) {
                System.out.println("A nota deve estar entre 0 e 10.");
                return null;
            }
            return nota;
        } catch (NumberFormatException e) {
            System.out.println("Digite uma nota válida (ex: 8.5).");
            return null;
        }
    }

    private void imprimirFilmes(List<Movie> filmes, String mensagemVazia) {
        if (filmes.isEmpty()) {
            System.out.println(mensagemVazia);
            return;
        }
        for (Movie f : filmes) {
            System.out.println(f);
        }
    }

    private void cadastrarFilme() {
        System.out.println("--- Cadastrar filme ---");

        String titulo = lerTextoObrigatorio("Título: ");
        String diretor = lerTextoObrigatorio("Diretor: ");
        int ano = lerAno("Ano de lançamento: ");
        String genero = lerTextoObrigatorio("Gênero: ");
        double nota = lerNota("Nota (0 a 10): ");

        Movie salvo = repositorio.salvar(new Movie(titulo, diretor, ano, genero, nota));
        System.out.println("Filme cadastrado com ID " + salvo.getId() + ".");
    }

    private void listarFilmes() {
        System.out.println("--- Filmes cadastrados ---");
        imprimirFilmes(repositorio.listarTodos(), "Nenhum filme cadastrado.");
    }

    private void buscarFilme() {
        System.out.println("--- Buscar filme por ID ---");
        Long id = lerLong("ID do filme: ");

        Optional<Movie> resultado = repositorio.buscarPorId(id);
        if (resultado.isPresent()) {
            System.out.println(resultado.get());
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    private void editarFilme() {
        System.out.println("--- Editar filme ---");
        Long id = lerLong("ID do filme: ");

        Optional<Movie> resultado = repositorio.buscarPorId(id);
        if (!resultado.isPresent()) {
            System.out.println("Filme não encontrado.");
            return;
        }

        Movie filme = resultado.get();
        System.out.println("Dados atuais: " + filme);
        System.out.println("Pressione Enter para manter o valor atual.");

        String titulo = lerTexto("Título", filme.getTitulo());
        String diretor = lerTexto("Diretor", filme.getDiretor());
        int ano = lerAno("Ano de lançamento", filme.getAnoDeLancamento());
        String genero = lerTexto("Gênero", filme.getGenero());
        double nota = lerNota("Nota (0 a 10)", filme.getNota());

        filme.setTitulo(titulo);
        filme.setDiretor(diretor);
        filme.setAnoDeLancamento(ano);
        filme.setGenero(genero);
        filme.setNota(nota);

        repositorio.atualizar(filme);
        System.out.println("Filme atualizado com sucesso.");
    }

    private void removerFilme() {
        System.out.println("--- Remover filme ---");
        Long id = lerLong("ID do filme: ");

        Optional<Movie> resultado = repositorio.buscarPorId(id);
        if (!resultado.isPresent()) {
            System.out.println("Filme não encontrado.");
            return;
        }

        System.out.println(resultado.get());
        System.out.print("Confirma a remoção? (S/N): ");
        String resposta = scanner.nextLine().trim();

        if (resposta.equalsIgnoreCase("S")) {
            repositorio.remover(id);
            favoritosService.remover(id);
            System.out.println("Filme removido com sucesso.");
        } else {
            System.out.println("Remoção cancelada.");
        }
    }

    private void verFavoritos() {
        System.out.println("--- Favoritos ---");
        imprimirFilmes(favoritosService.listarFavoritos(), "Nenhum favorito adicionado ainda.");
    }

    private void adicionarFavoritos() {
        System.out.println("--- Adicionar favorito(s) ---");
        if (repositorio.listarTodos().isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        String entrada = lerTextoObrigatorio("IDs dos filmes (separados por vírgula): ");
        List<Movie> adicionados = new ArrayList<>();

        for (String parte : entrada.split(",", -1)) {
            String valor = parte.trim();
            if (valor.isEmpty()) {
                System.out.println("Aviso: valor vazio ignorado.");
                continue;
            }

            Long id;
            try {
                id = Long.parseLong(valor);
            } catch (NumberFormatException e) {
                System.out.println("Aviso: \"" + valor + "\" não é um ID numérico válido.");
                continue;
            }

            switch (favoritosService.adicionar(id)) {
                case NAO_EXISTE:
                    System.out.println("Aviso: filme com ID " + id + " não encontrado.");
                    break;
                case JA_FAVORITO:
                    System.out.println("Aviso: filme com ID " + id + " já está nos favoritos.");
                    break;
                case ADICIONADO:
                    repositorio.buscarPorId(id).ifPresent(adicionados::add);
                    break;
            }
        }

        if (adicionados.isEmpty()) {
            System.out.println("Nenhum filme foi adicionado aos favoritos.");
            return;
        }
        System.out.println("Filme(s) adicionado(s) aos favoritos:");
        for (Movie f : adicionados) {
            System.out.println(f);
        }
    }

    private void removerFavorito() {
        System.out.println("--- Remover dos favoritos ---");
        if (favoritosService.listarFavoritos().isEmpty()) {
            System.out.println("Nenhum favorito adicionado ainda.");
            return;
        }

        Long id = lerLong("ID do filme: ");
        if (favoritosService.remover(id)) {
            System.out.println("Filme com ID " + id + " removido dos favoritos.");
        } else {
            System.out.println("O filme com ID " + id + " não está nos favoritos.");
        }
    }

    private void buscarPorTitulo() {
        System.out.println("--- Buscar filme por título ---");
        if (repositorio.listarTodos().isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }
        String trecho = lerTextoObrigatorio("Título (ou parte dele): ");
        imprimirFilmes(repositorio.buscarPorTitulo(trecho), "Nenhum filme encontrado com esse título.");
    }

    private void listarPorNota() {
        System.out.println("--- Filmes por nota (maior para menor) ---");
        imprimirFilmes(repositorio.listarPorNotaDecrescente(), "Nenhum filme cadastrado.");
    }

    private void listarPorGenero() {
        System.out.println("--- Listar filmes por gênero ---");
        if (repositorio.listarTodos().isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }
        String genero = lerTextoObrigatorio("Gênero: ");
        imprimirFilmes(repositorio.listarPorGenero(genero), "Nenhum filme encontrado para esse gênero.");
    }
}
