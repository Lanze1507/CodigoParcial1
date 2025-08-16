public class Enfermedad {
    private String codigo;
    private String descripcion;
    private String sintomas;

    public Enfermedad(String codigo, String descripcion, String sintomas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.sintomas = sintomas;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }
}