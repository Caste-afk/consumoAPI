import org.example.API;
import org.example.Database;
import org.example.Pokemon;

import java.sql.SQLException;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(){
    API api = API.getInstance();

    Database database = null;
    try {
        database = Database.getInstance();
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    String valore = "vuoto";

    while (!valore.equals("esci")){

        try {
            String nomePokemon = readln("Premi 'esci' per uscire\nInserisci il nome di un pokemon: ");
            if (database.controllaSePresente(nomePokemon)) {
                valore = database.getValoriPokemon(nomePokemon) + " | preso dal db";
            } else {
                Pokemon pkm = api.getPokemonByName(nomePokemon);
                database.insertPokemon(pkm);
                valore = pkm.toString() + " | preso dall'API";
            }
        } catch (Exception e) {
            if (e.getMessage().equals("Failed : HTTP error code : 404")) {
                println("Pokemon non trovato! " +  valore + "non presente ne in API che in DB");
            }else{
                throw new RuntimeException(e);
            }
        }
        println(valore);
    }

}