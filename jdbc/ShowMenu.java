import java.sql.*;
public class ShowMenu {
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/hotel";
        String user="root";
        String pass="PASSWORD";
        try{
            Connection con=DriverManager.getConnection(url,user,pass);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT * FROM menu");

            while(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                int price=rs.getInt("price");
                System.out.println(id+" . "+name+" - Rs."+price);
            }
        }
        catch(SQLException e){
            System.out.println("Error: "+e);
        }
    }
}
