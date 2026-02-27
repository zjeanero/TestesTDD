package br.com.zjeanero.service;

import br.com.zjeanero.dao.ClienteDAO;
import br.com.zjeanero.dao.ClienteDAOMock;
import br.com.zjeanero.dao.IClienteDAO;

public class ClienteService {

    private IClienteDAO clienteDao;

    public ClienteService(IClienteDAO clienteDao) {
//        clienteDao = new ClienteDAO();
//        clienteDao = new ClienteDAOMock();
        this.clienteDao = clienteDao;
    }

    public String buscar() {
        clienteDao.buscar();
        return "buscar";
    }

    public String excluir() {
        clienteDao.excluir();
        return "excluir";
    }

    public String atualizar() {
        clienteDao.atualizar();
        return "atualizar";
    }

    public String salvar() {
        clienteDao.salvar();
        return "Sucesso";
    }
}
