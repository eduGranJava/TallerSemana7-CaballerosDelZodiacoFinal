public class Caballero {
    private int id;
    private String nombre;
    private String rango;
    private String constelacion;
    private int nivelPoder;
    private String misionAsignada;
    private int nivelDificultadMision;
    private float recompensa;
    private float aporteSantuario;
    private float impuesto;

    private float recompensaAnual;
    private float exceso;
    private float recompensaNeta;

    public Caballero(int id, String nombre, String rango, String constelacion, int nivelPoder, String misionAsignada, int nivelDificultadMision, float recompensa) {
        this.id = id;
        this.nombre = nombre;
        this.rango = rango;
        this.constelacion = constelacion;
        this.nivelPoder = nivelPoder;
        this.misionAsignada = misionAsignada;
        this.nivelDificultadMision = nivelDificultadMision;
        this.recompensa = recompensa;
        this.aporteSantuario = aporteSantuario;
        this.recompensaAnual = recompensa*12;
        this.exceso = exceso;
        this.impuesto = impuesto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public String getConstelacion() {
        return constelacion;
    }

    public void setConstelacion(String constelacion) {
        this.constelacion = constelacion;
    }

    public int getNivelPoder() {
        return nivelPoder;
    }

    public void setNivelPoder(int nivelPoder) {
        this.nivelPoder = nivelPoder;
    }

    public String getMisionAsignada() {
        return misionAsignada;
    }

    public void setMisionAsignada(String misionAsignada) {
        this.misionAsignada = misionAsignada;
    }

    public int getNivelDificultadMision() {
        return nivelDificultadMision;
    }

    public void setNivelDificultadMision(int nivelDificultadMision) {
        this.nivelDificultadMision = nivelDificultadMision;
    }

    public float getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(float recompensa) {
        this.recompensa = recompensa;
    }

    public float getAporteSantuario() {
        return aporteSantuario;
    }

    public void setAporteSantuario(float aporteSantuario) {
        this.aporteSantuario = aporteSantuario;
    }

    public float getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(float impuesto) {
        this.impuesto = impuesto;
    }

    public float getRecompensaAnual() {
        return recompensaAnual;
    }

    public void setRecompensaAnual(float recompensaAnual) {
        this.recompensaAnual = recompensa*12;
    }

    public float getExceso() {
        return exceso;
    }

    public void setExceso(float exceso) {
        this.exceso = exceso;
    }

    public float getRecompensaNeta() {
        return recompensaNeta;
    }

    public void setRecompensaNeta(float recompensaNeta) {
        this.recompensaNeta = recompensaNeta;
    }

    @Override
    public String toString() {
        return "Caballero = " +
                "id: " + id +
                ", nombre: " + nombre +
                ", rango: " + rango +
                ", constelación: " + constelacion +
                ", nivel de poder: " + nivelPoder +
                ", mision asignada: " + misionAsignada +
                ", nivel de dificultad de mision: " + nivelDificultadMision +
                ", recompensa mensual: " + recompensa +
                ", aporte al Santuario: " + aporteSantuario +
                ", recompensa anual: " + recompensaAnual +
                ", impuesto: " + impuesto*100 + "%" + " (" + exceso*impuesto + ")" +
                ", recompensa neta: " + recompensaNeta;
    }
}
