# Maven 프로젝트 생성, 빌드, 배포 가이드 (Ubuntu 24.04)

이 가이드는 비개발자가 Ubuntu 24.04 환경에서 Maven 프로젝트를 생성하고, 빌드하며, 배포하는 방법을 단계별로 설명합니다.

## 목차
1. [시스템 요구사항](#시스템-요구사항)
2. [OpenJDK 21 설치](#openjdk-21-설치)
3. [Maven 설치](#maven-설치)
4. [Spring Boot 프로젝트 생성](#spring-boot-프로젝트-생성)
5. [pom.xml 수정 (Spring Boot 설정)](#pomxml-수정-spring-boot-설정)
6. [프로젝트 빌드](#프로젝트-빌드)
7. [Java 소스 코드 생성](#java-소스-코드-생성)
8. [애플리케이션 실행](#애플리케이션-실행)
9. [API 테스트](#api-테스트)
10. [외부 접근 설정](#외부-접근-설정)
11. [문제 해결](#문제-해결)

## 시스템 요구사항

- Ubuntu 24.04 LTS
- 최소 2GB RAM
- 최소 10GB 디스크 공간
- 인터넷 연결

## OpenJDK 21 설치

### 1단계: 시스템 업데이트
```bash
sudo apt update
sudo apt upgrade -y
```

### 2단계: OpenJDK 21 설치
```bash
sudo apt install openjdk-21-jdk -y
```

### 3단계: Java 버전 확인
```bash
java -version
```
예상 출력:
```
openjdk version "21.0.x" 2024-xx-xx
OpenJDK Runtime Environment (build 21.0.x+xx-xx)
OpenJDK 64-Bit Server VM (build 21.0.x+xx-xx, mixed mode, sharing)
```

### 4단계: JAVA_HOME 환경변수 설정
```bash
echo 'export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64' >> ~/.bashrc
echo 'export PATH=$JAVA_HOME/bin:$PATH' >> ~/.bashrc
source ~/.bashrc
```

## Maven 설치

### 1단계: Maven 다운로드
```bash
cd /tmp
wget https://dlcdn.apache.org/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.tar.gz
```

### 2단계: Maven 압축 해제 및 설치
```bash
sudo tar -xzf apache-maven-3.9.6-bin.tar.gz -C /opt
sudo ln -s /opt/apache-maven-3.9.6 /opt/maven
```

### 3단계: Maven 환경변수 설정
```bash
echo 'export M2_HOME=/opt/maven' >> ~/.bashrc
echo 'export PATH=$M2_HOME/bin:$PATH' >> ~/.bashrc
source ~/.bashrc
```

### 4단계: Maven 버전 확인
```bash
mvn -version
```
예상 출력:
```
Apache Maven 3.9.6 (...)
Maven home: /opt/maven
Java version: 21.0.x, vendor: Oracle Corporation, runtime: /usr/lib/jvm/java-21-openjdk-amd64
```

## Spring Boot 프로젝트 생성

### 1단계: 작업 디렉토리 생성
```bash
mkdir ~/myproject
cd ~/myproject
```

### 2단계: Spring Boot 프로젝트 생성
```bash
mvn archetype:generate \
  -DgroupId=com.example \
  -DartifactId=payload-api \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DarchetypeVersion=1.4 \
  -DinteractiveMode=false
```

### 3단계: 프로젝트 구조 확인
```bash
cd payload-api
ls -la
```
예상 출력:
```
drwxr-xr-x 2 user user 4096 ... src/
-rw-r--r-- 1 user user 1234 ... pom.xml
```

## pom.xml 수정 (Spring Boot 설정)

### 1단계: pom.xml을 Spring Boot 프로젝트로 수정
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>4.0.0-SNAPSHOT</version>
		<relativePath/>
	</parent>
	<groupId>com.example</groupId>
	<artifactId>payload-api</artifactId>
	<version>0.0.1-SNAPSHOT</version>
	<name>payload-api</name>
	<description>Spring Boot API server</description>
	<properties>
		<java.version>21</java.version>
	</properties>
	<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-web</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-devtools</artifactId>
			<scope>runtime</scope>
			<optional>true</optional>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.projectlombok</groupId>
			<artifactId>lombok</artifactId>
			<optional>true</optional>
		</dependency>
	</dependencies>
	<build>
		<plugins>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
			</plugin>
		</plugins>
	</build>
	<repositories>
		<repository>
			<id>spring-snapshots</id>
			<name>Spring Snapshots</name>
			<url>https://repo.spring.io/snapshot</url>
			<releases>
				<enabled>false</enabled>
			</releases>
		</repository>
	</repositories>
	<pluginRepositories>
		<pluginRepository>
			<id>spring-snapshots</id>
			<name>Spring Snapshots</name>
			<url>https://repo.spring.io/snapshot</url>
			<releases>
				<enabled>false</enabled>
			</repositories>
	</pluginRepositories>
</project>
```

### 2단계: Spring Snapshot 저장소 추가 (Spring Boot 4.0 사용시)
```bash
# Spring Snapshot 저장소가 필요합니다 (Spring Boot 4.0 사용시)
# 위의 pom.xml에 이미 포함되어 있습니다
```

## 프로젝트 빌드

### 1단계: 프로젝트 디렉토리로 이동
```bash
cd ~/myproject/payload-api
```

### 2단계: 프로젝트 컴파일
```bash
mvn compile
```
성공 시 "BUILD SUCCESS" 메시지가 표시됩니다.

### 3단계: 프로젝트 테스트
```bash
mvn test
```

### 4단계: JAR 파일 생성
```bash
mvn package
```
`target/` 폴더에 `payload-api-0.0.1-SNAPSHOT.jar` 파일이 생성됩니다.

## Java 소스 코드 생성

### 1단계: 메인 애플리케이션 클래스 생성
`src/main/java/com/example/payload_api/PayloadApiApplication.java` 파일을 생성하고 다음 내용을 작성:

```java
package com.example.payload_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PayloadApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(PayloadApiApplication.class, args);
	}

}
```

### 2단계: PayloadRequest 클래스 생성
`src/main/java/com/example/payload_api/PayloadRequest.java` 파일을 생성하고 다음 내용을 작성:

```java
package com.example.payload_api;

import lombok.Data;
import java.util.List;

@Data
public class PayloadRequest {
    private List<Payload> payloads;

    @Data
    public static class Payload {
        private String payloadId;
        private String apacket;
        private LangFlag langFlag;

        @Data
        public static class LangFlag {
            private String lang;
        }
    }
}
```

### 3단계: PayloadResponse 클래스 생성
`src/main/java/com/example/payload_api/PayloadResponse.java` 파일을 생성하고 다음 내용을 작성:

```java
package com.example.payload_api;

import lombok.Data;
import java.util.List;

@Data
public class PayloadResponse {
    private List<Result> results;

    @Data
    public static class Result {
        private String payloadId;
        private String receivedAt;
    }
}
```

### 4단계: PayloadController 클래스 생성
`src/main/java/com/example/payload_api/PayloadController.java` 파일을 생성하고 다음 내용을 작성:

```java
package com.example.payload_api;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PayloadController {

    @PostMapping("/process")
    public PayloadResponse processPayload(@RequestBody PayloadRequest request) {
        PayloadResponse response = new PayloadResponse();
        List<PayloadResponse.Result> results = new ArrayList<>();

        // payloads 리스트를 분해하여 각 payloadId와 응답 시각 추가
        for (PayloadRequest.Payload payload : request.getPayloads()) {
            PayloadResponse.Result result = new PayloadResponse.Result();
            result.setPayloadId(payload.getPayloadId());
            result.setReceivedAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            results.add(result);
        }

        response.setResults(results);
        return response;
    }
}
```

### 5단계: application.properties 설정
`src/main/resources/application.properties` 파일을 생성하고 다음 내용을 작성:

```properties
spring.application.name=payload-api
server.port=8080
server.address=0.0.0.0
```

## 애플리케이션 실행

### 1단계: JAR 파일 실행
```bash
java -jar target/payload-api-0.0.1-SNAPSHOT.jar
```

### 2단계: 백그라운드에서 실행 (선택사항)
```bash
nohup java -jar target/payload-api-0.0.1-SNAPSHOT.jar > app.log 2>&1 &
```

### 3단계: 프로세스 상태 확인
```bash
ps aux | grep java
```

## API 테스트

### 1단계: 애플리케이션 상태 확인
```bash
curl http://localhost:8080
```

### 2단계: API 엔드포인트 테스트
```bash
curl -X POST http://localhost:8080/api/process \
  -H "Content-Type: application/json" \
  -d '{"payloads":[{"payloadId":"1","apacket":"data1","langFlag":{"lang":"en"}}]}'
```

## 외부 접근 설정

### 1단계: 외부 IP 주소 확인
```bash
hostname -I
curl -s ifconfig.me
```

### 2단계: 방화벽 설정 (필요시)
```bash
sudo ufw allow 8080
sudo ufw status
```

### 3단계: 외부에서 API 테스트
```bash
curl -X POST http://[외부IP]:8080/api/process \
  -H "Content-Type: application/json" \
  -d '{"payloads":[{"payloadId":"1","apacket":"data1","langFlag":{"lang":"en"}}]}'
```

## 문제 해결

### 일반적인 문제들

#### 1. Java 버전 문제
```bash
# Java 버전 확인
java -version

# JAVA_HOME 설정 확인
echo $JAVA_HOME
```

#### 2. Maven 명령어 인식 안됨
```bash
# 환경변수 다시 로드
source ~/.bashrc

# Maven 경로 확인
which mvn
```

#### 3. 포트 충돌
```bash
# 8080 포트 사용 중인 프로세스 확인
netstat -tlnp | grep :8080

# 프로세스 종료
sudo kill -9 [프로세스ID]
```

#### 4. 권한 문제
```bash
# 파일 권한 확인
ls -la

# 권한 수정
chmod +x mvnw
```

#### 5. Spring Boot 관련 문제
```bash
# Spring Boot 버전 확인
mvn dependency:tree | grep spring-boot

# 의존성 충돌 확인
mvn dependency:analyze

# Spring Boot 실행 상태 확인
curl -s http://localhost:8080/actuator/health || echo "Actuator not available"
```

### 로그 확인

#### 애플리케이션 로그
```bash
# 실시간 로그 확인
tail -f app.log

# 에러 로그만 확인
grep ERROR app.log
```

#### Maven 빌드 로그
```bash
# 상세한 빌드 정보
mvn clean compile -X

# 테스트 결과만 확인
mvn test -q
```

## 유용한 명령어 모음

### 프로젝트 관리
```bash
# 프로젝트 정리
mvn clean

# 의존성 다운로드
mvn dependency:resolve

# 프로젝트 정보 확인
mvn help:effective-pom
```

### 애플리케이션 관리
```bash
# 실행 중인 애플리케이션 종료
pkill -f "java -jar"

# 특정 포트 사용 중인 프로세스 확인
lsof -i :8080

# 시스템 리소스 사용량 확인
top -p $(pgrep java)
```

## 다음 단계

1. **모니터링 도구 설치**: Prometheus, Grafana 등
2. **로깅 시스템 구축**: Logback, ELK Stack 등
3. **CI/CD 파이프라인 구축**: Jenkins, GitHub Actions 등
4. **컨테이너화**: Docker, Kubernetes 등

## 도움말

- **Maven 공식 문서**: https://maven.apache.org/guides/
- **Spring Boot 가이드**: https://spring.io/guides
- **Ubuntu 공식 문서**: https://ubuntu.com/tutorials

---

**주의사항**: 이 가이드는 개발/테스트 환경을 위한 것입니다. 프로덕션 환경에서는 보안, 성능, 모니터링 등을 추가로 고려해야 합니다. 