package edu.icet.service.impl;

import edu.icet.model.dto.User;
import edu.icet.model.entity.UserEntity;
import edu.icet.repository.UserRepository;
import edu.icet.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public void saveUser(User user) {
        userRepository.save(new UserEntity(
                user.getUserId(),
                user.getUserName(),
                user.getPassword(),
                user.getRole()
        ));
    }
}
