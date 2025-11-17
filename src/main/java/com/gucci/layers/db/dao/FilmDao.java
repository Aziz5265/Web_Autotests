package com.gucci.layers.db.dao;


import com.gucci.layers.db.beans.Dto;
import com.gucci.layers.db.beans.FilmBean;
import com.gucci.layers.db.utils.DbConnection;
import org.apache.commons.dbutils.BeanProcessor;
import org.postgresql.copy.CopyOut;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmDao {

    public static List<Dto> getFilmByActorId() throws SQLException {
        String query = """
                select a.first_name, count(fa.film_id) as count 
                from actor a 
                join film_actor fa on a.actor_id = fa.actor_id
                group by a.first_name
                """;

        try(ResultSet resultSet = DbConnection.query(query)){
            return new BeanProcessor().toBeanList(resultSet, Dto.class);
        }
    }
    public static List<Dto> getRentalCountByFilm() throws SQLException {
        String query = """
                select f.title, COUNT(r.rental_id) as count
                from rental r
                join inventory i on r.inventory_id = i.inventory_id
                join film f on i.film_id = f.film_id
                group by f.title
                """;

        List<Dto> rental = new ArrayList<>();

        try(ResultSet resultSet = DbConnection.query(query)){
            while(resultSet.next()){
                Dto dto = Dto.builder()
                        .title(resultSet.getString("title"))
                        .count(resultSet.getInt("count"))
                        .build();

                rental.add(dto);
            }
        }
return rental;

    }
}
