public class RepositorioArticulos {
    private static Articulo[] lista = {
            new Articulo(100, "Azucar", 20, "U"),
            new Articulo(101, "Leche", 30, "U"),
            new Articulo(102, "Aceite", 50, "U"),
            new Articulo(103, "Sal", 45, "U"),
            new Articulo(104, "Fideos", 15, "U"),
            new Articulo(105, "Arroz", 28, "U"),
            new Articulo(106, "Galletas", 26, "U"),
            new Articulo(107, "Carne Molida", 220, "KG"),
            new Articulo(108, "Shampoo", 42, "U"),
            new Articulo(109, "Queso Mantecoso", 178, "KG"),
            new Articulo(110, "Jamon Cocido", 320, "KG"),
            new Articulo(111, "Naranjas", 80, "KG")
    };

    public static Articulo buscarPorCodigo(int codigo) {
        for (Articulo a : lista) {
            if (a.getCodigo() == codigo) {
                return a;
            }
        }
        return null;
    }
}
