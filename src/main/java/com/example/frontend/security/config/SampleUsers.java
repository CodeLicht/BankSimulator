package com.example.frontend.security.config;

import com.example.banksim.repository.Bills;
import com.example.banksim.repository.User;
import com.example.banksim.repository.UserRoles;
import com.example.frontend.security.AppRoles;
import com.example.frontend.security.domain.UserId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Provides predefined sample users for development and testing environments.
 * <p>
 * This utility class contains constants and user objects that can be used consistently across development
 * configurations, integration tests, and other testing scenarios. It ensures that the same test users are available in
 * all contexts where they are needed, promoting consistency and reducing duplication.
 * </p>
 * <p>
 * The class provides both the complete {@link DevUser} objects (for use in user details services) and individual
 * constants for user IDs and preferred usernames (for use in tests and assertions). This allows tests to reference
 * specific user properties without needing to extract them from the user objects.
 * </p>
 * <p>
 * Usage in development configuration: <!-- spotless:off -->
 * <pre>
 * {@code
 * @Bean
 * UserDetailsService userDetailsService() {
 *     return new DevUserDetailsService(SampleUsers.ADMIN, SampleUsers.USER);
 * }
 * }
 * </pre>
 * <!-- spotless:on -->
 * </p>
 * <p>
 * Usage in integration tests: <!-- spotless:off -->
 * <pre>
 * {@code
 * @Test
 * @WithUserDetails(SampleUsers.USER_USERNAME)
 * public void testUserFunctionality() {
 *     // Test logic here
 *     assertThat(result.getCreatedBy()).isEqualTo(SampleUsers.USER_ID);
 * }
 * }
 * </pre>
 * <!-- spotless:on -->
 * </p>
 * <p>
 * <strong>Important:</strong> This class is intended only for development and testing purposes. The sample users have
 * fixed, well-known credentials and should never be used in production environments.
 * </p>
 *
 * @see DevUser The development user implementation
 * @see BankUserDetailsService The service that uses these sample users
 */
@Component
public final class SampleUsers {

    static final String SAMPLE_EMAIL_USER = "client@test.com";
    static final String SAMPLE_EMAIL_ADMIN = "administrator@test.com";

    private final EntityManager entityManager;

    @Autowired
    public SampleUsers(EntityManager entityManager) {
        this.entityManager = entityManager;

        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder(); // 10 раундов по умолчанию
        String hash = encoder.encode(SAMPLE_PASSWORD);
        UserRoles roleUser = entityManager.find(UserRoles.class,1);
        UserRoles roleAdmin = entityManager.find(UserRoles.class,2);
        Bills defBill = entityManager.find(Bills.class,0);

        this.userDef = new User(1L,USER_USERNAME,SAMPLE_EMAIL_USER,"0",hash, LocalDate.of(2000,2,20),"0","0","London","London",LocalDateTime.now(),LocalDateTime.now(),roleUser,defBill );
        this.adminDef = new User(2L,ADMIN_USERNAME,SAMPLE_EMAIL_ADMIN,"0",hash, LocalDate.of(2000,2,20),"0","0","London","London",LocalDateTime.now(),LocalDateTime.now(),roleAdmin, null);
    }



    public final User userDef;
    public final User adminDef;

    static final String SAMPLE_PASSWORD = "123";

    public static final UserId ADMIN_ID = UserId.of(UUID.randomUUID().toString());

    public static final String ADMIN_USERNAME = "admin";

    static BankUser ADMIN = BankUser.builder().fullName("Default Administrator")
            .userId(ADMIN_ID).password(SAMPLE_PASSWORD).email("administrator@test.com").roles(AppRoles.ADMIN, AppRoles.USER)
            .build();

    public static final UserId USER_ID = UserId.of(UUID.randomUUID().toString());

    public static final String USER_USERNAME = "client";

    static final BankUser USER = BankUser.builder().fullName("Default Client")
            .userId(USER_ID).password(SAMPLE_PASSWORD).email("client@test.com").roles(AppRoles.USER).build();

    static final List<BankUser> ALL_USERS = List.of(USER, ADMIN);
}
