/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Negocio;

import Modelo.Punto;

/**
 * Clase que representa un coleccion de puntos de una funcion
 * @author Jorge Orlando
 */
class Funcion {
    private Punto puntos[];

    public Funcion() {
    }

    public Punto[] getPuntos() {
        return puntos;
    }

    public void setPuntos(Punto[] puntos) {
        this.puntos = puntos;
    }
    
    
    
}
