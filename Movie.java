package cine.model;

public class Movie {
    private Integer id;
    private String titulo;
    private String director;
    private int anio;
    private int duracionMin;
    private String genero;

    public Movie() {}

    public Movie(Integer id, String titulo, String director, int anio, int duracionMin, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.duracionMin = duracionMin;
        this.genero = genero;
    }

    // getters y setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public int getDuracionMin() { return duracionMin; }
    public void setDuracionMin(int duracionMin) { this.duracionMin = duracionMin; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
