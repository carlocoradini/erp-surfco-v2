package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.entity.ClientEntity;
import br.com.csc.erpsurfcoapi.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService){
        this.clientService = clientService;
    }

    @GetMapping
    public List<ClientEntity> getAll(){
        return clientService.getAllClients();
    }

    @GetMapping("/{id}")
    public ClientEntity getById(@PathVariable Long id){
        return clientService.getClientById(id);
    }

    @PostMapping
    public ClientEntity create(@RequestBody ClientEntity client){
        return clientService.createClient(client);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        clientService.deleteClient(id);
    }
}