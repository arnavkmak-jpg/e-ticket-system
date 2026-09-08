package arnav.eticketsystem.service;

import arnav.eticketsystem.dto.UserRequest;
import arnav.eticketsystem.dto.UserResponse;
import arnav.eticketsystem.exception.BadRequestException;
import arnav.eticketsystem.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import arnav.eticketsystem.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import arnav.eticketsystem.repository.UserRepository;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // generates constructor for all final fields automatically
public class UserService {
    private final UserRepository userRepository;

    private UserResponse toResponse(User user){ // helper method for returning the response containing all fields present in the entity class
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
    // 1. CREATE
    public UserResponse addUser(UserRequest request){
        userRepository.findByEmail(request.email())
                .ifPresent(user -> {throw new BadRequestException("User already exists");}); // check if the user with the email already exists

        User user = User.builder() // using @Builder annotation of lombok to make a custom constructor
                .name(request.name())
                .email(request.email())
                .build();

        return toResponse(userRepository.save(user)); // return the newly saved data as response
    }

    // 2. READ
    public List<UserResponse> getUser(){
        return userRepository.findAll() // find all users in the database map them to toResponse method and then put them in a list
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserByEmail(String email){
        return userRepository.findByEmail(email) // check if user exists by email put it in toResponse method if it does exist or throw exception if it does not
                .map(this::toResponse)
                .orElseThrow(()-> new NotFoundException("User not found"));


    }

    // 3. UPDATE
    @Transactional
    public UserResponse updateUser(Long id, UserRequest request){
        User user = userRepository.findById(id) // check if the user exists by id throw exception if it does not
                .orElseThrow(()->new NotFoundException("User not found"));

        if (request.name()!=null && !Objects.equals(user.getName(),request.name())){
            user.setName(request.name());
        }
        if (request.email()!=null && !Objects.equals(user.getEmail(),request.email())){
            user.setEmail(request.email());
        }
        return toResponse(userRepository.save(user));
    }

    // 4. DELETE
    public void deleteUser(Long id){
        User user = userRepository.findById(id) // check if the user exists by id if it does not throw an exception
                .orElseThrow(()->new NotFoundException("User not found"));
        userRepository.delete(user); // delete the user


    }

}
