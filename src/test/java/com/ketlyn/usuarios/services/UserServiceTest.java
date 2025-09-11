package com.ketlyn.usuarios.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.ketlyn.usuarios.domain.address.Address;
import com.ketlyn.usuarios.domain.user.User;
import com.ketlyn.usuarios.repositories.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private CepService cepService;

    @InjectMocks
    private UserService userService;

    private User user;
    private Address address1;
    private Address address2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setPhone("123456789");

        address1 = new Address();
        address1.setId(1L);
        address1.setCep("01001-000");
        address1.setStreet("Street 1");
        address1.setUser(user);

        address2 = new Address();
        address2.setId(2L);
        address2.setCep("02002-000");
        address2.setStreet("Street 2");
        address2.setUser(user);

        user.setAddresses(new ArrayList<>(Arrays.asList(address1, address2)));
    }

    @Test
    void testFindUserById_UserExists() throws Exception {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.findUserById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("John Doe");
    }

    @Test
    void testFindUserById_UserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(Exception.class, () -> userService.findUserById(1L));
        assertThat(exception.getMessage()).isEqualTo("User not found");
    }

    @Test
    void testUpdateUser_ReplacesAllAddresses() throws Exception {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        
        when(cepService.validCep("99999-999")).thenReturn(true);
        when(cepService.validCep("88888-888")).thenReturn(true);
        
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Address newAddress1 = new Address();
        newAddress1.setCep("99999-999");
        newAddress1.setStreet("New Street 1");

        Address newAddress2 = new Address();
        newAddress2.setCep("88888-888");
        newAddress2.setStreet("New Street 2");

        List<Address> newAddresses = Arrays.asList(newAddress1, newAddress2);

        User userDetails = new User();
        userDetails.setAddresses(newAddresses);

        User updatedUser = userService.updateUser(1L, userDetails);

        assertThat(updatedUser.getAddresses()).hasSize(2);
        
        Address updatedAddr1 = updatedUser.getAddresses().get(0);
        assertThat(updatedAddr1.getCep()).isEqualTo("99999-999");
        assertThat(updatedAddr1.getStreet()).isEqualTo("New Street 1");

        Address updatedAddr2 = updatedUser.getAddresses().get(1);
        assertThat(updatedAddr2.getCep()).isEqualTo("88888-888");
        assertThat(updatedAddr2.getStreet()).isEqualTo("New Street 2");

        assertThat(updatedUser.getAddresses()).doesNotContain(address1, address2);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testValidateAddresses_InvalidCep() throws Exception {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(cepService.validCep("00000-000")).thenReturn(false);

        Address invalidAddress = new Address();
        invalidAddress.setId(1L);
        invalidAddress.setCep("00000-000");

        User update = new User();
        update.setAddresses(List.of(invalidAddress));

        assertThrows(IllegalArgumentException.class, () -> userService.updateUser(1L, update));
    }
}
