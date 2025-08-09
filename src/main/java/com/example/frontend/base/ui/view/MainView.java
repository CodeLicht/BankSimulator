package com.example.frontend.base.ui.view;

import com.example.frontend.base.ui.component.ViewToolbar;

import com.example.frontend.security.CurrentUser;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.annotation.UIScope;
import com.vaadin.flow.spring.security.AuthenticationContext;
import com.vaadin.flow.theme.lumo.LumoUtility;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * This view shows up when a user navigates to the root ('/') of the application.
 */
@Route("/main")
@PermitAll // When security is enabled, allow all authenticated users
@UIScope
@Component
public final class MainView extends Main {

    // TODO Replace with your own main view.
    MainLayout layout;

    private final CurrentUser currentUser;

    @Autowired
    public MainView(CurrentUser user) {
        this.currentUser = user;

        addAttachListener(event -> {
            System.out.println("Main form attached to UI.");
        });
//        layout = new MainLayout(user,authenticationContext);
//
//        addClassName(LumoUtility.Padding.MEDIUM);
//        add(new ViewToolbar("Main"));
//        add(new Div("Please select a view from the menu on the left."));
    }

    @PostConstruct
    public void init() {
        currentUser.get().ifPresentOrElse(
                user -> add(new H1("Привет, " + user.getFullName())),
                () -> add(new H1("Не удалось определить пользователя"))
        );
    }

    /**
     * Navigates to the main view.
     */
    public static void showMainView() {
        UI.getCurrent().navigate(MainView.class);
    }
}
