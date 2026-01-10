package modelo;

/**
 *
 * @author cesar
 */
public class Producto {
    
    private String idProducto;
    private String nombre;
    private String descripcion;
    private String marca;
    private int categoria;
    private double precio;
    private String unidadVenta;
    private int plu;
    private int pesable;
    private int proveedor;
    private int porcentajeIva;
    private int  stockActual;
    private int  stockMinimo;
    private double costoLista;
    private String  bonificacion;
    private double costoNeto;
    private double costoxunidad;
    private double ganancia;
    private String  rentas;
    private String  otroImpuesto;
    private double precioxunidad;
    private int estado;

    public Producto() {
        this.idProducto = "";
        this.nombre = "";
        this.descripcion = "";
        this.marca = "";
        this.categoria = 0;
        this.precio = 0.0;
        this.unidadVenta = "";
        this.plu = 0;
        this.pesable = 0;
        this.proveedor = 0;
        this.porcentajeIva = 0;
        this.stockActual = 0;
        this.stockMinimo = 0;
        this.costoLista = 0.0;
        this.bonificacion = "";
        this.costoNeto = 0.0;
        this.costoxunidad = 0.0;
        this.ganancia = 0.0;
        this.rentas = "";
        this.otroImpuesto = "";
        this.precioxunidad = 0.0;
        this.estado = 0;
    }

    public Producto(String idProducto, String nombre, String descripcion, String marca, int categoria, double precio, String unidadVenta, int plu, int pesable, int proveedor, int porcentajeIva, int stockActual, int stockMinimo, double costoLista, String bonificacion, double costoNeto, double costoxunidad, double ganancia, String rentas, String otroImpuesto, double precioxunidad, int estado) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.unidadVenta = unidadVenta;
        this.plu = plu;
        this.pesable = pesable;
        this.proveedor = proveedor;
        this.porcentajeIva = porcentajeIva;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.costoLista = costoLista;
        this.bonificacion = bonificacion;
        this.costoNeto = costoNeto;
        this.costoxunidad = costoxunidad;
        this.ganancia = ganancia;
        this.rentas = rentas;
        this.otroImpuesto = otroImpuesto;
        this.precioxunidad = precioxunidad;
        this.estado = estado;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getUnidadVenta() {
        return unidadVenta;
    }

    public void setUnidadVenta(String unidadVenta) {
        this.unidadVenta = unidadVenta;
    }

    public int getPlu() {
        return plu;
    }

    public void setPlu(int plu) {
        this.plu = plu;
    }

    public int getPesable() {
        return pesable;
    }

    public void setPesable(int pesable) {
        this.pesable = pesable;
    }

    public int getProveedor() {
        return proveedor;
    }

    public void setProveedor(int proveedor) {
        this.proveedor = proveedor;
    }

    public int getPorcentajeIva() {
        return porcentajeIva;
    }

    public void setPorcentajeIva(int porcentajeIva) {
        this.porcentajeIva = porcentajeIva;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public double getCostoLista() {
        return costoLista;
    }

    public void setCostoLista(double costoLista) {
        this.costoLista = costoLista;
    }

    public String getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(String bonificacion) {
        this.bonificacion = bonificacion;
    }

    public double getCostoNeto() {
        return costoNeto;
    }

    public void setCostoNeto(double costoNeto) {
        this.costoNeto = costoNeto;
    }

    public double getCostoxunidad() {
        return costoxunidad;
    }

    public void setCostoxunidad(double costoxunidad) {
        this.costoxunidad = costoxunidad;
    }

    public double getGanancia() {
        return ganancia;
    }

    public void setGanancia(double ganancia) {
        this.ganancia = ganancia;
    }

    public String getRentas() {
        return rentas;
    }

    public void setRentas(String rentas) {
        this.rentas = rentas;
    }

    public String getOtroImpuesto() {
        return otroImpuesto;
    }

    public void setOtroImpuesto(String otroImpuesto) {
        this.otroImpuesto = otroImpuesto;
    }

    public double getPrecioxunidad() {
        return precioxunidad;
    }

    public void setPrecioxunidad(double precioxunidad) {
        this.precioxunidad = precioxunidad;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    
    
    
    
    
   
    
}
