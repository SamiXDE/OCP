package ma.ocp.dao;

import ma.ocp.model.Employe;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeDAO {

    public void add(Employe e) throws Exception {
        String sql = "INSERT INTO employe(nom, age, date_entree, type_employe, valeur, salaire, a_risque) " +
                "VALUES(?,?,?,?,?,?,?)";
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, e.getNom());
            ps.setInt(2, e.getAge());
            ps.setDate(3, Date.valueOf(e.getDateEntree()));
            ps.setString(4, e.getTypeEmploye());
            ps.setDouble(5, e.getValeur());
            ps.setDouble(6, e.getSalaire());
            ps.setBoolean(7, e.isARisque());
            ps.executeUpdate();
        }
    }

    public void update(Employe e) throws Exception {
        String sql = "UPDATE employe SET nom=?, age=?, date_entree=?, type_employe=?, valeur=?, salaire=?, a_risque=? " +
                "WHERE id=?";
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, e.getNom());
            ps.setInt(2, e.getAge());
            ps.setDate(3, Date.valueOf(e.getDateEntree()));
            ps.setString(4, e.getTypeEmploye());
            ps.setDouble(5, e.getValeur());
            ps.setDouble(6, e.getSalaire());
            ps.setBoolean(7, e.isARisque());
            ps.setInt(8, e.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM employe WHERE id=?";
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Employe> getAll() throws Exception {
        String sql = "SELECT * FROM employe ORDER BY id";
        List<Employe> list = new ArrayList<>();

        try (Connection cn = DB.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Integer id = rs.getInt("id");
                String nom = rs.getString("nom");
                int age = rs.getInt("age");
                LocalDate dateEntree = rs.getDate("date_entree").toLocalDate();
                String type = rs.getString("type_employe");
                double valeur = rs.getDouble("valeur");
                double salaire = rs.getDouble("salaire");
                boolean risque = rs.getBoolean("a_risque");

                list.add(new Employe(id, nom, age, dateEntree, type, valeur, salaire, risque));
            }
        }
        return list;
    }

    public double getAverageSalary() throws Exception {
        String sql = "SELECT AVG(salaire) AS avgSal FROM employe";
        try (Connection cn = DB.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble("avgSal");
            return 0.0;
        }
    }
}
