package com.miempresa.gestioncursos.model;

import java.time.LocalDate;
import java.util.Objects;

public class Curso {
    private int idCurso;
    private String nombreCurso;
    private String duration;
    private String horario;
    private LocalDate fechaFin;
    private LocalDate fechaFins;

    // Constructor vacío
    public Curso() {}

    // Constructor con parámetros
    public Curso(int idCurso, String nombreCurso, String duration, String horario,
                 LocalDate fechaFin, LocalDate fechaFins) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.duration = duration;
        this.horario = horario;
        this.fechaFin = fechaFin;
        this.fechaFins = fechaFins;
    }

    // Constructor sin ID (para inserciones)
    public Curso(String nombreCurso, String duration, String horario,
                 LocalDate fechaFin, LocalDate fechaFins) {
        this.nombreCurso = nombreCurso;
        this.duration = duration;
        this.horario = horario;
        this.fechaFin = fechaFin;
        this.fechaFins = fechaFins;
    }

    // Getters y Setters
    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public LocalDate getFechaFins() { return fechaFins; }
    public void setFechaFins(LocalDate fechaFins) { this.fechaFins = fechaFins; }

    @Override
    public String toString() {
        return String.format("Curso [ID=%d, Nombre=%s, Duración=%s, Horario=%s, FechaFin=%s, FechaFins=%s]",
                idCurso, nombreCurso, duration, horario, fechaFin, fechaFins);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Curso curso = (Curso) o;
        return idCurso == curso.idCurso;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCurso);
    }
}