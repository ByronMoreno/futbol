package com.ligas.futbol.categorias;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.ligas.futbol.campeonatos.Campeonato;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String nombre;
    private String descripcion;
    private Boolean vigente = Boolean.TRUE;

    //👉 Una categoría puede tener muchos campeonatos
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "categoria")
    @JsonManagedReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    //Nuevo
    @Builder.Default
    private List<Campeonato> campeonatos = new ArrayList<>();

}
