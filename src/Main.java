public class Main {

    public static void main(String[] args) {
        MovieRepository repositorio = new MovieRepository();
        FavoritesService favoritosService = new FavoritesService(repositorio);
        MenuHandler menu = new MenuHandler(repositorio, favoritosService);
        menu.iniciar();

        System.out.println("Programa finalizado.");
    }
}
