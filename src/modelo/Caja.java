package modelo;

/**
 *
 * @author cesar
 */
public class Caja {
    
    private int id;
    private String fecha_apertura;
    private double monto_inicial;
    private String fecha_cierre;
    private double monto_final;
    private String observaciones;
    private String usuario_apertura;
    private String usuario_cierre;
    private int estado;

    public Caja(int id, String fecha_apertura, double monto_inicial, String fecha_cierre, double monto_final, String observaciones, String usuario_apertura, String usuario_cierre, int estado) {
        this.id = id;
        this.fecha_apertura = fecha_apertura;
        this.monto_inicial = monto_inicial;
        this.fecha_cierre = fecha_cierre;
        this.monto_final = monto_final;
        this.observaciones = observaciones;
        this.usuario_apertura = usuario_apertura;
        this.usuario_cierre = usuario_cierre;
        this.estado = estado;
    }

    public Caja() {
        this.id = 0;
        this.fecha_apertura = "";
        this.monto_inicial = 0;
        this.fecha_cierre = "";
        this.monto_final = 0;
        this.observaciones = "";
        this.usuario_apertura = "";
        this.usuario_cierre = "";
        this.estado = 0;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFecha_apertura() {
        return fecha_apertura;
    }

    public void setFecha_apertura(String fecha_apertura) {
        this.fecha_apertura = fecha_apertura;
    }

    public double getMonto_inicial() {
        return monto_inicial;
    }

    public void setMonto_inicial(double monto_inicial) {
        this.monto_inicial = monto_inicial;
    }

    public String getFecha_cierre() {
        return fecha_cierre;
    }

    public void setFecha_cierre(String fecha_cierre) {
        this.fecha_cierre = fecha_cierre;
    }

    public double getMonto_final() {
        return monto_final;
    }

    public void setMonto_final(double monto_final) {
        this.monto_final = monto_final;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getUsuario_apertura() {
        return usuario_apertura;
    }

    public void setUsuario_apertura(String usuario_apertura) {
        this.usuario_apertura = usuario_apertura;
    }

    public String getUsuario_cierre() {
        return usuario_cierre;
    }

    public void setUsuario_cierre(String usuario_cierre) {
        this.usuario_cierre = usuario_cierre;
    }
    
    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
}
