package arnav.eticketsystem.controller;

import arnav.eticketsystem.dto.UserRequest;
import arnav.eticketsystem.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import arnav.eticketsystem.service.UserService;

import java.util.List;

@RestController
@RequestMapping ("api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> addUser(@Valid @RequestBody UserRequest request){
        return ResponseEntity.status(201).body(userService.addUser(request));

    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.ok(userService.getUser());
    }

    @GetMapping ("/search")
    public ResponseEntity<UserResponse> getEmail(@RequestParam String email){
        return ResponseEntity.ok(userService.getUserByEmail(email));

    }

    @PutMapping ("{userID}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable ("userID") Long id,
            @Valid @RequestBody UserRequest request){
        return ResponseEntity.ok(userService.updateUser(id,request));

    }

    @DeleteMapping ("{userID}")
    public ResponseEntity<Void> deleteUser(@PathVariable ("userID") Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();

    }

}
