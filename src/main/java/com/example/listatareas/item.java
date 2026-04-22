package com.example.listatareas;

public class item {

    private String name;
    private String hora;

    public item(String name, String hora) {
        this.name = name;
        this.hora = hora;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
}
