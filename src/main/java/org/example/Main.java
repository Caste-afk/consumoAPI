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
        try {
            String nomePokemon = readln("Inserisci il nome di un pokemon: ");
            if (database.controllaSePresente(nomePokemon)) {
                valore = database.getValoriPokemon(nomePokemon) + " | preso dal db";
            } else {
                Pokemon pkm = api.getPokemonByName(nomePokemon);
                database.insertPokemon(pkm.id(), pkm.name(), pkm.types().getFirst().type().name(), (pkm.types().get(1).type().name() == null ? "" : pkm.types().get(1).type().name()));
                valore = pkm.id() + ", " + pkm.name() + ", " + pkm.types().getFirst().type().name() + ", " + (pkm.types().get(1).type().name() == null ? "" : pkm.types().get(1).type().name()) + " | preso da api";
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        println(valore);

}