## File Storage Service – Upload e Download (Java + Spring + MinIO)

## Visão Geral

Serviço de armazenamento de arquivos compatível com S3 via MinIO.

## Funcionalidades

* Upload, download e deleção de arquivos
* URLs assinadas
* Limites de tamanho e validação de MIME
* Logs estruturados

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* MinIO SDK
* Docker Compose
* Micrometer

## Pré-requisitos

* JDK 21
* Docker
* Maven

## Como Executar

```bash
git clone https://github.com/seu-usuario/file-storage-java.git
cd file-storage-java
docker compose up -d
mvn spring-boot:run
```

## Scripts Disponíveis

* `mvn spring-boot:run`
* `mvn package`

## Estrutura do Projeto

```
src/main/java/.../storage/
src/main/resources/application.yml
docker-compose.yml
```

## Habilidades Demonstradas

* Integração S3-like
* Boas práticas de segurança em arquivos
* Observabilidade básica

---