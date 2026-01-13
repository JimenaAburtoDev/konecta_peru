package service;

import model.cliente;
import repository.clienterepository;

import java.util.List;

public class clienteservice {
    private final clienterepository clienterepository;

    public clienteservice(clienterepository clienterepository) {
        this.clienterepository = clienterepository;
    }

    public list<cliente> listarTodos() {
        return clienterepository.findAll();
    }

    public List<cliente> listarActivos() {
        return clienterepository.findByStatus("A");
    }

    public List <cliente> listarInactivos() {
        return clienterepository.findByStatus("I");
    }

    public void desactivarCliente(Long id_cliente){
        cliente cliente = clienterepository.findById(id_cliente)
    }


}
