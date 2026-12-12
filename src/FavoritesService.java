import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class FavoritesService {

    public enum ResultadoAdicao {
        ADICIONADO,
        JA_FAVORITO,
        NAO_EXISTE
    }

    private final Set<Long> favoritos = new LinkedHashSet<>();
    private final MovieRepository repositorio;

    public FavoritesService(MovieRepository repositorio) {
        this.repositorio = repositorio;
    }

    public ResultadoAdicao adicionar(Long id) {
        if (id == null || !repositorio.existePorId(id)) {
            return ResultadoAdicao.NAO_EXISTE;
        }
        if (!favoritos.add(id)) {
            return ResultadoAdicao.JA_FAVORITO;
        }
        return ResultadoAdicao.ADICIONADO;
    }

    public boolean remover(Long id) {
        return favoritos.remove(id);
    }

    public boolean contem(Long id) {
        return favoritos.contains(id);
    }

    public List<Movie> listarFavoritos() {
        return favoritos.stream()
                .map(repositorio::buscarPorId)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
    }
}
