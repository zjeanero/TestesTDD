package br.com.zjeanero.service;

import br.com.zjeanero.dao.IContratoDao;

public class ContratoService implements IContratoService {

    private IContratoDao contratoDao;

    public ContratoService(IContratoDao dao) {
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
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
