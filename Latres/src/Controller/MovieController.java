package Controller;

import Db.Connector;
import java.sql.*;
import Model.Movie;
import java.util.ArrayList;
import java.util.List;

public class MovieController {

    Connection conn;

    public MovieController() {

        conn = Connector.getConnection();
    }
    
    public List<Movie> getMovies()
    {
        List<Movie> listMovie = new ArrayList<>();
        try 
        {   
            Statement statement = conn.createStatement();
            String query = "SELECT * FROM movie";
            
            ResultSet rs = statement.executeQuery(query);
            
            while (rs.next())
            {
                Movie m = new Movie();
                
                m.setId(rs.getInt("id"));
                m.setJudul(rs.getString("judul"));
                m.setAlur(rs.getDouble("alur"));
                m.setPenokohan(rs.getDouble("penokohan"));
                m.setAkting(rs.getDouble("akting"));
                m.setRating(rs.getDouble("rating"));
                
                listMovie.add(m);
            }
            
            statement.close();
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return listMovie;
    }

    public void insertMovie(String judul, double alur, double penokohan, double akting, double rating) {

        try {

            String query = "INSERT INTO movie(judul, alur, penokohan, akting, rating) " +
                           "VALUES(?, ?, ?, ?, ?)";

            PreparedStatement statement = conn.prepareStatement(query);

            statement.setString(1, judul);
            statement.setDouble(2, alur);
            statement.setDouble(3, penokohan);
            statement.setDouble(4, akting);
            statement.setDouble(5, rating);

            statement.executeUpdate();

            System.out.println("Data berhasil ditambahkan!");

            statement.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getLocalizedMessage());
        }
    }
    
    public void updateMovie(Movie m)
    {
        String query = "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, rating=? WHERE id=?";
        
        try
        {
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setString(1, m.getJudul());
            ps.setDouble(2, m.getAlur());
            ps.setDouble(3, m.getPenokohan());
            ps.setDouble(4, m.getAkting());
            ps.setDouble(5, m.getRating());
            ps.setInt(6, m.getId());

            ps.executeUpdate();

            System.out.println("Data berhasil diupdate!");
            
            ps.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public void deleteMovie(int id)
    {
        String query = "DELETE FROM movie WHERE id=?";
        
        try 
        {
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Data berhasil dihapus!");
            
            ps.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}