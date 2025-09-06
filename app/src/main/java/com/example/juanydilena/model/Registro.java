package com.example.juanydilena.model;

public class Registro {
    private long id;
    private String sexo;
    private String nacionalidad;
    private String huellas; // "si"/"no" o texto libre
    private String iris;    // "si"/"no" o texto libre
    private double tiempoSegundos;
    private long createdAt;

    public Registro() { }

    public Registro(String sexo, String nacionalidad, String huellas, String iris, double tiempoSegundos) {
        this.sexo = sexo;
        this.nacionalidad = nacionalidad;
        this.huellas = huellas;
        this.iris = iris;
        this.tiempoSegundos = tiempoSegundos;
        this.createdAt = System.currentTimeMillis();
    }

    // ...existing code...
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
    public String getHuellas() { return huellas; }
    public void setHuellas(String huellas) { this.huellas = huellas; }
    public String getIris() { return iris; }
    public void setIris(String iris) { this.iris = iris; }
    public double getTiempoSegundos() { return tiempoSegundos; }
    public void setTiempoSegundos(double tiempoSegundos) { this.tiempoSegundos = tiempoSegundos; }
    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return id + " | " + sexo + " | " + nacionalidad + " | " + String.format("%.2f", tiempoSegundos) + "s";
    }
}

