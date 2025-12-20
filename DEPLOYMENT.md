# Deployment Guide - Pet Adoption System

## Quick Start (5 Minutes)

### 1. Database Setup
```bash
# Login to MySQL
mysql -u root -p

# Execute schema
source /Users/msk/ownpet/PetAdoptionJava/database/schema.sql
```

### 2. Update Database Credentials
Edit `src/com/petadoption/util/DBConnection.java`:
```java
private static final String USER = "root";        // Your username
private static final String PASSWORD = "password"; // Your password
```

### 3. Build & Deploy
```bash
# Navigate to project
cd /Users/msk/ownpet/PetAdoptionJava

# Build with Maven
mvn clean package

# Deploy to Tomcat
cp target/PetAdoption.war $TOMCAT_HOME/webapps/

# Start Tomcat
$TOMCAT_HOME/bin/startup.sh
```

### 4. Access Application
```
http://localhost:8080/PetAdoption
```

---

## Testing Credentials

Use these to test login:

**User 1:**
- Email: john.doe@email.com
- Phone: 555-1001

**User 2:**
- Email: jane.smith@email.com
- Phone: 555-1002

---

## Architecture Overview

```
User Browser
     ↓
┌────────────────┐
│  JSP Pages     │  (index.jsp, login.jsp, pet-list.jsp)
└────────┬───────┘
         ↓
┌────────────────┐
│  Filters       │  (AuthenticationFilter, LoggingFilter)
└────────┬───────┘
         ↓
┌────────────────┐
│  Servlets      │  (PetServlet, UserServlet, ApplicationServlet)
└────────┬───────┘
         ↓
┌────────────────┐
│  Services      │  (PetService, UserService, ApplicationService)
└────────┬───────┘
         ↓
┌────────────────┐
│  DAOs          │  (PetDAO, UserDAO, ApplicationDAO)
└────────┬───────┘
         ↓
┌────────────────┐
│  MySQL DB      │  (pet_adoption database)
└────────────────┘
```

---

## Project Features Summary

### ✅ Core Requirements
1. **Servlet Implementation** - 8 servlets covering all operations
2. **Code Quality** - Clean MVC architecture with proper exception handling
3. **JDBC Integration** - Prepared statements with connection management

### 🌟 Innovation Features
1. **Bootstrap 5 UI** - Modern, responsive design
2. **AJAX Loading** - Dynamic content without page refresh
3. **Authentication Filter** - Session-based security
4. **Logging Filter** - Request timing and tracking
5. **Client Validation** - Real-time form validation
6. **Dynamic Filtering** - Pet search by multiple criteria
7. **JSON APIs** - RESTful endpoints for data
8. **Smooth Animations** - Enhanced UX

---

## Troubleshooting

### MySQL Connection Error
```bash
# Check MySQL is running
sudo systemctl status mysql

# Restart if needed
sudo systemctl restart mysql
```

### Tomcat Port Already in Use
```bash
# Change port in server.xml
nano $TOMCAT_HOME/conf/server.xml

# Find and change:
<Connector port="8080" ... />
# to
<Connector port="8090" ... />
```

### ClassNotFoundException
```bash
# Ensure MySQL connector is in lib
cp mysql-connector-java-8.0.33.jar $TOMCAT_HOME/lib/
```

---

## Testing Checklist

- [ ] Database connection successful
- [ ] User registration works
- [ ] User login works
- [ ] Pet listing displays
- [ ] Pet filtering works
- [ ] Application submission works
- [ ] Session management works
- [ ] Logout works
- [ ] Authentication filter blocks unauthorized access

---

## File Structure

```
webapp/
├── WEB-INF/
│   ├── web.xml                 # Servlet mappings & filters
│   └── views/
│       ├── login.jsp           # Login page
│       ├── register.jsp        # Registration page
│       ├── pet-list.jsp        # Pet browsing
│       └── navbar.jsp          # Navigation component
├── css/
│   └── style.css              # Custom styles
├── js/
│   └── main.js                # JavaScript functionality
├── index.jsp                   # Home page
└── dashboard.jsp              # User dashboard
```

---

## Performance Tips

1. **Enable Connection Pooling**
   - Implement Apache Commons DBCP
   - Reduces database connection overhead

2. **Add Caching**
   - Cache frequently accessed pet data
   - Use session attributes wisely

3. **Optimize Queries**
   - Add indexes on frequently queried columns
   - Use LIMIT in pet listings

4. **Enable Compression**
   - Configure Tomcat to compress responses
   - Reduces bandwidth usage

---

## Next Steps

1. ✅ Deploy to local Tomcat
2. ✅ Test all features
3. ⏭️ Add pet images
4. ⏭️ Implement email notifications
5. ⏭️ Create admin panel
6. ⏭️ Deploy to production server

---

**Congratulations! Your Pet Adoption System is ready to use! 🎉**
