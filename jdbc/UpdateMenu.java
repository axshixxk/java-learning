import java.sql.*;
class UpdateMenu {
    public static void main(String[] args){
    String url="jdbc:mysql://localhost:3306/hotel";
    String user="root";
    String pass="PASSWORD";
    try{
        Connection con=DriverManager.getConnection(url,user,pass);
        PreparedStatement ps=con.prepareStatement("UPDATE menu SET price=65 WHERE id=1");
        PreparedStatement ps1=con.prepareStatement("SELECT *FROM menu");
        int row=ps.executeUpdate();
        ResultSet rs=ps1.executeQuery();
        while (rs.next()) {
            int id=rs.getInt("id");
            String name=rs.getString("name");
            int price=rs.getInt("price");
            System.out.println(id+" . "+name+" - Rs."+price);
        }
        System.out.println(row+" row updated");
    }
    catch(SQLException e){
        System.out.println("ERROR: "+e);
    }
}
}
