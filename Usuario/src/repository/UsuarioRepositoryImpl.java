package repository;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

// Duplicacao de regra que ja existe no legado e ainda obrigando usar cada metodo de IUsuarioRepository
public class UsuarioRepositoryImpl implements IUsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void salvar(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public Usuario buscarPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarios;
    }

    @Override
    public void atualizar(Usuario usuario) {
        Usuario existente = buscarPorId(usuario.getId());
        if (existente != null) {
            existente.setNome(usuario.getNome());
            existente.setEmail(usuario.getEmail());
        }
    }

    @Override
    public void deletar(int id) {
        usuarios.removeIf(u -> u.getId() == id);
    }
}