import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Tag {
   Connection conn;

   Tag(Connection conn){
       this.conn=conn;
   }

    void createTag(String name){
        String sql= "insert into tags (name) values (?)";
        try{
            PreparedStatement st=conn.prepareStatement(sql);
            st.setString(1,name);
            st.executeUpdate();
            System.out.println("Tag created");
        } catch(SQLException e){
            System.out.println("Error in creating tag");
        }
    }

    void fetchTags(){
       String sql="select * from tags";
       try{
           PreparedStatement st=conn.prepareStatement(sql);
           ResultSet rs = st.executeQuery();
           while (rs.next()) {
               System.out.println(
                       rs.getInt("id") + ". " + rs.getString("name")
               );
           }
           System.out.println();
       } catch(SQLException e){
           System.out.println("Error in fetching tags");
       }
    }
}
