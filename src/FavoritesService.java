import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FavoritesService {

    private Set<Long> favoritos = new LinkedHashSet<>();
    private MovieRepository repositorio;

    public FavoritesService(MovieRepository repositorio) {
        this.repositorio = repositorio;
    }

    public boolean adicionar(Long id) {
        return false;
    }

    public boolean remover(Long id) {
        return false;
    }

    public boolean contem(Long id) {
        return false;
    }

    public List<Movie> listarFavoritos() {
        return new ArrayList<>();
    }
}
