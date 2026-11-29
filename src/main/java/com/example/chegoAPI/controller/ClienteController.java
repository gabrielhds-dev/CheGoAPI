package com.example.chegoAPI.controller;


import com.example.chegoAPI.dto.request.ClienteRequestDTO;
import com.example.chegoAPI.dto.response.ClienteResponseDTO;
import com.example.chegoAPI.service.ClienteService;
import org.apache.coyote.Response;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }


    @GetMapping("/clientes")
    public ResponseEntity<List<ClienteResponseDTO>> getClientes(){
        return ResponseEntity.ok(clienteService.getCliente());
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<ClienteResponseDTO> getCliente(@PathVariable Long id){
        return ResponseEntity.ok(clienteService.getClienteById(id));
    }

    @PostMapping("/clientes")
    public ResponseEntity<ClienteResponseDTO> saveCliente(@RequestBody ClienteRequestDTO clienteRequestDTO){
        return ResponseEntity.status(201).body(clienteService.postCliente(clienteRequestDTO));
    }

    @PutMapping("/clientes/{id}")
    public ResponseEntity<ClienteResponseDTO> updateCliente(@PathVariable Long id, @RequestBody ClienteRequestDTO clienteRequestDTO){
        return ResponseEntity.ok(clienteService.putCliente(id, clienteRequestDTO));
    }

    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<ClienteResponseDTO> deleteCliente(@PathVariable Long id){
        clienteService.deleteCliente(id);
        return ResponseEntity.notFound().build();
    }


}
