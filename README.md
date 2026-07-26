# Cadastro de Produtos JSF

Aplicacao web simples com Jakarta Faces, Maven, Jakarta Persistence/Hibernate, PostgreSQL e empacotamento WAR para deploy em WildFly 41.

O projeto usa imports `jakarta.*`, compativeis com WildFly moderno. Use JDK 17 ou superior para executar o WildFly 41.

## Banco de dados

Crie um banco PostgreSQL chamado `cadastro_produtos`:

```sql
CREATE DATABASE cadastro_produtos;
```

## DataSource no WildFly

O `persistence.xml` usa JTA e espera um DataSource gerenciado pelo WildFly com este JNDI:

```text
java:jboss/datasources/ProdutosDS
```

Configure esse DataSource no WildFly apontando para:

- URL: `jdbc:postgresql://localhost:5432/cadastro_produtos`
- Usuario: `postgres`
- Senha: a senha real do seu PostgreSQL

Exemplo de bloco no `standalone.xml`:

```xml
<datasource jndi-name="java:jboss/datasources/ProdutosDS" pool-name="ProdutosDS">
    <connection-url>jdbc:postgresql://localhost:5432/cadastro_produtos</connection-url>
    <driver-class>org.postgresql.Driver</driver-class>
    <driver>postgresql</driver>
    <security>
        <user-name>postgres</user-name>
        <password>SUA_SENHA</password>
    </security>
</datasource>
```

O driver PostgreSQL precisa estar instalado no WildFly como driver JDBC/modulo do servidor para esse DataSource funcionar.

Voce tambem pode configurar pelo CLI usando o script de exemplo do projeto. Primeiro gere o WAR para garantir que o JAR do driver exista em `target/produtos-app/WEB-INF/lib`:

```bash
mvn clean package
```

Com o WildFly iniciado, execute:

```text
C:\wildfly-41.0.0.Final\bin\jboss-cli.bat --connect --file="CAMINHO_DO_PROJETO\wildfly-configure-postgres.cli"
```

Se o driver ja estiver instalado como modulo do WildFly com o nome `postgresql`, ajuste no script:

```text
--driver-name=postgresql
```

Depois de criar o DataSource, teste pelo CLI do WildFly:

```text
/subsystem=datasources/data-source=ProdutosDS:test-connection-in-pool
```

O deploy da aplicacao depende desse DataSource existir antes de subir o WAR.

## Build

```bash
mvn clean package
```

Use sempre `clean package` depois de alteracoes de `javax.*` para `jakarta.*`, para evitar deploy de WAR antigo.

O WAR sera gerado em:

```text
target/produtos-app.war
```

Depois do deploy no WildFly, acesse:

```text
http://localhost:8080/produtos-app/
```
