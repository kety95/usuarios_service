package com.ketlyn.usuarios.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.ketlyn.usuarios.domain.user.User;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    @Test
    void whenFindById_thenReturnUser() {
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john.doe@test.com");
        user.setPhone("11987654321");
        entityManager.persistAndFlush(user);

        User foundUser = userRepository.findById(user.getId()).orElse(null);

        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getEmail()).isEqualTo("john.doe@test.com");
    }

    @Test
    void whenDeleteById_thenUserShouldBeRemoved() {
        User user = new User();
        user.setName("Jane Doe");
        user.setEmail("jane.doe@test.com");
        user.setPhone("11999999999");
        entityManager.persistAndFlush(user);

        userRepository.deleteById(user.getId());

        User deletedUser = userRepository.findById(user.getId()).orElse(null);
        assertThat(deletedUser).isNull();
    }
}