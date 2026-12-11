import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MovieRepository {

    private final Map<Long, Movie> filmes = new LinkedHashMap<>();
    private long proximoId = 1L;

    public Movie salvar(Movie filme) {
        filme.setId(proximoId++);
        filmes.put(filme.getId(), filme);
        return filme;
    }

    public List<Movie> listarTodos() {
        return new ArrayList<>(filmes.values());
    }

    public Optional<Movie> buscarPorId(Long id) {
        return Optional.ofNullable(filmes.get(id));
    }

    public boolean atualizar(Movie filme) {
        if (filmes.containsKey(filme.getId())) {
            filmes.put(filme.getId(), filme);
            return true;
        }
        return false;
    }

    public boolean remover(Long id) {
        if (filmes.containsKey(id)) {
            filmes.remove(id);
            return true;
        }
        return false;
    }

    public boolean existePorId(Long id) {
        return filmes.containsKey(id);
    }

    public List<Movie> buscarPorTitulo(String trecho) {
        String termo = trecho.trim().toLowerCase();
        return filmes.values().stream()
                .filter(f -> f.getTitulo().toLowerCase().contains(termo))
                .collect(Collectors.toList());
    }

    public List<Movie> listarPorNotaDecrescente() {
        return filmes.values().stream()
                .sorted(Comparator.comparingDouble(Movie::getNota).reversed()
                        .thenComparing(Movie::getId))
                .collect(Collectors.toList());
    }

    public List<Movie> listarPorGenero(String genero) {
        String generoBuscado = genero.trim();
        return filmes.values().stream()
                .filter(f -> f.getGenero().equalsIgnoreCase(generoBuscado))
                .collect(Collectors.toList());
    }
}
