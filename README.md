# OAuth2 Authorization

## Branch - master

### Implementing plain OAuth2 Authorization on this application:
**Step-1**: **Dependencies** -> Spring Web, OAuth2 Client, Spring Security      

**Step-2**: **GitHub Login** -> Generate a client-id and client-secret from GitHub Developer Settings for an OAuth App.     

**Step-3**: **Google Login** -> Generate a client-id and client-secret from [Google Console's](https://console.cloud.google.com) API's & Services tab for an OAuth2 App. (Configure the app name shown on the consent screen in the **Branding** section)       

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
```

### **NOTE**: GMail access stuff is added on the branch **feature/gmail-access**