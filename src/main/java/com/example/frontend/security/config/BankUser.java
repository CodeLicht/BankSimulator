package com.example.frontend.security.config;

import com.example.frontend.security.AppUserInfo;
import com.example.frontend.security.AppUserPrincipal;
import com.example.frontend.security.domain.UserId;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.ZoneId;
import java.util.*;

import static java.util.Objects.requireNonNull;

public class BankUser implements AppUserPrincipal, UserDetails {

    private final AppUserInfo appUser;
    private final Set<GrantedAuthority> authorities;
    private final String password;

    BankUser(AppUserInfo appUser, Collection<GrantedAuthority> authorities, String password) {
        this.appUser = requireNonNull(appUser);
        this.authorities = Set.copyOf(authorities);
        this.password = requireNonNull(password);
    }

    @Override
    public AppUserInfo getAppUser() {
        return appUser;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return appUser.getFullName();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof BankUser user) {
            return this.appUser.getUserId().equals(user.appUser.getUserId());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.appUser.getUserId().hashCode();
    }

    public static BankUser.BankUserBuilder builder() {
        return new BankUser.BankUserBuilder();
    }

    public static final class BankUserBuilder {

        private static final PasswordEncoder PASSWORD_ENCODER = PasswordEncoderFactories
                .createDelegatingPasswordEncoder();

        private @Nullable UserId userId;
        private @Nullable String fullName;
        private @Nullable String email;
        private @Nullable String profileUrl;
        private @Nullable String pictureUrl;
        private List<GrantedAuthority> authorities = Collections.emptyList();
        private @Nullable String password;

        public BankUser.BankUserBuilder userId(UserId userId) {
            this.userId = requireNonNull(userId);
            return this;
        }


        public BankUser.BankUserBuilder fullName(@Nullable String fullName) {
            this.fullName = fullName;
            return this;
        }

        public BankUser.BankUserBuilder email(@Nullable String email) {
            this.email = email;
            return this;
        }

        public BankUser.BankUserBuilder profileUrl(@Nullable String profileUrl) {
            this.profileUrl = profileUrl;
            return this;
        }

        public BankUser.BankUserBuilder pictureUrl(@Nullable String pictureUrl) {
            this.pictureUrl = pictureUrl;
            return this;
        }


        public BankUser.BankUserBuilder roles(String... roles) {
            this.authorities = new ArrayList<>(roles.length);
            for (var role : roles) {
                this.authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
            }
            return this;
        }

        public BankUser.BankUserBuilder authorities(String... authorities) {
            return authorities(AuthorityUtils.createAuthorityList(authorities));
        }

        public BankUser.BankUserBuilder authorities(Collection<? extends GrantedAuthority> authorities) {
            this.authorities = new ArrayList<>(authorities);
            return this;
        }

        public BankUser.BankUserBuilder password(String password) {
            this.password = requireNonNull(password);
            return this;
        }

        public BankUser build() {
            if (password == null) {
                throw new IllegalStateException("Password must be set before building the user");
            }

            var encodedPassword = PASSWORD_ENCODER.encode(password);

            if (userId == null) {
                userId = UserId.of(UUID.randomUUID().toString());
            }
            if (fullName == null) {
                fullName = "Default Name";
            }
            return new BankUser(new BankUserInfo(userId, fullName, profileUrl, pictureUrl, email), authorities, password);
        }
    }
}
