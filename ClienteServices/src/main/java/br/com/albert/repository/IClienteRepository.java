package br.com.albert.repository;

import br.com.albert.domain.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface IClienteRepository extends MongoRepository<Cliente,String> {
    Optional<Cliente> findById(String id);
}
