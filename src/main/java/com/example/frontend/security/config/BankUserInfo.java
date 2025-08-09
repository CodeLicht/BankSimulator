package com.example.frontend.security.config;


import com.example.frontend.security.AppUserInfo;
import com.example.frontend.security.domain.UserId;
import org.jspecify.annotations.Nullable;

import java.time.ZoneId;
import java.util.Locale;

import static java.util.Objects.requireNonNull;

record BankUserInfo(UserId userId, String fullName, @Nullable String profileUrl,
                   @Nullable String pictureUrl, @Nullable String email) implements AppUserInfo {

    BankUserInfo {
        requireNonNull(userId);
        requireNonNull(fullName);
    }

    @Override
    public UserId getUserId() {
        return userId;
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public @Nullable String getProfileUrl() {
        return profileUrl;
    }

    @Override
    public @Nullable String getPictureUrl() {
        return pictureUrl;
    }

    @Override
    public @Nullable String getEmail() {
        return email;
    }

}

