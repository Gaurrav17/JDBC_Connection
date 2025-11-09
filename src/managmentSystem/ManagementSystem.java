package managmentSystem;

import java.sql.*;
import java.util.Scanner;

public class ManagementSystem {

    private static final String url = "jdbc:mysql://localhost:3306/hospital";

    private static final String userName = "root";

    private static final String password = "Gaurav@121";


    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        Scanner sc = new Scanner(System.in);

        try {


            Connection con = DriverManager.getConnection(url, userName, password);
            Patients patient = new Patients(con, sc);
            Doctor doctor = new Doctor(con);

            while (true) {
                System.out.println("1 Add Patients");
                System.out.println("2 View Patients");
                System.out.println("3 View Doctors");
                System.out.println("4 Book Appointment");
                System.out.println("5 Exit");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        patient.addPatients();
                        break;
                    case 2:
                        patient.viewPatients();
                        break;
                    case 3:
                        doctor.viewdoctors();
                        break;
                    case 4:
                        // book appointment
                        bookAppointments(patient, doctor, con, sc);
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Enter Valid Number");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void bookAppointments(Patients patient, Doctor doctor, Connection con, Scanner sc){
        System.out.println("Enter patients Id:");
        int patientId = sc.nextInt();
        System.out.println("Enter Doctors Id:");
        int doctorId = sc.nextInt();
        System.out.println("Enter Spointments Date in DD-MM-YYYY");
        String Appoitmentdate = sc.next();

        if(patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)){
              if(checkAvailiablity(doctorId, Appoitmentdate, con)){
                 String query =  "INSERT INTO APPOINTMENTS(PATIENT_ID, DOCTOR_ID, appointments_date) VALUES(?, ?, ?)";
                 try {
                     PreparedStatement stmt = con.prepareStatement(query);
                     stmt.setInt(1, patientId);
                     stmt.setInt(2, doctorId);
                     stmt.setString(3, Appoitmentdate);

                     int affectedRow = stmt.executeUpdate();

                     if(affectedRow>0){
                        System.out.println("Appointment Book Succesfully ");
                     }
                     else{
                         System.out.println("Appointment Does Not Book Succesfully ");
                     }
                 }
                 catch(SQLException e){
                     e.printStackTrace();
                 }
              }
              else{
                  System.out.println("Doctor is not availaible in this date ");
              }
        }
        else{
            System.out.println("Either Doctor or Patient does not exist!!");
        }



    }

    public static boolean checkAvailiablity(int doctorId, String Appoitmentdate, Connection con){

        String query = "SELECT COUNT(*) FROM APPOINTMENTS WHERE DOCTOR_ID = ? AND appointments_date = ?";

        try {
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, doctorId);
            stmt.setString(2, Appoitmentdate);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int count = rs.getInt(1);
                if(count==0){
                    return true;
                }
                else{
                    return false;
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    return false;
    }


}
