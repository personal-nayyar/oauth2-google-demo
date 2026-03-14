# OAuth2 Google Authentication Demo

A comprehensive Spring Boot application demonstrating OAuth2 authentication with Google. This project showcases how to implement secure user authentication using Google's OAuth2 service in a Spring Boot application.

## 🚀 Features

- **✅ Google OAuth2 Authentication**: Secure login with Google accounts
- **🎯 Protected Routes**: Role-based access control for authenticated users
- **👤 User Profile Management**: Display user information from Google
- **📊 RESTful API**: JSON API endpoints with OAuth2 security
- **🎨 Modern UI**: Responsive Bootstrap 5 frontend
- **🔒 Security Best Practices**: Proper session management and logout
- **📱 Mobile Responsive**: Works seamlessly on all devices

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Google OAuth2 Credentials (Client ID and Client Secret)

## 🛠️ Setup Instructions

### 1. Get Google OAuth2 Credentials

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Enable Google+ API and Google OAuth2 API
4. Go to "Credentials" → "Create Credentials" → "OAuth2 Client ID"
5. Select "Web application"
6. Add authorized redirect URI: `http://localhost:8081/login/oauth2/code/google`
7. Copy the Client ID and Client Secret

### 2. Configure Application

1. Clone or download this project
2. Update the `.env` file with your Google credentials:

```bash
# Google OAuth2 Credentials
GOOGLE_CLIENT_ID=your-google-client-id-here
GOOGLE_CLIENT_SECRET=your-google-client-secret-here
```

3. Or set environment variables:

```bash
export GOOGLE_CLIENT_ID=your-google-client-id-here
export GOOGLE_CLIENT_SECRET=your-google-client-secret-here
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8081`

## 🌐 Application URLs

- **Home Page**: http://localhost:8081/
- **Login**: http://localhost:8081/login
- **Dashboard**: http://localhost:8081/dashboard (requires authentication)
- **User Profile**: http://localhost:8081/user/profile (requires authentication)
- **H2 Console**: http://localhost:8081/h2-console
- **Google OAuth2 Authorization**: http://localhost:8081/oauth2/authorization/google

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/oauth2googledemo/
│   │   ├── config/                 # Security and OAuth2 configuration
│   │   │   ├── SecurityConfig.java
│   │   │   └── OAuth2ClientConfig.java
│   │   ├── controller/             # Web controllers
│   │   │   └── HomeController.java
│   │   ├── model/                 # JPA entities
│   │   │   └── User.java
│   │   ├── repository/            # Data repositories
│   │   │   └── UserRepository.java
│   │   └── OAuth2GoogleDemoApplication.java
│   └── resources/
│       ├── static/
│       │   └── css/style.css      # Custom styles
│       ├── templates/             # Thymeleaf templates
│       │   ├── index.html         # Home page
│       │   ├── login.html         # Login page
│       │   ├── dashboard.html     # User dashboard
│       │   └── profile.html       # User profile
│       └── application.properties # Spring configuration
├── .env                           # Environment variables (gitignored)
├── .gitignore                     # Git ignore file
└── pom.xml                        # Maven configuration
```

## 🔧 Configuration

### OAuth2 Client Configuration

The application uses Spring Security's OAuth2 client configuration:

```properties
# Google OAuth2 Configuration
spring.security.oauth2.client.registration.google.client-id=${GOOGLE_CLIENT_ID}
spring.security.oauth2.client.registration.google.client-secret=${GOOGLE_CLIENT_SECRET}
spring.security.oauth2.client.registration.google.scope=profile,email,openid
spring.security.oauth2.client.registration.google.redirect-uri=http://localhost:8081/login/oauth2/code/google
```

### Security Configuration

The security setup includes:

- Public access to home, login, and static resources
- OAuth2 login with Google
- Protected routes requiring authentication
- Proper logout functionality
- Session management

## 🎯 API Endpoints

### Public Endpoints

- `GET /` - Home page
- `GET /home` - Home page
- `GET /login` - Login page

### Protected Endpoints (Require Authentication)

- `GET /dashboard` - User dashboard
- `GET /user/profile` - User profile page
- `GET /api/user` - User information API (JSON)

### Authentication Flow

1. User clicks "Sign in with Google"
2. Redirected to Google OAuth2 authorization page
3. User grants permission
4. Google redirects back with authorization code
5. Application exchanges code for access token
6. User information retrieved and session established

## 🧪 Testing the Application

### Manual Testing

1. Navigate to http://localhost:8081
2. Click "Get Started" or go to http://localhost:8081/login
3. Click "Sign in with Google"
4. Complete Google authentication
5. You'll be redirected to the dashboard
6. Explore the profile page and API endpoints

### API Testing with curl

```bash
# Try to access protected endpoint without authentication (should fail)
curl -i http://localhost:8081/api/user

# Access after browser authentication (copy session cookie)
curl -i --cookie "JSESSIONID=your-session-id" http://localhost:8081/api/user
```

## 🔒 Security Features

- **OAuth2 Protocol**: Industry-standard authentication
- **State Management**: CSRF protection and secure session handling
- **Scope Limitation**: Request only necessary permissions (email, profile)
- **Secure Redirect URI**: Validated redirect URI to prevent attacks
- **Session Cleanup**: Proper logout and session invalidation

## 🎨 Frontend Features

- **Responsive Design**: Mobile-first Bootstrap 5 UI
- **Interactive Dashboard**: Real-time API calls
- **User Profile Display**: Complete Google profile information
- **OAuth2 Attributes Visualization**: All received user attributes
- **Modern UX**: Smooth transitions and hover effects

## 🐛 Troubleshooting

### Common Issues

1. **"Invalid redirect_uri" Error**
   - Ensure redirect URI matches exactly in Google Console
   - Check that it's `http://localhost:8081/login/oauth2/code/google`

2. **"Client authentication failed" Error**
   - Verify Client ID and Client Secret are correct
   - Check environment variables are properly set

3. **Application won't start**
   - Ensure Java 17+ is installed
   - Check Maven dependencies are downloaded
   - Verify port 8081 is not in use

### Debug Mode

Enable debug logging by adding to `application.properties`:

```properties
logging.level.org.springframework.security=DEBUG
logging.level.org.springframework.web=DEBUG
```

## 📚 Learn More

- [Spring Security OAuth2 Documentation](https://spring.io/projects/spring-security-oauth)
- [Google OAuth2 Documentation](https://developers.google.com/identity/protocols/oauth2)
- [Spring Boot Thymeleaf Integration](https://spring.io/guides/gs/securing-web/)

## 🤝 Contributing

This is a demo project. Feel free to submit issues and enhancement requests!

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

**🚀 Happy coding with OAuth2!**
