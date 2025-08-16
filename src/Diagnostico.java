
public class Diagnostico {
    private String codigo;
    private String nombreDiagnostico;
    private String tipoDiagnostico; // "Diagnostico por Imagen", "Diagnostico Clinico Textual", "Diagnostico Genetico"
    private String fechaDiagnostico;

    public Diagnostico(String codigo, String nombreDiagnostico, String tipoDiagnostico, String fechaDiagnostico) {
        this.codigo = codigo;
        this.nombreDiagnostico = nombreDiagnostico;
        this.tipoDiagnostico = tipoDiagnostico;
        this.fechaDiagnostico = fechaDiagnostico;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreDiagnostico() {
        return nombreDiagnostico;
    }

    public void setNombreDiagnostico(String nombreDiagnostico) {
        this.nombreDiagnostico = nombreDiagnostico;
    }

    public String getTipoDiagnostico() {
        return tipoDiagnostico;
    }

    public void setTipoDiagnostico(String tipoDiagnostico) {
        this.tipoDiagnostico = tipoDiagnostico;
    }

    public String getFechaDiagnostico() {
        return fechaDiagnostico;
    }

    public void setFechaDiagnostico(String fechaDiagnostico) {
        this.fechaDiagnostico = fechaDiagnostico;
    }
}