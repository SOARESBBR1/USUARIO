import adapter.UsuarioAdapter;
import legacy.SistemaLegadoUsuario;
import model.Usuario;
import repository.IUsuarioRepository;

public class Main {
    // Para efetuar as alteracoes no usuario eu posso criar um instacia de UsuarioAdapter, SistemaLegadoUsuario ou UsuarioRepositoryImpl

    public static void main(String[] args) {
        //Para evitar fazer qualquer alteracao em um codigo existente, preferi usar o adapter:
        //Crio uma instancia de usuario adapter, assim tenho a liberdade de chamar o metodo que precisar
        IUsuarioRepository repo = new UsuarioAdapter(new SistemaLegadoUsuario());

        repo.salvar(new Usuario(1, "Gabriel", "gabriel@email.com"));
        repo.salvar(new Usuario(2, "Maria", "maria@email.com"));

        System.out.println("Lista:");
        repo.listarTodos().forEach(System.out::println);

        System.out.println("\nBuscar ID 1:");
        System.out.println(repo.buscarPorId(1));

        repo.atualizar(new Usuario(1, "Gabriel Alves", "gabrielalves@email.com"));

        System.out.println("\nApós atualizar:");
        repo.listarTodos().forEach(System.out::println);

        repo.deletar(2);

        System.out.println("\nApós deletar:");
        repo.listarTodos().forEach(System.out::println);
    }
}