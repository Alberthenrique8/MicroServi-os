package br.com.albert.resources;

import br.com.albert.domain.Cliente;
import br.com.albert.usecase.BuscarCliente;
import br.com.albert.usecase.CadastroCliente;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/cliente")
public class ClienteResources {

    public BuscarCliente buscarCliente;
    public CadastroCliente cadastroCliente;

    @Autowired
    public ClienteResources(BuscarCliente buscarCliente,
           CadastroCliente cadastroCliente) {
        this.buscarCliente = buscarCliente;
        this.cadastroCliente = cadastroCliente;
    }

    @GetMapping
    public ResponseEntity<Page<Cliente>> buscarClientes(Pageable pageable) {
        return ResponseEntity.ok(buscarCliente.buscar(pageable));
    }

    @GetMapping(value="{id}")
    @Operation(summary = "Buscar um cliente pelo id")
    public ResponseEntity<Cliente> buscarClientePorId(@PathVariable (value = "id", required = true) String id){
        return ResponseEntity.ok(buscarCliente.buscarPorId(id));
    }

    @GetMapping(value = "isCadastro/{id}")
    public ResponseEntity<Boolean> isCadastro(@PathVariable (value = "id", required = true) String id){
        return ResponseEntity.ok(buscarCliente.isCadastrado(id));
    }

    @PostMapping
    public ResponseEntity<Cliente> cadastrar(@RequestBody  @Valid Cliente cliente){
        return ResponseEntity.ok(cadastroCliente.cadastrar(cliente));
    }

    @GetMapping(value ="/cpf/{cpf}")
    @Operation(summary = "Buscar um cliente pelo cpf")
    public ResponseEntity<Cliente> buscarClientePorCpf(@PathVariable (value = "cpf", required = true) String cpf){
        return ResponseEntity.ok(buscarCliente.bucarPorCpf(Long.valueOf(cpf)));
    }

    @PutMapping
    @Operation(summary = "Atualizar Cliente")
    public ResponseEntity<Cliente> atualizar(@RequestBody @Valid Cliente cliente){
        return ResponseEntity.ok(cadastroCliente.atualizar(cliente));
    }

    @DeleteMapping(value = "/{id}")
    @Operation(summary = "Remover um client pelo seu identificador")
    public ResponseEntity<String> remover(@PathVariable (value = "id") String id){
        cadastroCliente.remover(id);
        return ResponseEntity.ok("Cliente removido com sucesso");
    }
}
