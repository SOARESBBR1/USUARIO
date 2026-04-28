package repository;

import model.Usuario;
import interfaces.Criar;
import interfaces.Ler;
import interfaces.Atualizar;
import interfaces.Deletar;

//Garantindo que IUsuarioRepository herde minhas outras interfaces
public interface IUsuarioRepository extends Criar<Usuario>, Ler<Usuario>, Atualizar<Usuario>, Deletar { }