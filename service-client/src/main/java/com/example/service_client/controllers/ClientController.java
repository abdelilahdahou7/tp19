package com.example.service_client.controllers;

import com.example.service_client.Entity.Client;
import com.example.service_client.Service.ClientService; // Import the ClientService
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
public class ClientController {
    @Autowired
    ClientService clientService; // Inject ClientService

    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientService.getAllClients(); // Use service method
    }

    @GetMapping("/client/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientService.getClientById(id) // Use service method
                .orElseThrow(() -> new Exception("Client non trouvé"));
    }

    @PostMapping("/clients")
    public Client saveClient(@RequestBody Client client) {
        return clientService.saveClient(client); // Use service method
    }

    @DeleteMapping("/clients/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id); // Use service method
    }
}