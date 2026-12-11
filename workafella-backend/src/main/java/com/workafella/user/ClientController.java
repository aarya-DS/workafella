package com.workafella.user;

import com.workafella.user.dto.CreateClientRequest;
import com.workafella.user.dto.CreateClientResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping("/client")
    public CreateClientResponse createClient(
            @RequestBody CreateClientRequest request) {

        return clientService.createClient(request);
    }

    @GetMapping("/clients")
    public java.util.List<User> getAllClients() {
        return clientService.getAllClients();
    }
}