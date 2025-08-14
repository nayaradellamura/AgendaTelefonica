import java.util.ArrayList;
import java.util.List;

public class ValidateContato {

    private boolean status;
    private NewContato newContato = new NewContato();


    public List<Contato> validate (String nome, String telefone) {
        if (nome == null)
            System.out.println("O nome é obrigatório");

        else if (telefone == null)
            System.out.println("O telefone é obrigatório");

        status = true;
        Contato contato = new Contato(nome, telefone);

       return newContato.create(status, contato);
    }
}
