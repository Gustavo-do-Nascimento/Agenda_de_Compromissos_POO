package interfaces;

import entidades.Local;
import java.util.List;

public interface ICRUDlocal {
    Local inserir(Local local);
    Local alterar(Local local);
    void deletar(int id);
    Local consultar(int id);
    List<Local> consultar();
}
