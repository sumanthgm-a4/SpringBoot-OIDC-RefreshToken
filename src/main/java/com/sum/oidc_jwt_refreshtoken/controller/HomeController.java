package com.sum.oidc_jwt_refreshtoken.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Hello from home()";
    }

    @GetMapping("/secured")
    public String secured() {
        return "Hello from secured()";
    }

    // To get the messages' ids
    @GetMapping("/getMessages")
    public ResponseEntity<?> getEmails(
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient client
    ) {
        try {
            String accessToken = client.getAccessToken().getTokenValue();

            String url = "https://gmail.googleapis.com/gmail/v1/users/me/messages";

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);

            // Wrapping the headers in a full HTTP Entity (Headers + Body, here no Body cuz it's a GET request)
            HttpEntity<String> entity = new HttpEntity<>(headers);

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            return response;

        } catch (Exception e) {
            e.printStackTrace(); // 👈 IMPORTANT
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    // To get individual messages from the id
    @GetMapping("/getMessage/{id}")
    public ResponseEntity<?> getMessage(
            @PathVariable String id,
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient client
    ) {
        try {
            String accessToken = client.getAccessToken().getTokenValue();

            String url = "https://gmail.googleapis.com/gmail/v1/users/me/messages/" + id;

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);

            HttpEntity<String> entity = new HttpEntity<>(headers);

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            return response;

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

}
