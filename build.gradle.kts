plugins {
    java
    war
}

group = "com.mezon.classmanagement"
version = "0.0.1"
description = "OOSD_Servlet"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
//    implementation("org.apache.tomcat.embed:tomcat-embed-core:9.0.117")
//    compileOnly("javax.servlet:javax.servlet-api:4.0.1")
//    implementation("org.apache.tomcat.embed:tomcat-embed-jasper:9.0.117")
//
//    implementation("javax.servlet:jstl:1.2")
    compileOnly("javax.servlet:javax.servlet-api:4.0.1")
    compileOnly("javax.servlet.jsp:javax.servlet.jsp-api:2.3.3")

    // JSTL để hỗ trợ các trang JSP (như trong views)
    implementation("javax.servlet:jstl:1.2")

    // MySQL Connector để kết nối Database
    implementation("com.mysql:mysql-connector-j:8.3.0")

    // Unit Testing
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    implementation("org.apache.tomcat.embed:tomcat-embed-core:9.0.89")

    implementation("org.apache.tomcat.embed:tomcat-embed-jasper:9.0.89")

    implementation("org.glassfish:jakarta.el:3.0.4")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}