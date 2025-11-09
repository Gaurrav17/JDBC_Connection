package managmentSystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patients {

    private Connection con;
    private Scanner sc;

    public Patients(Connection con, Scanner sc){
        this.con = con;
        this.sc = sc;
    }

    public void addPatients(){
        System.out.println("Enter Patients Name: ");
        String name = sc.next();
        sc.nextLine();
        System.out.println("Enter Patients Age: ");
        int Age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Patients Gender: ");
        String Gender = sc.next();

        try{

            String query = "Insert INTO patients(name, AGE, GENDER) VALUES(? ,? ,?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setInt(2, Age);
            stmt.setString(3, Gender);

            int affectedrows = stmt.executeUpdate();

            if(affectedrows>0){
                System.out.println("Patient Added Sucessdully!!");
            }
            else{
                System.out.println("Failed to add patient!!");
            }

        }
        catch(SQLException e){
           e.printStackTrace();
        }
    }


    public void viewPatients(){


        String query = "SELECT * FROM PATIENTS";

        try{
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Your data for patients is as follows ");
            System.out.println();
            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int Age = rs.getInt("Age");
                String Gender = rs.getString("Gender");
               System.out.println(id + "      " + name + "       " + Age + "     " + Gender);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

  public boolean getPatientById(int id){
        try {
            String query = "SELECT * FROM patients WHERE id = ?";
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
