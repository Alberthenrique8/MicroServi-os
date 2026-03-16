package br.com.albert.usecase;

import br.com.albert.domain.Cliente;
import br.com.albert.exception.EntityNotFoundException;
import br.com.albert.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarCliente {

    private IClienteRepository clienteRepository;

    @Autowired
    public BuscarCliente(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Page<Cliente> buscar(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }

    public Cliente buscarPorId(String id) {
        return clienteRepository.findById(String.valueOf(id))
                .orElseThrow(() -> new EntityNotFoundException(Cliente.class,"id", id));
    }

    public Boolean isCadastrado(String id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.isPresent() ? true : false;
    }

    public Cliente bucarPorCpf(Long cpf) {
        return clienteRepository.findById(String.valueOf(cpf))
                .orElseThrow(() -> new EntityNotFoundException(Cliente.class,"cpf",String.valueOf(cpf)));
    }
}
