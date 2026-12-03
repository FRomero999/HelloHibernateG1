package cesur.dam.g1;

import cesur.dam.g1.models.Compra;
import cesur.dam.g1.models.Equipo;
import cesur.dam.g1.repositories.EquipoRepository;
import cesur.dam.g1.services.EquipoService;
import com.mysql.cj.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Optional;

public class main3 {
    static void main() {

        EquipoRepository repoEquipo = new EquipoRepository(
                SessionFactoryProvider.getSessionFactory()
        );


        EquipoService equipoService = new EquipoService(
                SessionFactoryProvider.getSessionFactory(),
                repoEquipo
        );

//        Transaction tx = SessionFactoryProvider.getSessionFactory()
//                .getCurrentSession()
//                .beginTransaction();
//        var s = repoEquipo.findByNombre("PEPOTE");
//        s.ifPresent(System.out::println);
//        tx.commit();
//
        //String texto = equipoService.infoEquipoById(99L);
        //System.out.println(texto);

//        var d = SessionFactoryProvider.getSessionFactory().fromTransaction(
//                session -> {
//                    //var ds = session.find(Equipo.class,4L);
//                    //System.out.println(ds);
//
//                    var ds = session.createQuery(
//                            "From Equipo e LEFT JOIN FETCH e.compras WHERE e.id= :id",
//                                    Equipo.class)
//                            .setParameter("id", 4L)
//                            .uniqueResult();
//
//                    return ds;
//                }
//        );
//        System.out.println(d);

        Equipo e = new Equipo();
        e.setNombre("Equipo TEST DAM1");

        Compra c1 = new Compra();
        c1.setFecha(LocalDate.now());
        c1.setResponsable("Francisco");
        c1.setCantidad(9);
        c1.addEquipo(e);

        Compra  c2 = new Compra();
        c2.setFecha(LocalDate.now());
        c2.setResponsable("Francisco");
        c2.setCantidad(99);
        e.addCompra(c2);

        SessionFactoryProvider.getSessionFactory().inTransaction(
                session -> {
                    session.persist(c1);
                    session.persist(c2);
                    session.persist(e);
                }
        );


    }
}
