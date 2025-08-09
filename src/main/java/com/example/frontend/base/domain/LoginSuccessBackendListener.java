package com.example.frontend.base.domain;

import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.InteractiveAuthenticationSuccessEvent;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class LoginSuccessBackendListener {
    @EventListener                              // слушаем интерактивный логин
    public void onSuccess(InteractiveAuthenticationSuccessEvent evt) {
        Authentication auth = evt.getAuthentication();
        System.out.println("✅ Вошёл: " + auth.getName());

        // Можно вызвать сервис, логировать, отправить e-mail, …
    }
}
