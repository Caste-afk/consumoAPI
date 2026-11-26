package org.example;

import java.sql.*;

public class Database{
    private Connection connection = null;
    private static Database istance = null;


    private Database() throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:registroPokemon.sqlite");
    }

    public static Database getInstance() throws SQLException{
        if(istance == null){
            istance = new Database();
        }

        return istance;
    }

    public void insertPokemon(Pokemon pokemon)  {
        //prova connessione
        if(!testConnection()){
            throw new RuntimeException("Impossibile collegarsi al db");
        }
        //preparazione query

        String query = "INSERT INTO pokemon(id, nome, tipo1, tipo2) VALUES(?, ?, ?, ?)";

        try{
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, pokemon.id());
            statement.setString(2, pokemon.name());
            statement.setString(3, pokemon.types().getFirst().type().name());
            if(pokemon.types().size() > 1)
                statement.setString(4, pokemon.types().getLast().type().name());
            else
               statement.setNull(4, java.sql.Types.VARCHAR);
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
            throw new RuntimeException("Errore durante l'esecuzione della query (controllaSePresenta)", e);
        }
    }

    public String getValoriPokemon(String nome) { // ritorna valori del pokemon presi dal database
        if (!testConnection()) {
            throw new RuntimeException("Impossibile collegarsi al db");
        }

        String query = "SELECT id, nome, tipo1, tipo2 FROM pokemon WHERE nome = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nome);

            try (ResultSet rs = statement.executeQuery()) {

                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nomeDb = rs.getString("nome");
                    String tipo1 = rs.getString("tipo1");
                    String tipo2 = rs.getString("tipo2"); // Può essere null se ha un solo tipo

                    return "ID: " + id +
                            ", Nome: " + nomeDb +
                            ", Tipo 1: " + tipo1 +
                            (tipo2 != null ? ", Tipo 2: " + tipo2 : "");
                } else {
                    return "Nessun Pokémon trovato con il nome: " + nome;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Errore durante l'esecuzione della query (getValoriPokemon)", e);
        }
    }
    private Boolean testConnection(){
        try {
            return  connection.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }

}