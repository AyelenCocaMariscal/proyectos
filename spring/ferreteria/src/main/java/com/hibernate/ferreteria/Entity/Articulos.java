package com.hibernate.ferreteria.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "articulos")
@Data //gerena getters y setters automáticamente
@NoArgsConstructor//genera un constructor sin argumentos oblogatorio para JPA
@AllArgsConstructor//genera un constructor con todos los argumentos
//lombok se encarga de generar los getters y setters, y el constructor de forma automática
public class Articulos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombrearticulo")
    private String nombrearticulo;
    @Column(name = "precio")
    private Double precio;
    @Column(name = "existencia")
    private Integer existencia;

    // @Override
    // public String toString() {
    //     return "Articulo{"+
    //     "id=" + id +
    //     ", nombreArticulo='" + nombrearticulo + '\'' +
    //     ", precio=" + precio +
    //     ", existencia=" + existencia +
    //     '}';
    // }
}
