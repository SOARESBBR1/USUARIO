package interfaces;

import java.util.List;

public interface Ler<Usuario> {
    Usuario buscarPorId(int id);
    List<Usuario> listarTodos();
}