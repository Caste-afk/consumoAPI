package org.example;

import java.sql.*;

public class Database{
    private Connection connection = null;
    private static Database istance = null;


    private Database() throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:Database.db");
    }

    public static Database getInstance() throws SQLException{
        if(istance == null){
            istance = new Database();
        }

        return istance;
    }

    public void insertPokemon(int id, String nome, String type1, String type2){
        //prova connessione
        if(!testConnection()){
            throw new RuntimeException("Impossibile collegarsi al db");
        }
        //preparazione query

        String query = "INSERT INTO pokemon(id, nome, tipo1, tipo2) VALUES(" + id + ", '" + nome + "', '" + type1 + "', '" + type2 + "');";

        try{
            PreparedStatement statement = connection.prepareStatement(query);
            statement.execute();
        }catch(SQLException e){
            throw new RuntimeException("Inserimento fallito! " + e.getMessage());
        }
    }

    public boolean controllaSePresente(String nome) {
        if (!testConnection()) {
            throw new RuntimeException("Impossibile collegarsi al db");
        }

        String query = "SELECT nome FROM pokemon WHERE nome = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nome);

            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Errore durante l'esecuzione della query", e);
        }
    }

    public String getValoriPokemon(String nome){//ritorna valori del pokemon presi dal database
    }

    private Boolean testConnection(){
        try {
            return  connection.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }

}