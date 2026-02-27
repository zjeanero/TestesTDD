package br.com.zjeanero.dao;

public class ClienteDAOMock implements IClienteDAO {

    @Override
    public String salvar() {
        return null;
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
