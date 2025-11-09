package managmentSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Doctor {
    private Connection con;

    public Doctor(Connection con){
        this.con = con;
    }




    public void viewdoctors(){


        String query = "SELECT * FROM DOCTOR";

        try{
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Your data for patients is as follows ");
            System.out.println();
            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String SPECILIZATION = rs.getString("SPECILIZATION");
                System.out.println(id + "      " + name + "       " + SPECILIZATION);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int id){
        try {
            String query = "SELECT * FROM DOCTOR WHERE id = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                return true;
            }
            else{
                return false;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }

        return false;
    }



}
