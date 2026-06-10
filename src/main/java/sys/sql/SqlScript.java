package sys.sql;

public interface SqlScript {

   public String sqlInsert = "insert into student (first_name,last_name,age) values (?,?,?)";
   public String sqlUpdate = "update student set first_name=?,last_name=?,age=? where id=?";
   public String sqlDelete = "delete from student where id=?";
   public String sqlRead = "select * from student";

}
