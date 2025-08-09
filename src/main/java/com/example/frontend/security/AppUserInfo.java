/**
 * This package contains an initial security configuration for your application.
 * <p>
 * It provides the following features:
 * <ul>
 * <li>An application-specific user model for accessing user information regardless of the underlying identity
 * management implementation ({@link com.example.frontend.security.AppUserInfo},
 * {@link com.example.frontend.security.CurrentUser})</li>
 * <li>A value object for identifying users ({@link com.example.frontend.security.domain.UserId})</li>
 * <li>Method-level security and JPA auditing ({@link com.example.frontend.security.CommonSecurityConfig})</li>
 * <li>A development mode security configuration with simple login and in-memory users ({@code dev} package)</li>
 * <li>A production mode security configuration for use with Vaadin Control Center ({@code cc} package)</li>
 * </ul>
 * </p>
 * <p>
 * You can use the package as-is in your application or extend and modify it to your needs. If you want to build your
 * own security model from scratch, delete the package.
 * </p>
 */
package com.example.frontend.security;

import com.example.frontend.security.domain.UserId;
import org.jspecify.annotations.Nullable;

import java.time.ZoneId;
import java.util.Locale;

/**
 * Interface for accessing information about an application user.
 * <p>
 * This interface provides standard methods to access user identity and profile information throughout the application.
 * It can be used in various contexts, both for retrieving the current authenticated user and for accessing information
 * about any user in the system (e.g., when displaying audit information about who last modified a record).
 * </p>
 * <p>
 * Note: This interface intentionally does not extend {@link org.springframework.security.core.userdetails.UserDetails
 * UserDetails} or {@link org.springframework.security.core.AuthenticatedPrincipal AuthenticatedPrincipal} to maintain
 * separation between authentication concerns and general user information access. For the same reason, it does not
 * contain information about the user's roles or authorities.
 * </p>
 */
public interface AppUserInfo {

    UserId getUserId();

    String getFullName();

    default @Nullable String getProfileUrl() {
        return null;
    }

    default @Nullable String getPictureUrl() {
        return null;
    }

    String getEmail();
}

