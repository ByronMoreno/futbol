package com.ligas.futbol.campeonatos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ligas.futbol.categorias.Categoria;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Campeonato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Boolean vigente = Boolean.TRUE;

    //Cada campeonato pertenece a una sola categoría
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    @JsonBackReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Categoria categoria;

    ////Este getter aparecerá en el JSON como "categoriaId"
    @JsonProperty("categoriaId")
    public Long getCategoriaId() {
        return(categoria != null) ? categoria.getId() : null;
    }
}
