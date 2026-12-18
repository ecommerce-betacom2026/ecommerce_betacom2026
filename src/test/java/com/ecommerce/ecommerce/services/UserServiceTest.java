package com.ecommerce.ecommerce.services;

import static org.assertj.core.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.models.User;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.services.interfaces.IUserServices;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
public class UserServiceTest {

    @Autowired
    private IUserServices userS;

    @Autowired
    private IUserRepository userR;

    @Autowired
    private PasswordEncoder encoder;

    private UserReq userReq;

    @BeforeEach
    void setUp() {

        String unique = UUID.randomUUID().toString().substring(0, 8);

        userReq = new UserReq();
        userReq.setUserName("mario_" + unique);
        userReq.setEmail("mario_" + unique + "@test.it");
        userReq.setPassword("Password123!");
        userReq.setBirthDate(LocalDate.of(2000, 1, 1));
    }

    private UserDTO createUser() throws Exception {
        return userS.register(userReq);
    }

    private UserReq newUserReq() {

        String unique = UUID.randomUUID().toString().substring(0, 8);

        UserReq req = new UserReq();
        req.setUserName("utente_" + unique);
        req.setEmail("utente_" + unique + "@test.it");
        req.setPassword("Password123!");
        req.setBirthDate(LocalDate.of(2000, 1, 1));

        return req;
    }

    // REGISTER

    @Test
    void registerTest() throws Exception {

        UserDTO user = createUser();

        assertThat(user.getId()).isNotNull();
        assertThat(user.getUserName()).isEqualTo(userReq.getUserName());
        assertThat(user.getEmail()).isEqualTo(userReq.getEmail());

        User saved = userR.findById(user.getId()).orElseThrow();

        assertThat(encoder.matches("Password123!", saved.getPassword())).isTrue();
        assertThat(saved.getCart()).isNotNull();
    }

    @Test
    void registerEmailDuplicataTest() throws Exception {

        createUser();

        UserReq req = newUserReq();
        req.setEmail(userReq.getEmail());

        assertThatThrownBy(() -> userS.register(req))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("Email o Username già esistente");
    }

    @Test
    void registerUsernameDuplicatoTest() throws Exception {

        createUser();

        UserReq req = newUserReq();
        req.setUserName(userReq.getUserName());

        assertThatThrownBy(() -> userS.register(req))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("Email o Username già esistente");
    }

    // UPDATE

    @Test
    void updateTest() throws Exception {

        UserDTO user = createUser();

        UserReq req = newUserReq();
        req.setPassword("NuovaPassword123!");

        UserDTO updated = userS.update(req, user.getId());

        assertThat(updated.getUserName()).isEqualTo(req.getUserName());
        assertThat(updated.getEmail()).isEqualTo(req.getEmail());

        User saved = userR.findById(user.getId()).orElseThrow();

        assertThat(encoder.matches("NuovaPassword123!", saved.getPassword())).isTrue();
    }

    @Test
    void updateUtenteInesistenteTest() {

        assertThatThrownBy(() -> userS.update(userReq, -1))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("User non trovato");
    }

    @Test
    void updateEmailDuplicataTest() throws Exception {

        UserDTO user1 = createUser();

        UserReq secondReq = newUserReq();
        UserDTO user2 = userS.register(secondReq);

        secondReq.setEmail(user1.getEmail());

        assertThatThrownBy(() -> userS.update(secondReq, user2.getId()))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("Email già esistente");
    }

    @Test
    void updateUsernameDuplicatoTest() throws Exception {

        UserDTO user1 = createUser();

        UserReq secondReq = newUserReq();
        UserDTO user2 = userS.register(secondReq);

        secondReq.setUserName(user1.getUserName());

        assertThatThrownBy(() -> userS.update(secondReq, user2.getId()))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("Username già esistente");
    }

    // DELETE

    @Test
    void deleteTest() throws Exception {

        UserDTO user = createUser();

        userS.delete(user.getId());

        assertThat(userR.findByActiveFalse())
                .extracting(User::getId)
                .contains(user.getId());
    }

    @Test
    void deleteUtenteInesistenteTest() {

        assertThatThrownBy(() -> userS.delete(-1))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("User non trovato");
    }

    // FIND ALL

    @Test
    void findAllTest() throws Exception {

        UserDTO user = createUser();

        assertThat(userS.findAll())
                .extracting(UserDTO::getId)
                .contains(user.getId());
    }

    @Test
    void findAllByActiveFalseTest() throws Exception {

        UserDTO user = createUser();

        userS.delete(user.getId());

        assertThat(userS.findAllByActiveFalse())
                .extracting(UserDTO::getId)
                .contains(user.getId());
    }

    // FIND BY ID

    @Test
    void findByIdTest() throws Exception {

        UserDTO user = createUser();

        UserDTO result = userS.findById(user.getId());

        assertThat(result.getId()).isEqualTo(user.getId());
    }

    @Test
    void findByIdInesistenteTest() {

        assertThatThrownBy(() -> userS.findById(-1))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("Utente non trovato");
    }

    // FIND BY USERNAME

    @Test
    void findByUsernameTest() throws Exception {

        UserDTO user = createUser();

        UserDTO result = userS.findByUsername(user.getUserName());

        assertThat(result.getId()).isEqualTo(user.getId());
    }

    @Test
    void findByUsernameInesistenteTest() {

        assertThatThrownBy(() -> userS.findByUsername("utente_inesistente"))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("User non trovato");
    }

    // ACTIVATE

    @Test
    void activateTest() throws Exception {

        UserDTO user = createUser();

        userS.delete(user.getId());
        userS.activate(user.getId());

        assertThat(userR.findByActiveTrue())
                .extracting(User::getId)
                .contains(user.getId());
    }

    @Test
    void activateUtenteInesistenteTest() {

        assertThatThrownBy(() -> userS.activate(-1))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("User non trovato");
    }

    // ME

    @Test
    void meTest() throws Exception {

        UserDTO user = createUser();

        var result = userS.me(user.getId());

        assertThat(result.getId()).isEqualTo(user.getId());
        assertThat(result.getUserName()).isEqualTo(user.getUserName());
        assertThat(result.getItemsCount()).isZero();
    }

    @Test
    void meUtenteInesistenteTest() {

        assertThatThrownBy(() -> userS.me(-1))
                .isInstanceOf(EcommerceException.class)
                .hasMessage("user_invalid_pwd");
    }
}
