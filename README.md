# Practices for Secure Software Portfolio Submission

Portfolio submission for the **Artemis Financial Practices for Secure Software Report**, documenting TLS/HTTPS configuration, SHA-256 checksum verification, Spring Boot refactoring evidence, and OWASP Dependency-Check findings.

## Artifacts
- **[Practices for Secure Software Report (`Project2.docx`)](Project2.docx)** — Completed report covering algorithm/cipher rationale, certificate generation, `/hash` checksum verification, HTTPS on port `8443`, secondary/functional testing, summary, and industry best practices.
- **[Spring Boot Application (`SslServerApplication.java`)](src/main/java/com/snhu/sslserver/SslServerApplication.java)** — Entry point and `/hash` endpoint implementation.
- **[SSL Configuration (`application.properties`)](src/main/resources/application.properties)** — Port `8443` and TLS/keystore properties.
- **[Maven Build File (`pom.xml`)](pom.xml)** — Project dependencies and build configuration.

## Reflection

### Briefly summarize your client, Artemis Financial, and its software requirements. Who was the client? What issue did the company want you to address?
Artemis Financial, a financial services firm, engaged to enhance transport security and data integrity for its Spring Boot app by enabling HTTPS/TLS on port 8443, implementing SHA-256 checksums at `/hash`, and assessing third-party dependency risks.

### What did you do well when you found your client’s software security vulnerabilities? Why is it important to code securely? What value does software security add to a company’s overall well-being?
The report effectively pairs functional verification with dependency-checks instead of relying on HTTPS alone. The scan revealed HIGH and CRITICAL CVEs in outdated packages like Spring Boot 2.2.4.RELEASE, Spring Framework 5.2.3.RELEASE, Tomcat 9.0.30, jackson-databind 2.10.2, and snakeyaml 1.25. Secure coding is crucial as vulnerabilities in code or dependencies can expose sensitive financial data. Strong security safeguards customer trust, reduces incident costs, and ensures compliance.

### Which part of the vulnerability assessment was challenging or helpful to you?
The OWASP Dependency-Check summary was the most revealing, showing how an app can pass a local `/hash` test yet harbor many HIGH/CRITICAL vulnerabilities in core libraries. Balancing self-signed local browser warnings (`localhost:8443`) with production CA needs was another crucial insight.

### How did you increase layers of security? In the future, what would you use to assess vulnerabilities and decide which mitigation techniques to use?
The report covers enabling TLS on port 8443 using a PKCS12 keystore (`keystore.jks`), SHA-256 checksum verification, and running OWASP Dependency-Check. Future work will combine SCA (Dependency-Check/Mend/Snyk) with SAST, secret scanning, and threat modeling/CVSS + exploitability prioritization (e.g., KEV/EPSS) to guide decisions on upgrading, patching, isolating, or replacing vulnerable components.

### How did you make certain the code and software application were functional and secure? After refactoring the code, how did you check to see whether you introduced new vulnerabilities?
Functional checks verified the Spring Boot server started on port 8443 and returned the expected SHA-256 checksum at https://localhost:8443/hash. Post-refactor verification focused on startup, endpoint behavior, and dependency-check output, not a full security audit. The scan found existing HIGH/CRITICAL dependency CVEs remain unpatched; confirming no new vulnerabilities requires baseline comparison, dependency upgrades, and a clean re-scan.

### What resources, tools, or coding practices did you use that might be helpful in future assignments or tasks?
Key tools and practices from this project include Java/Spring Boot SSL configuration (`server.ssl.enabled=true`, PKCS12 keystores), `MessageDigest`/SHA-256 concepts, browser certificate inspection, and OWASP Dependency-Check reports.

### Employers sometimes ask for examples of work that you have successfully completed to show your skills, knowledge, and experience. What might you show future employers from this assignment?
I would present `Project2.docx` with the Spring Boot source files to demonstrate end-to-end TLS setup, integrity checks, and dependency-risk reporting, paired with a clear remediation plan (upgrading legacy Spring/Tomcat/Jackson/SnakeYAML and rerunning Dependency-Check) to illustrate practical security assessment.

---
*Developed as part of Computer Science coursework.*
