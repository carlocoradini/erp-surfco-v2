package br.com.csc.erpsurfcoapi.service;

import br.com.csc.erpsurfcoapi.entity.ClientEntity;
import br.com.csc.erpsurfcoapi.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }

    public List<ClientEntity> getAllClients(){
        return clientRepository.findAll();
    }

    public ClientEntity getClientById(Long id){
        return clientRepository.findById(id)
                .orElseThrow();
    }

    public ClientEntity createClient(ClientEntity client){
        return clientRepository.save(client);
    }

    public void deleteClient(Long id){
        clientRepository.deleteById(id);
    }
}