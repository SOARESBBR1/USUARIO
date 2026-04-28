package adapter;

import repository.IUsuarioRepository;
import legacy.SistemaLegadoUsuario;
import model.Usuario;

import java.util.List;

//Criando uma classe adapter que implementa IUsuarioRepository de modo a permitir o uso de qualquer interface criado no projeto
public class UsuarioAdapter implements IUsuarioRepository {
    //cada metodo sobreescrito(@Override) aqui funciona como um adaptador para usar metodos definidos em SistemaLegadoUsuario sem altera-lo
    // e propocionando mais liberdade para quem vai utilizar.
    private SistemaLegadoUsuario sistemaLegado;

    public UsuarioAdapter(SistemaLegadoUsuario sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public void salvar(Usuario obj) {
        sistemaLegado.inserirUsuario(obj);
    }

    @Override
    public Usuario buscarPorId(int id) {
        return sistemaLegado.obterUsuario(id);
    }

    @Override
    public List<Usuario> listarTodos() {
        return sistemaLegado.pegarUsuarios();
    }

    @Override
    public void atualizar(Usuario obj) {
        sistemaLegado.modificarUsuario(obj);
    }

    @Override
    public void deletar(int id) {
        sistemaLegado.removerUsuario(id);
    }
}
