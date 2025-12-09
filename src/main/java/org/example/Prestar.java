package org.example;

import java.time.LocalDateTime;// cambie todo lo que ponia "LocalData" y puse "LocalDateTime"

public class Prestar {

        private Usuario usuario;
        private Libro libro;
        private LocalDateTime fechaInicio;
        private LocalDateTime fechaFinEstimada;
        private boolean devuelto;

        public Prestar(Usuario usuario, Libro libro, LocalDateTime fechaInicio, LocalDateTime fechaFinEstimada) {
            this.usuario = usuario;
            this.libro = libro;
            this.fechaInicio = fechaInicio; // no usa this
            this.fechaFinEstimada = fechaFinEstimada;
            devuelto = false;
        }

        public Usuario getUsuario() {
            return usuario;
        }

        public Libro getLibro() {
            return libro;
        }

        public LocalDateTime getFechaInicio() {
            return fechaInicio;
        }

        public LocalDateTime getFechaFinEstimada() {
            return fechaFinEstimada;
        }

        public boolean isDevuelto() {
            return devuelto;
        }

        public void marcarDevuelto() {
            devuelto = true;
            libro.devolver();
        }

        public int calcularRetrasoEnDias(LocalDateTime hoy) { //cambio el "ivoid" que estaba escrito y pongo "int"
            int dias = 0;
            if (hoy == null) {
                return -1;
            }
            if (hoy.isAfter(fechaFinEstimada) || hoy.isBefore(fechaFinEstimada)) {

                dias = hoy.getDayOfYear() - fechaFinEstimada.getDayOfYear();
                if (dias < 0) {
                    dias = dias * -1;
                }
                if (dias > 0 && dias < 0) {
                    dias = 0;
                }
            } else if (hoy.equals(fechaFinEstimada)) {
                dias = 1;
            }
            return dias;
        }
    }
