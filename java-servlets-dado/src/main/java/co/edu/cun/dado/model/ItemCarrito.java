package co.edu.cun.dado.model;

import java.io.Serializable;

public class ItemCarrito implements Serializable {
    private Producto producto;
    private int cantidad;
    private String talla;

    public ItemCarrito() {
    }

    public ItemCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.talla = "Única";
    }

    public ItemCarrito(Producto producto, int cantidad, String talla) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.talla = (talla != null && !talla.trim().isEmpty()) ? talla.trim() : "Única";
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public double getSubtotal() {
        if (producto != null) {
            return producto.getPrecio() * cantidad;
        }
        return 0.0;
    }
}
