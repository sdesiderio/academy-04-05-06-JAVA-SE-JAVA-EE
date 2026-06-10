package sys.connection;

import java.sql.*;

public class ConnectionManager implements DbParameters {


    //inizializza e restituisce una connection
    public static Connection getConnection() throws ClassNotFoundException, SQLException {

        Class.forName(dbDriver);

        return DriverManager.getConnection(dbUrl, dbUser, dbPass);

    }

    /*
    inizializza un oggetto PreparedStatement usando una connessione già aperta
    passata in input e uno sctript sql passato in input
    Lo script sql potrà essere di
    insert
    update
    delete
     */
    public static PreparedStatement getPreparedStatement(Connection con, String sql) throws SQLException {

        return con.prepareStatement(sql);

    }

    /*
    metodo che restituisce un oggetto PreparedStatement con salvata l'informazione
    del valore della PK inserita
     */
    public static PreparedStatement getPreparedStatementWithKey(Connection con, String sql) throws SQLException{

        /*
        la porzione di codice Statement.RETURN_GENERATED_KEYS è uno strumento
        JDBC che consente di salvare nell'oggetto PreparedStatement il valore
        della pk inserita
         */
        return con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

    }


    /*
    metodo che restituisce la chiave recuperata da un oggetto
    PreparedStatement che ha salvato precedentemente l'informazione
     */
    public static int getKey(ResultSet rs) throws SQLException{

        int key = 0;

        if(rs.next()){

            key = rs.getInt(1);
        }

        return key;

    }

    /*
    restituisce un ResultSet con dentro tutte le informazioni
    recuperate dal database in base allo script sql passato in input
     */
    public static ResultSet getResultSet(Connection con, String sql) throws SQLException {

        return con.createStatement().executeQuery(sql);

    }


    // chiude una connessione già aperta, quella che viene passata in input
    public static void closeConnection(Connection con) throws SQLException {

        con.close();

    }


}
