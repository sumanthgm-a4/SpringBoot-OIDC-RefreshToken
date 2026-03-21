# OAuth2 Authorization

## Branch - feature/gmail-access

### Implementing plain OAuth2 Authorization on this application:
**Step-1**: **Dependencies** -> Spring Web, OAuth2 Client, Spring Security      

**Step-2**: **GitHub Login** -> Generate a client-id and client-secret from GitHub Developer Settings for an OAuth App.     

**Step-3**: **Google Login** -> Generate a client-id and client-secret from [Google Console's](https://console.cloud.google.com) API's & Services tab for an OAuth2 App. (Configure the app name shown on the consent screen in the **Branding** section)       

**Step-4**: **GMail access** -> Add the below config and add a Test User GMail ID in the audience section of [Google Console's](https://console.cloud.google.com) **OAuth Consent Screen**. And add an appropriate controller for it. (Mails only from this test reader could be accessed)

**Step-5**: **Enable GMail API** -> Enable GMail API from the **Enabled APIs and Services** tab from [Google Console](https://console.cloud.google.com)

**yaml config**:    
```yaml
spring:
    security:
        # for form login
        user:
            name: admin
            password: admin
        
        oauth2:
            client:
                registration:
                    github:
                        client-id: <github-client-id>
                        client-secret: <github-client-secret>
                    google:
                        client-id: <google-client-id>
                        client-secret: <google-client-secret>
                        scope:
                            - openid
                            - profile
                            - email
                            - https://www.googleapis.com/auth/gmail.readonly
```

Now the IDs of the EMails could be fetched [here](http://localhost:8080/getMessages)       
and individual EMails could be fetched from [localhost:8080/getMessage/{id}](http://localhost:8080/getMessage/{id})