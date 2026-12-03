package cesur.dam.g1.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@Entity
@Table(name = "Equipo")
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "categoria")
    private String categoria;

    @Column(name = "disponible")
    private Boolean disponible;

    @OneToMany( mappedBy = "equipo",
            fetch = FetchType.LAZY)
    private List<Compra> compras = new ArrayList<>();

    public void addCompra(Compra c){
        c.setEquipo(this);
        this.compras.add(c);
    }

    public void removeCompra(Compra c){
        this.compras.remove(c);
        c.setEquipo(null);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Equipo equipo = (Equipo) o;
        return Objects.equals(id, equipo.id) && Objects.equals(nombre, equipo.nombre) && Objects.equals(categoria, equipo.categoria) && Objects.equals(disponible, equipo.disponible);
    }

}