import java.sql.*;
/*import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;*/
public class JDBCdemo
{
    public static void read()throws Exception
    { 

        
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        String query="select*from std";

        Class.forName("com.mysql.jdbc.Driver");
        Connection con= DriverManager.getConnection(url,userName,passWord);
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(query);

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(3));
        }
        con.close();
    }
    public static void insert()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        String query="insert into std values (4,'Vicky',10.0)";

        Class.forName("com.mysql.jdbc.Driver");
        Connection con=DriverManager.getConnection(url,userName,passWord);
        Statement st=con.createStatement();
        int Rows=st.executeUpdate(query);

        System.out.println("No.OF Rows Affected : "+Rows);
        con.close();
    }
    public static void pst()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        String query="insert into std values(?,?,?);";

        int id=5;
        String name="Vignesh";
        float salary=82;

        Connection con=DriverManager.getConnection(url,userName,passWord);
        PreparedStatement pst=con.prepareStatement(query);
        
        pst.setInt(1,id);
        pst.setString(2,name);
        pst.setFloat(3,salary);

        int Rows = pst.executeUpdate();
        System.out.println("No.OF Rows Affected : "+Rows);
        con.close();
    }
    public static void delete()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        int id=5;
        String query="delete from std where sno= "+id;

        Class.forName("com.mysql.jdbc.Driver");
        Connection con=DriverManager.getConnection(url, userName, passWord);
        Statement st=con.createStatement();
        int Rows=st.executeUpdate(query);

        System.out.println("No.OF Rows Deleted : "+Rows);
    
        con.close();
    }
    public static void update()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        int id=1;
        String query="update std set gpa=8.5 where sno="+id;

        Class.forName("com.mysql.jdbc.Driver");
        Connection con=DriverManager.getConnection(url, userName, passWord);
        Statement st=con.createStatement();
        int Rows=st.executeUpdate(query);

        System.out.println("No.OF Rows Updated : "+Rows);
    
        con.close();
    }
    public static void sp()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        
        Class.forName("com.mysql.jdbc.Driver");

        Connection con=DriverManager.getConnection(url,userName,passWord);
        CallableStatement cst=con.prepareCall("{call Getstd()}");
        ResultSet rs=cst.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getInt(1));
            System.out.println(rs.getString(2));
            System.out.println(rs.getFloat(3));
        }
        con.close();
    }
    public static void sp2()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        int id=3;

        Class.forName("com.mysql.jdbc.Driver");

        Connection con=DriverManager.getConnection(url,userName,passWord);
        CallableStatement cst=con.prepareCall("{call Getstdid(?)}");
        cst.setInt(1,id);
        ResultSet rs=cst.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getInt(1));
            System.out.println(rs.getString(2));
            System.out.println(rs.getFloat(3));
        }
        con.close();
    }
    public static void sp3()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";
        int id=3;

        Class.forName("com.mysql.jdbc.Driver");

        Connection con=DriverManager.getConnection(url,userName,passWord);
        CallableStatement cst=con.prepareCall("{call Getstdname(?,?)}");
        cst.setInt(1,id);
        cst.registerOutParameter(2,Types.VARCHAR);
        cst.executeQuery();
        System.out.println(cst.getString(2));
        con.close();
    }
    public static void batch()throws Exception
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
        String userName="root";
        String passWord="balaji";

        String query1="update std set gpa=8.9 where sno=1";
        String query2="update std set gpa=8.9 where sno=2";
        String query3="update std set gpa=8.9 where sno=3";
        String query4="update std set gpa=8.9 where sno=4";

        Class.forName("com.mysql.jdbc.Driver");

        Connection con=DriverManager.getConnection(url,userName,passWord);
        Statement st=con.createStatement();
        con.setAutoCommit(false);
        
        st.addBatch(query1);
        st.addBatch(query2);
        st.addBatch(query3);
        st.addBatch(query4);
        
        int res[]=st.executeBatch();

        for(int i:res)
        {
            if(i>0)
            {
            System.out.println("Rows Affected : "+i);
            }
        else
        {
          con.rollback();
        }
    }
        con.commit();
        con.close();
    }
    public static void main(String args[])throws Exception
    {
     /*read();
     insert();   
     pst();
     delete();
     update();
     sp();
     sp2();
     sp3();*/
     batch();
    }
}
/*create database Balaji;
use Balaji;
create table std (sno int,sname varchar(15),Gpa float);
insert into std values (1,'Balaji',9.8),(2,'Samritha',8.4),(3,'Chrisly',8.7);
select*from std;
desc std;  
delete from std where sno=4;

delimiter $$
create procedure Getstd()
begin
select * from std;
end $$
delimiter ;
call Getstd();

delimiter $$
create procedure Getstdid(in id int)
begin
select * from std where sno=id;
end $$
delimiter ;
call Getstdid(3);

delimiter $$
create procedure Getstdname(in id int,out name varchar(20))
begin
select sname from std where sno=id into name;
end $$
delimiter ;
select @name;
call Getstdname(3,@name);

select*from std; */