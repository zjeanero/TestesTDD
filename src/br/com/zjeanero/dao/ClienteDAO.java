package br.com.zjeanero.dao;

public class ClienteDAO implements IClienteDAO {

    public String salvar() {
        throw new UnsupportedOperationException("Não funciona sem config de banco");
//        return "Sucesso";
    }

    @Override
    public String buscar() {
        return "buscar";
    }

    @Override
    public String excluir() {
        return "excluir";
    }

    @Override
    public String atualizar() {
        return "atualizar";
    }
}
