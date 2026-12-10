import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MovieRepository {

    private Map<Long, Movie> filmes = new HashMap<>();
    private long nextId = 1L;

    public Movie salvar(Movie filme) {
        filme.setId(nextId++);
        filmes.put(filme.getId(), filme);
        return filme;
    }

    public List<Movie> listarTodos() {
        return new ArrayList<>();
    }

    public Optional<Movie> buscarPorId(Long id) {
        return Optional.empty();
    }

    public boolean atualizar(Movie filme) {
        return false;
    }

    public boolean remover(Long id) {
        return false;
    }

    public boolean existePorId(Long id) {
        return false;
    }
}
