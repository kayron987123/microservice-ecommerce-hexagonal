package pe.gad.ecommerce.userservice.infrastructure.adapters.input;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.gad.ecommerce.userservice.application.ports.input.UserServicePort;
import pe.gad.ecommerce.userservice.application.ports.input.dto.CreateUserCommand;
import pe.gad.ecommerce.userservice.application.ports.input.dto.UserDto;
import pe.gad.ecommerce.userservice.infrastructure.adapters.input.mapper.UserRestMapper;
import pe.gad.ecommerce.userservice.infrastructure.adapters.input.model.request.CreateUserRequest;
import pe.gad.ecommerce.userservice.infrastructure.adapters.input.model.response.DataResponse;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserRestAdapter {
    private final UserServicePort userServicePort;
    private final UserRestMapper userRestMapper;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest request) {
        CreateUserCommand command = userRestMapper.createUserRequestToCommand(request);
        UserDto userDto = userServicePort.createUser(command);

        DataResponse<UserDto> response = DataResponse.<UserDto>builder()
                .status(HttpStatus.CREATED.value())
                .message("User created successfully")
                .data(userDto)
                .timestamp(LocalDateTime.now().toString())
                .build();

        return ResponseEntity.ok(response);
    }
}
