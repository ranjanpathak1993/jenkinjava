# Jenkins + Git + Maven Sample Project

## Prerequisites
- Java 11+ (or 17 for Docker image)
- Maven
- Git
- (Optional) Docker
- Jenkins (if you want to practice CI)

## Local commands
```bash
mvn -B clean test
mvn -B -DskipTests package
java -jar target/jenkins-sample-1.0-SNAPSHOT.jar
```

## Git / GitHub
```bash
git init
git add .
git commit -m "initial commit: jenkins-git-maven sample"
git branch -M main
git remote add origin https://github.com/<your-user>/<your-repo>.git
git push -u origin main
```

## Jenkins (Freestyle job)
- Checkout from Git
- Build step: `clean test package`
- Archive `target/*.jar`
- JUnit results: `**/target/surefire-reports/*.xml`

## Jenkins (Pipeline job)
- Use included Jenkinsfile
