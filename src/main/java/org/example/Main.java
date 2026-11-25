import org.example.API;
import org.example.Database;

import java.sql.SQLException;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(){
    API api = API.getInstance();


    try{
        String nomePokemon = readln("Inserisci il nome oppure l'id di un pokemon: ");
        Database database = Database.getInstance();
        if(database.controllaSePresente(nomePokemon)){

        }
    }catch(Exception e){
        System.err.println(e.getMessage());
    }
}