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
}
