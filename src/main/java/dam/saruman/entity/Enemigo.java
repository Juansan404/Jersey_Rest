package dam.saruman.entity;

public class Enemigo {
    private String id;
    private String nombre;
    private String genero;
    private String pais_origen;
    private int nivel_amenaza;
    private boolean activo;
    private String _class;

    // Constructor vacío para JSON binding
    public Enemigo() {
    }

    // Constructor completo
    public Enemigo(String id, String nombre, String genero, String pais_origen,
                   int nivel_amenaza, boolean activo, String _class) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.pais_origen = pais_origen;
        this.nivel_amenaza = nivel_amenaza;
        this.activo = activo;
        this._class = _class;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public String getPais_origen() {
        return pais_origen;
    }

    public int getNivel_amenaza() {
        return nivel_amenaza;
    }

    public boolean isActivo() {
        return activo;
    }

    public String get_class() {
        return _class;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setPais_origen(String pais_origen) {
        this.pais_origen = pais_origen;
    }

    public void setNivel_amenaza(int nivel_amenaza) {
        this.nivel_amenaza = nivel_amenaza;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void set_class(String _class) {
        this._class = _class;
    }
}
