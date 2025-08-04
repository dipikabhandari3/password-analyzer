# 🔐 Password Strength Analyzer

A comprehensive cybersecurity tool that provides real-time password strength analysis with visual feedback and educational insights. Built with Spring Boot backend and Angular frontend to demonstrate modern security principles through interactive visualization.

![Password Analyzer Demo](https://img.shields.io/badge/Security-Analysis-brightgreen) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-brightgreen) ![Angular](https://img.shields.io/badge/Angular-18-red) ![Chart.js](https://img.shields.io/badge/Chart.js-4.4.0-ff6384)

## 🎯 **Overview**

This project transforms abstract cybersecurity concepts into tangible, visual experiences. Users can see how small password changes create exponential security improvements, making it an excellent tool for security education and awareness training.

### **Key Security Features:**
- **Entropy-based analysis** using information theory principles
- **Real-time attack time estimation** based on modern GPU capabilities
- **Pattern detection** for common vulnerabilities
- **Educational feedback** with actionable improvement suggestions
- **Visual analytics** for security trend analysis

---

## 🚀 **Quick Start**

### **Prerequisites**
- Java 17+
- Node.js 18+
- Maven 3.6+
- Angular CLI 17+

### **Backend Setup (Spring Boot)**
```bash
# Clone the repository
git clone https://github.com/dipikabhandari3/password-analyzer.git
cd password-check-backend

# Build and run the Spring Boot application
mvn clean install
mvn spring-boot:run

# Server will start on http://localhost:8080
```

### **Frontend Setup (Angular)**
```bash
# Navigate to frontend directory
cd password-check-web

# Install dependencies
npm install 

OR

npm install --legacy-peer-deps

# Start development server
ng serve

# Application will be available at http://localhost:4200
```

### **Quick Test**
1. Open http://localhost:4200
2. Try these passwords to see dramatic security differences:
   - `password` → `password!@#$`
   - `test123` → `test123!@#$%`
   - Watch crack times transform from seconds to centuries!

---

## 🛡️ **Security Analysis Features**

### **Comprehensive Password Assessment**
- **Character Set Analysis**: Uppercase, lowercase, numbers, special characters
- **Length Evaluation**: Minimum requirements and length bonuses
- **Pattern Detection**: Sequential characters, common passwords, keyboard patterns
- **Entropy Calculation**: Cryptographic strength measurement in bits
- **Attack Time Estimation**: Realistic crack time based on 1B attempts/second

### **Visual Security Metrics**
- **Real-time strength scoring** (0-100 scale)
- **Entropy visualization** showing cryptographic strength
- **Security criteria checklist** with pass/fail indicators
- **Improvement suggestions** with prioritized recommendations
- **Historical analytics** for security trend analysis

---

## 🏗️ **Architecture**

### **Backend (Spring Boot)**
```
src/main/java/com/cybersecurity/passwordchecker/
├── PasswordStrengthApplication.java          # Main application
├── controller/
│   └── PasswordController.java               # REST API endpoints
├── service/
│   └── PasswordStrengthService.java          # Core security logic
├── dto/
│   ├── PasswordRequest.java                  # Input validation
│   ├── PasswordStrengthResponse.java         # Security analysis results
│   └── PasswordAnalytics.java                # Analytics data
└── exception/
    └── GlobalExceptionHandler.java           # Error handling
```

### **Frontend (Angular)**
```
src/app/
├── components/
│   ├── password-checker/                     # Main password analysis UI
│   └── analytics-dashboard/                  # Security analytics dashboard
├── services/
│   └── password.service.ts                   # API communication
├── models/
│   └── password-strength.model.ts            # TypeScript interfaces
└── app-routing.module.ts                     # Navigation configuration
```

---

## 🔬 **Technical Implementation**

### **Entropy Calculation**
```java
// Information Theory Formula: H = L × log₂(N)
// H = Entropy in bits, L = Length, N = Character set size
int entropy = (int) (password.length() * (Math.log(charsetSize) / Math.log(2)));
```

### **Attack Time Estimation**
```java
// Based on modern GPU cluster capabilities
long possibleCombinations = (long) Math.pow(2, entropy);
long crackTimeSeconds = possibleCombinations / (2L * 1_000_000_000L);
```

### **Pattern Detection Algorithms**
- **Sequential Characters**: Detects abc, 123, qwerty patterns
- **Common Passwords**: Checks against known breach databases
- **Keyboard Patterns**: Identifies spatial key relationships

---

## 📊 **API Documentation**

### **Check Password Strength**
```http
POST /api/password/check
Content-Type: application/json

{
  "password": "YourPasswordHere"
}
```

**Response:**
```json
{
  "password": "Y***********e",
  "score": 85,
  "strength": "Strong",
  "hasUppercase": true,
  "hasLowercase": true,
  "hasNumbers": true,
  "hasSpecialChars": true,
  "hasMinLength": true,
  "hasNoCommonPatterns": true,
  "hasNoSequentialChars": true,
  "entropy": 78,
  "suggestions": [],
  "crackTimeSeconds": 31536000000,
  "crackTimeHuman": "1000 years"
}
```

### **Get Analytics**
```http
GET /api/password/analytics
```

**Response:**
```json
{
  "strengthDistribution": {
    "Strong": 15,
    "Medium": 8,
    "Weak": 3
  },
  "lengthDistribution": {
    "8": 5,
    "12": 10,
    "16": 11
  },
  "averageEntropy": 52.3,
  "totalPasswordsChecked": 26
}
```

---

## 🎓 **Educational Use Cases**

### **Cybersecurity Training**
- **Password Policy Development**: Understand impact of different requirements
- **Security Awareness Programs**: Visual demonstration of password strength
- **Risk Assessment Training**: Learn to quantify security risks

### **Academic Applications**
- **Information Theory**: Practical application of entropy concepts
- **Cryptography Education**: Understanding keyspace and brute force attacks
- **Security Engineering**: Implementing comprehensive security analysis

### **Enterprise Security**
- **Policy Enforcement**: Customizable strength requirements
- **User Education**: Interactive security awareness tool
- **Compliance Reporting**: Analytics for security audits

---

## 🛠️ **Development**

### **Running Tests**
```bash
# Backend tests
mvn test

# Frontend tests
ng test
```

### **Building for Production**
```bash
# Backend
mvn clean package
java -jar target/password-check-backend-1.0.0.jar

# Frontend
ng build --prod
```

### **Configuration**
- **CORS Settings**: Modify `application.yml` for different origins
- **Security Thresholds**: Adjust scoring weights in `PasswordStrengthService`
- **Analytics Storage**: Currently in-memory, can be extended to persistent storage

---

## 🔒 **Security Considerations**

### **Privacy by Design**
- **No Password Storage**: Passwords analyzed in memory only
- **Masked Responses**: Original passwords never returned
- **Aggregated Analytics**: Only statistical data collected
- **Session-based Data**: Analytics reset on restart

### **Input Validation**
- **Bean Validation**: Prevents malicious input
- **Regex Sanitization**: Safe pattern matching
- **Error Handling**: No sensitive information in error messages

### **CORS Security**
- **Origin Restriction**: Only allows specified frontend domains
- **Method Limitation**: Restricted HTTP methods
- **Header Control**: Prevents unauthorized access

---

## 📈 **Future Enhancements**

### **Advanced Security Features**
- [ ] **Breach Database Integration**: Check against known compromised passwords
- [ ] **ML-based Pattern Detection**: Advanced vulnerability identification
- [ ] **Password Generation**: Secure random password creation
- [ ] **Multi-language Support**: Internationalized security feedback

### **Enterprise Features**
- [ ] **User Authentication**: Secure user accounts
- [ ] **Organization Analytics**: Team-wide security metrics
- [ ] **Policy Customization**: Configurable security requirements
- [ ] **Audit Logging**: Comprehensive security event tracking

### **Advanced Analytics**
- [ ] **Persistent Storage**: Database-backed analytics
- [ ] **Trend Analysis**: Long-term security pattern tracking
- [ ] **Comparative Benchmarking**: Industry security comparisons
- [ ] **Export Capabilities**: Security reports and dashboards

---

## 🤝 **Contributing**

### **Development Guidelines**
1. **Security First**: All changes must maintain security best practices
2. **Privacy Protection**: Never log or store actual passwords
3. **Educational Focus**: Features should enhance security understanding
4. **Performance**: Maintain real-time analysis capabilities

### **Code Standards**
- **Backend**: Follow Spring Boot conventions and security patterns
- **Frontend**: Use Angular best practices and accessibility guidelines
- **Testing**: Comprehensive unit and integration tests required
- **Documentation**: Update README for any new features

---

## 📝 **License**

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙋‍♂️ **Support & Feedback**

### **Getting Help**
- **Issues**: Report bugs via GitHub Issues
- **Questions**: Use GitHub Discussions for general questions
- **Security Concerns**: Contact maintainers directly for security issues

### **Educational Resources**
- **NIST Password Guidelines**: SP 800-63B recommendations
- **OWASP Authentication**: Best practices and common vulnerabilities
- **Information Theory**: Mathematical foundations of password security

---

## 🎖️ **Acknowledgments**

Built with modern cybersecurity principles and educational focus to help developers and security professionals understand the mathematical foundations of password security through interactive visualization.

**Technologies Used:**
- Spring Boot 3.5.4 with Lombok annotations
- Angular 18 with reactive forms and Chart.js visualizations
- Information theory and cryptographic analysis algorithms
- Modern responsive design with accessibility considerations