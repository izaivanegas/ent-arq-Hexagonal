package org.izai.vanegas.dev.entendiendohexagonal.adapter.in;


import org.izai.vanegas.dev.entendiendohexagonal.dto.UserDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.izai.vanegas.dev.entendiendohexagonal.port.in.UserService;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public void registerUser(@RequestBody UserDTO userDTO){
            this.userService.registerUser(userDTO);
    }

    @GetMapping
    public ResponseEntity<String> getAll(){
        return ResponseEntity.ok("Hola");
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getListaUsuarios(){

        return ResponseEntity.ok(this.userService.findAll());
    }


}
