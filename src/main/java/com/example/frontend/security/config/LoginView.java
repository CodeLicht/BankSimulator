package com.example.frontend.security.config;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.spring.security.AuthenticationContext;

/**
 * Login view for development.
 */

@Route(value = "login" , layout = UI.class)
@PageTitle("Login")
@AnonymousAllowed
// No @Route annotation - the route is registered dynamically by DevSecurityConfig.
class LoginView extends Main implements BeforeEnterObserver {

    static final String LOGIN_PATH = "login";
    private static final String CALLOUT_HIDDEN_KEY = "walking-skeleton-dev-login-callout-hidden";

    private final AuthenticationContext authenticationContext;
    private final LoginForm login;
//    LoginOverlay loginOverlay;

    LoginView(AuthenticationContext authenticationContext) {
        this.authenticationContext = authenticationContext;

        // Create the components
        login = new LoginForm();
//        loginOverlay = new LoginOverlay();
//        loginOverlay.setOpened(true);
//        loginOverlay.setTitle("Bank Simulator");
//        loginOverlay.setDescription("Each type of account will have its own functionality");

        login.setAction(LOGIN_PATH);
        login.setForgotPasswordButtonVisible(false);
        LoginI18n i18n = LoginI18n.createDefault();
        i18n.getForm().setTitle("Log in");
        i18n.getForm().setUsername("Email"); // ← вот тут меняем
        i18n.getForm().setPassword("Password");
        i18n.getForm().setSubmit("Submit");

        login.setI18n(i18n);

        var exampleUsers = new Div(new Div("Use the following details to login"));
        SampleUsers.ALL_USERS.forEach(user -> exampleUsers.add(createSampleUserCard(user)));

        // Configure the view
        setSizeFull();
        addClassNames("dev-login-view");

        exampleUsers.addClassNames("dev-users");

        var messageLabel = new Div("Bank Simulator");
        messageLabel.addClassName("app_name_label");
        var titleLabel = new Div("Each account has its own role and will have different functionality when logging in.");
        titleLabel.addClassName("app_title_label");
        VerticalLayout column = new VerticalLayout();
        var contentDiv = new Div(login, exampleUsers);
        column.setPadding(false);
        column.setSpacing(false);
        column.setAlignItems(FlexComponent.Alignment.CENTER); // элементы слева
        column.add(messageLabel,contentDiv,titleLabel);
        contentDiv.addClassNames("dev-content-div");
        add(column);

//        var devModeMenuDiv = new Div("You can also use the Dev Mode Menu here to impersonate any user");
//        devModeMenuDiv.addClassNames("dev-mode-speech-bubble");
//        // Hide the callout when clicked
//        devModeMenuDiv.addClickListener(event -> {
//            WebStorage.setItem(WebStorage.Storage.LOCAL_STORAGE, CALLOUT_HIDDEN_KEY, "1");
//            devModeMenuDiv.setVisible(false);
//        });
//        devModeMenuDiv.setVisible(false);
//        add(devModeMenuDiv);

        // Don't show the callout if already hidden once
//        WebStorage.getItem(WebStorage.Storage.LOCAL_STORAGE, CALLOUT_HIDDEN_KEY,
//                value -> devModeMenuDiv.setVisible(value == null));
    }

    private Component createSampleUserCard(BankUser user) {
        var card = new Div();
        card.addClassNames("dev-user-card");

        var fullName = new H3(user.getAppUser().getFullName());

        var credentials = new DescriptionList();
        credentials.add(new DescriptionList.Term("Email"), new DescriptionList.Description(user.getAppUser().getEmail()));
        credentials.add(new DescriptionList.Term("Password"),
                new DescriptionList.Description(SampleUsers.SAMPLE_PASSWORD));

        // Make it easier to log in while still going through the normal authentication process.
        var loginButton = new Button(VaadinIcon.SIGN_IN.create(), event -> {
            login.getElement().executeJs("""
                    document.getElementById("vaadinLoginUsername").value = $0;
                    document.getElementById("vaadinLoginPassword").value = $1;
                    document.forms[0].submit();
                    """, user.getAppUser().getEmail(), SampleUsers.SAMPLE_PASSWORD);
        });
        loginButton.addThemeVariants(ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_TERTIARY);

        card.add(new Div(fullName, credentials));
        card.add(loginButton);

        return card;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        if (authenticationContext.isAuthenticated()) {
             //Redirect to the main view if the user is already logged in. This makes impersonation easier to work with.
             event.forwardTo("/main");
            return;
        }

        if (event.getLocation().getQueryParameters().getParameters().containsKey("error")) {
            login.setError(true);
        }
    }
}
