#!/bin/bash

# OAuth2 Google Demo Setup Script
# This script helps set up the OAuth2 Google authentication demo

echo "=========================================="
echo "OAuth2 Google Demo Setup"
echo "=========================================="
echo ""

# Function to print section header
print_section() {
    echo "------------------------------------------"
    echo "$1"
    echo "------------------------------------------"
}

# Function to check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

print_section "1. System Requirements Check"

# Check Java
if command_exists java; then
    java_version=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2)
    echo "✅ Java found: $java_version"
else
    echo "❌ Java not found. Please install Java 17 or higher."
    exit 1
fi

# Check Maven
if command_exists mvn; then
    mvn_version=$(mvn -version | head -n 1)
    echo "✅ Maven found: $mvn_version"
else
    echo "❌ Maven not found. Please install Maven 3.6 or higher."
    exit 1
fi

print_section "2. Google OAuth2 Credentials Setup"

echo "📋 To set up Google OAuth2 credentials:"
echo ""
echo "1. Go to: https://console.cloud.google.com/"
echo "2. Create a new project or select existing one"
echo "3. Enable 'Google+ API' and 'Google OAuth2 API'"
echo "4. Go to 'Credentials' → 'Create Credentials' → 'OAuth2 Client ID'"
echo "5. Select 'Web application'"
echo "6. Add authorized redirect URI: http://localhost:8081/login/oauth2/code/google"
echo "7. Copy the Client ID and Client Secret"
echo ""

read -p "Do you have your Google OAuth2 credentials? (y/n): " -n 1 -r
echo
if [[ ! $REPLY =~ ^[Yy]$ ]]; then
    echo "Please complete the Google OAuth2 setup first."
    exit 1
fi

print_section "3. Environment Configuration"

# Check if .env file exists
if [ -f ".env" ]; then
    echo "📝 .env file already exists."
    read -p "Do you want to update it? (y/n): " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        rm .env
    else
        echo "⏭️  Skipping .env file creation."
    fi
fi

if [ ! -f ".env" ]; then
    echo "📝 Creating .env file..."
    
    read -p "Enter your Google Client ID: " client_id
    read -p "Enter your Google Client Secret: " client_secret
    
    cat > .env << EOF
# Google OAuth2 Credentials
GOOGLE_CLIENT_ID=$client_id
GOOGLE_CLIENT_SECRET=$client_secret
EOF
    
    echo "✅ .env file created successfully!"
fi

print_section "4. Build and Run Application"

echo "🔨 Building the application..."
mvn clean compile

if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
else
    echo "❌ Build failed. Please check the error messages above."
    exit 1
fi

echo ""
echo "🚀 Starting the application..."
echo "The application will start on http://localhost:8081"
echo ""
echo "Press Ctrl+C to stop the application"
echo ""

mvn spring-boot:run
