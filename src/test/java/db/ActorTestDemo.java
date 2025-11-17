package db;

import com.gucci.layers.db.beans.ActorBean;
import com.gucci.layers.db.dao.ActorDao;
import com.gucci.layers.db.dao.FilmDao;
import com.gucci.layers.db.utils.DbConnection;

import java.sql.SQLException;

public class ActorTestDemo {
    public static void main(String[] args) throws SQLException {
        DbConnection.openConnection("dvd rental");
//        System.out.println(ActorDao.getActor("first_name", "Penelope"));
//        FilmDao.getFilmByActorId().forEach(System.out::println);
        FilmDao.getRentalCountByFilm().forEach(System.out::println);
    }
}
