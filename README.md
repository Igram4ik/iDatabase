# iDatabase
Усовершенственный класс баз данных для упрощенной работы СУБД

> Supported RDBMS:
> [`MariaDB`](https://mariadb.org/), [`MySQL`](https://www.mysql.com/), [`H2`](https://www.h2database.com/), [`SQLite`](https://sqlite.org/) and [`PostgresSQL`](https://www.postgresql.org/) 

> Adding depend:
> > Adding my repository:
> > *maven*:
> > ```xml
> > <repository>
> >     <id>iRepository [releases]</id>
> >     <url>https://repo.igrammine.ru/releases/</url>
> > </repository>
> > ```
> > or *gradle*:
> > ```kotlin
> > maven {
> >     name = "iRepository [releases]"
> >     url = uri("https://repo.igrammine.ru/releases")
> > }
> > ```
> 
> *maven*:
> ```xml
> <dependency>
>    <groupId>dev.igram4ik</groupId>
>    <artifactId>iDatabase</artifactId>
>    <version>1.0-SNAPSHOT</version>
>    <scope>compile</scope>
> </dependency>
> ```
> or *gradle*:
> ```kotlin
> implementation("dev.igram4ik:iDatabase:1.0-SNAPSHOT")
> ```