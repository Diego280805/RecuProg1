public class Main {
    public static void main(String[] args) {
        Biblioteca biblio = new Biblioteca("Biblioteca Central", 10);

        biblio.agregarPublicacion(new Libro("El Quijote", 1605, "Cervantes"));
        biblio.agregarPublicacion(new Revista("National Geographic", 2022, 150));
        biblio.agregarPublicacion(new Libro("1984", 1949, "George Orwell"));
        biblio.agregarPublicacion(new Revista("Science Today", 2023, 88));

        System.out.println("📚 Catálogo original:");
        biblio.mostrarCatalogo();

        biblio.ordenarPorAnioDesc();
        System.out.println("\n📚 Catálogo ordenado por año descendente:");
        biblio.mostrarCatalogo();

        String tituloBuscado = "1984";
        Publicacion encontrada = biblio.buscarPorTitulo(tituloBuscado);
        System.out.println("\n🔍 Resultado de búsqueda por título \"" + tituloBuscado + "\":");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarDatos());
        } else {
            System.out.println("No se encontró la publicación.");
        }

        IGestionPrestamos usuario = new Usuario(); //
        usuario.agregarPrestamo(new Libro("1984", 1949, "George Orwell"));
        usuario.agregarPrestamo(new Revista("Science Today", 2023, 88));

        System.out.println("\n📖 Préstamos registrados:");
        usuario.mostrarPrestamos();
    }
}