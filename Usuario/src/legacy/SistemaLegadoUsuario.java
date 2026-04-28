package legacy;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

//Codigo legado onde nao quero  realizar alteracoes
public class SistemaLegadoUsuario {
    private List<Usuario> banco = new ArrayList<>();

    public void inserirUsuario(Usuario usuario) {
        banco.add(usuario);
    }

    public Usuario obterUsuario(int id) {
        return banco.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Usuario> pegarUsuarios() {
        return banco;
    }

    public void modificarUsuario(Usuario usuario) {
        Usuario existente = obterUsuario(usuario.getId());
        if (existente != null) {
            existente.setNome(usuario.getNome());
            existente.setEmail(usuario.getEmail());
        }
    }

    public void removerUsuario(int id) {
        banco.removeIf(u -> u.getId() == id);
    }
}