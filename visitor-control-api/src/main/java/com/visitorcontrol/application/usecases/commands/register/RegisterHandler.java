package com.visitorcontrol.application.usecases.commands.register;

import com.visitorcontrol.application.shared.Result;
import com.visitorcontrol.domain.entity.users.User;
import com.visitorcontrol.domain.entity.users.valueobject.Email;
import com.visitorcontrol.domain.entity.users.valueobject.Name;
import com.visitorcontrol.domain.entity.users.valueobject.Password;
import com.visitorcontrol.domain.entity.users.valueobject.Phone;
import com.visitorcontrol.domain.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class RegisterHandler {

    private final UserRepository userRepository;

    public RegisterHandler(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Result<String> handle(RegisterRequest command) {

        var nameResult = Name.Create(command.name());
        if (nameResult.hasErrors()) {
            return Result.failFromNotifications(nameResult.getErrors());
        }

        var emailResult = Email.Create(command.email());
        if (emailResult.hasErrors()) {
            return Result.failFromNotifications(emailResult.getErrors());
        }

        var passwordResult = Password.Create(command.password());
        if (passwordResult.hasErrors()) {
            return Result.failFromNotifications(passwordResult.getErrors());
        }

        Phone phoneVo = null;
        if (command.phone() != null && !command.phone().isBlank()) {
            Phone phoneResult = Phone.Create(command.phone());
            if (phoneResult.hasErrors()) {
                return Result.failFromNotifications(phoneResult.getErrors());
            }
            phoneVo = phoneResult;
        }

        User user = new User(
                nameResult,
                emailResult,
                passwordResult,
                phoneVo
        );

        userRepository.save(user);

        return Result.success(user.getId().toString());
    }
}