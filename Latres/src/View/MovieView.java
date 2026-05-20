/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MovieController;
import Model.Movie;
import javax.swing.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class MovieView extends javax.swing.JFrame {
    MovieController Controller = new MovieController();
    DefaultTableModel Model;
    List<Movie> movieList;
    int selectedId = -1;
    
    public MovieView()
    {
        initComponents();
        showMovie();
    }
    
    public void showMovie()
    {
        String[] kolom = {"Judul", "Alur", "Penokohan", "Akting", "Nilai"};
        
        Model = new DefaultTableModel(null, kolom);
        movieList = Controller.getMovies();
        
        for(Movie m : movieList)
        {
            Object[] data = {m.getJudul(), m.getAlur(), m.getPenokohan(), m.getAkting(), m.getRating()};
            Model.addRow(data);
        }
        tableMovie.setModel(Model);
    }
    
    @SuppressWarnings("unchecked")
    private void initComponents() 
    {
        jScrollPane1 = new javax.swing.JScrollPane();
        tableMovie = new javax.swing.JTable();

        txtJudul = new javax.swing.JTextField();
        txtAlur = new javax.swing.JTextField();
        txtPenokohan = new javax.swing.JTextField();
        txtAkting = new javax.swing.JTextField();

        btnTambah = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        
        lblJudul = new javax.swing.JLabel();
        lblAlur = new javax.swing.JLabel();
        lblPenokohan = new javax.swing.JLabel();
        lblAkting = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        
        tableMovie.addMouseListener(new java.awt.event.MouseAdapter() 
        {
            public void mouseClicked(java.awt.event.MouseEvent evt) 
            {
                tableMovieMouseClicked(evt);
            }
        });
        
        jScrollPane1.setViewportView(tableMovie);
        
        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 20, 400, 300);
        
        lblJudul.setText("Judul");
        lblJudul.setBounds(450, 20, 100, 20);
        getContentPane().add(lblJudul);
        txtJudul.setBounds(450, 40, 150, 25);
        getContentPane().add(txtJudul);
        
        lblAlur.setText("Alur");
        lblAlur.setBounds(450, 70, 100, 20);
        getContentPane().add(lblAlur);
        txtAlur.setBounds(450, 90, 150, 25);
        getContentPane().add(txtAlur);
        
        lblPenokohan.setText("Penokohan");
        lblPenokohan.setBounds(450, 120, 100, 20);
        getContentPane().add(lblPenokohan);
        txtPenokohan.setBounds(450, 140, 150, 25);
        getContentPane().add(txtPenokohan);
        
        lblAkting.setText("Akting");
        lblAkting.setBounds(450, 170, 100, 20);
        getContentPane().add(lblAkting);
        txtAkting.setBounds(450, 190, 150, 25);
        getContentPane().add(txtAkting);

        btnTambah.setText("Tambah");
        btnTambah.setBounds(470, 240, 100, 30);
        getContentPane().add(btnTambah);
        
        btnUpdate.setText("Update");
        btnUpdate.setBounds(470, 280, 100, 30);
        getContentPane().add(btnUpdate);

        btnDelete.setText("Delete");
        btnDelete.setBounds(470, 320, 100, 30);
        getContentPane().add(btnDelete);

        btnClear.setText("Clear");
        btnClear.setBounds(470, 360, 100, 30);
        getContentPane().add(btnClear);

        btnTambah.addActionListener(evt -> tambahMovie());
        btnUpdate.addActionListener(evt -> updateMovie());
        btnDelete.addActionListener(evt -> deleteMovie());
        btnClear.addActionListener(evt -> clearForm());
        
        setSize(650, 450);
        setLocationRelativeTo(null);
    }      
    
    private void tambahMovie()
    {
        String judul = txtJudul.getText();
        double alur = Double.parseDouble(txtAlur.getText());
        double penokohan = Double.parseDouble(txtPenokohan.getText());
        double akting = Double.parseDouble(txtAkting.getText());
        double rating = (alur + penokohan + akting) / 3;
        Controller.insertMovie(judul, alur, penokohan, akting, rating);
        JOptionPane.showMessageDialog(null, "Data Movie Berhasil Ditambahkan");
        showMovie();
    }

    private void updateMovie()
    {
        Movie m = new Movie();
        m.setId(selectedId);
        m.setJudul(txtJudul.getText());
        m.setAlur(Double.parseDouble(txtAlur.getText()));
        m.setPenokohan(Double.parseDouble(txtPenokohan.getText()));
        m.setAkting(Double.parseDouble(txtAkting.getText()));
        double rating =(m.getAlur() + m.getPenokohan() + m.getAkting()) / 3;
        m.setRating(rating);

        Controller.updateMovie(m);
        JOptionPane.showMessageDialog(null, "Data berhasil diupdate");
        showMovie();
    }

    private void deleteMovie()
    {
        Controller.deleteMovie(selectedId);
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        showMovie();
    }

    private void clearForm()
    {
        txtJudul.setText("");
        txtAlur.setText("");
        txtPenokohan.setText("");
        txtAkting.setText("");

        selectedId = -1;
    }

    private void tableMovieMouseClicked(java.awt.event.MouseEvent evt)
    {
        int baris = tableMovie.getSelectedRow();
        Movie m = movieList.get(baris);
        selectedId = m.getId();
        txtJudul.setText(m.getJudul());
        txtAlur.setText(String.valueOf(m.getAlur()));
        txtPenokohan.setText(String.valueOf(m.getPenokohan()));
        txtAkting.setText(String.valueOf(m.getAkting()));
    }

    public static void main(String args[])
    {
        java.awt.EventQueue.invokeLater(() -> {new MovieView().setVisible(true);});
    }

    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUpdate;

    private javax.swing.JScrollPane jScrollPane1;

    private javax.swing.JTable tableMovie;

    private javax.swing.JTextField txtAkting;
    private javax.swing.JTextField txtAlur;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextField txtPenokohan;
    
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblAlur;
    private javax.swing.JLabel lblPenokohan;
    private javax.swing.JLabel lblAkting;
}