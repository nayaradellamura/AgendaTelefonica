import java.util.ArrayList;
import java.util.List;

public class NewContato {

    ArrayList<Contato> contatos = new ArrayList<>();
    ListContato listContato = new ListContato(contatos);

    public List<Contato> create (boolean status, Contato contato) {

        if (status)
             contatos.add(contato);

        return listContato.toList(contatos);
    }
}
