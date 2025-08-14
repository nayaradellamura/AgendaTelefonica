import java.util.ArrayList;
import java.util.List;

public class ListContato {

    private boolean status = false;
    private ArrayList<Contato> contatos = new ArrayList<>();

    public ListContato(ArrayList<Contato> contatos) {
        this.contatos = contatos;
    }

    public List<Contato> toList(List<Contato> contatos){
        if (contatos == null) {
            System.out.println("Nenhum contato adicionado");
        }else {
            status = true;
            forEach(status);
        }

        return contatos;
    }

    public void forEach (boolean status){
        if (status)
            for(Contato c : contatos) {
                System.out.println(c);
            }
    }
}
