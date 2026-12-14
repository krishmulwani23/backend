## Maven convention

```
demo-app/
  pom.xml                 the project description
  src/
    main/
      java/               your application code
      resources/          config files and other non-code files
    test/
      java/               your tests
      resources/          files used only by tests
  target/                 everything Maven produces (never commit it)
```

- We write `source` and `pom.xml`, maven creates the`target`.

- `target` holds our compiled classes, test reports and jars after build.

- POM is **Project Object Model**

## pom.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example.demo</groupId>
    <artifactId>demo-app</artifactId>
    <version>1.0.0-SNAPSHOT</version>
    <packaging>jar</packaging>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <jackson.version>2.17.2</jackson.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>${jackson.version}</version>
        </dependency>
    </dependencies>
</project>

```

- `packaging` says what maven package produces. Default is `jar`.

- `properties` are names values. You can use them anywhere with `${name}`. eg: `<jackson.version>2.17.2</jackson.version>` can be used anywhere as `${jackson.version}`.

- `dependencies` list the libraries.

## Properties

- `maven.compiler.release` is the Java version to compile for.

- `project.build.sourceEncoding` is text encoding of our source files. Without it maven prints warning such as `File encoding has not been set, using patform encoding UTF-8,ie, build is platform dependent!`. It implies that build could behave differently in a machine with a different default encoding. Set it to `UTF-8`.

- Properties removes repeated values. If three jackson libraries need the same version, write it once in `jackson.version` and use `${jackson.version}`.

## Coordinates

- So that Maven can identify and utilise any artifact (e.g. a .jar file), every artifact must be identifiable through a unique combination of three identifiers. This combination is called as `Maven coordinates`.

### Project group identifier (groupId)

- When projects of the same organization are topically related, we say they belong to the same “project group”. The `groupId` uniquely identifies a project group across all other groups. Each groupId should follow Java's package name rules. This means it starts with a reversed domain name you control.

> org.apache.maven
>
> org.apache.commons
>
> com.google.guava

### Artifact identifier

- The artifactId is the name of the artifact. The identifiers should only consist of lowercase letters, digits, and hyphens.

> commons-math
> 
> maven-clean-plugin

### Version Identifier

- We recommend that the `version` follow the rules of Semantic Versioning 1.0.0. It should start with the major version, followed by the minor version and the patch version. All three are numeric, separated by a dot.

> 1.0.0
>
> 2.3.2

- A `snapshot` version in Maven is one that has not been released.

- the idea is that before a `1.0 release` (or any other release) is done, there exists a **1.0-SNAPSHOT**. That version is what might become 1.0. It's basically "1.0 under development". This might be close to a real 1.0 release, or pretty far (right after the 0.9 release, for example).

- Usually, snapshot dependencies should only exist during development and no released version should have a dependency on a snapshot version. 

## Packaging

- `packaging values decides the kind of artifac to produce.

| packaging | result |
| --------- | ------ |
| `jar` | A java library or a program (the default). A web app can carry its own server, such as Tomcat, inside jar and start it itself. (humare src code me hi Tomcat hoga or meta inf me Entry point will be marked as main of tom cat). |
| `war` | A web application with no server inside. It needs a server such as Tomcat installed seperately to run it. (Humare server pe hoga Tomcat or wo humari war file ko use karega to start process). |
| `pom` | No code, only a description, for example a parent project. |

##  Maven Wrapper

- Not every machine has Maven installed, and different machines may have different maven versions. The maven wrapper solves both problems. It is a small script inside your project that downloads the exact maven maven version the project wants, then runs it.

You create it once from a project that already has a pom.xml

> mvn wrapper:wrapper

This adds three things to our projects

> mvnw                                     script for Mac and Linux
>
> mvnw.cmd                                 script for Windows
> 
> .mvn/wrapper/maven-wrapper.properties    which Maven version to download

After that anyone can build without installing maven:

> ./mvnw package

On windows use `mvnw.cmd package`. Commit these files to your repository. Many projects include them, which is why you can oftn clone a project and build it straight away.

> ./mvnw -v
> 
> Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b)


## Parent pom

- A `pom` can inherit from another on, called its **parent**. The child gets everything its parent defines: properties, plugin settings and a list of libraries that are known to work together.

```xml

<parent>
    <groupId>com.example</groupId>
    <artifactId>company-parent</artifactId>
    <version>3.0.0</version>
</parent>

```

- Companies use this to give all their projects the same settings. Some frameworks publish a parent POM for the same reason, so you can write libraries without version numbers. If you want to see what the final pom looks like after inheritance, run `mvn help:effective-pom`.

- One reason to use a parent is that you have a central place to store information about versions of artifacts, compiler-settings etc. that should be used in all modules.

## Multi Module Project 

- A multi-module project is built from an aggregator POM that manages a group of submodules. In most cases, the aggregator is located in the project’s root directory and must have packaging of type **pom**.

- The submodules are regular Maven projects, and they can be built separately or through the **aggregator POM**.

- https://www.baeldung.com/maven-multi-module


## Repository

A repo is a place that stores libraries and their descriptions.

- **Remote Repository** is **Maven Central** whereas **Local Repository** is our machine.

## How Maven finds a library

```mermaid

graph TD;

A["pom.xml needs a library"] --> |asks| B["Local Repository \n /.m2"];
B --> |found| C["Use It"];
B --> |not found| D["Remote Repository \n Maven Central"];
D -.-> |download once| B;

```

The folder layout follows the coordinates. `~/.m2/repository/<groupId>>/<artifactId>/<version>/<file>`.
eg: ~/.m2/repository/com/fasterxml/jackson/core/jackson-databind/2.17.2/jackson-databind-2.17.2.jar.

## Transitive Dependencies

These are the dependencies of our dependecies (dependency of dependency).

```bash
mvn dependency:tree
```
```bash
[INFO] com.example.demo:demo-app:jar:1.0.0-SNAPSHOT
[INFO] \- com.fasterxml.jackson.core:jackson-databind:jar:2.17.2:compile
[INFO]    +- com.fasterxml.jackson.core:jackson-annotations:jar:2.17.2:compile
[INFO]    \- com.fasterxml.jackson.core:jackson-core:jar:2.17.2:compile

```

## Dependency Scopes

### Compile

- The compile scope is the default scope in maven. Dependencies declared with this scope are available in all build phases: compiling, testing, tuning, and packaging. If you do not explicitly specify a scope, Maven assumes the dependency has the compile scope.

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.17.2</version>
</dependency>
```
### Provided

- The provided scope is used for dependencies that are required for **compilation and testing**, but are expected to be provided at runtime by an external source (such as a web container, application server, or a framework). These dependencies are not included in the final artifact, but they are included during compile-time and test phases.

```xml
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <version>6.0.0</version>
    <scope>provided</scope>
</dependency>
```

### Runtime 

- Dependencies with the runtime scope are not required for compilation but are required for execution (runtime). These dependencies are included in the final artifact but are not necessary to compile the project.

```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <version>2.2.224</version>
    <scope>runtime</scope>
</dependency>
```

### Test

- The test scope is used for dependencies that are only required during the testing phase. These dependencies are not included in the final artifact an are not available in the runtime environment.

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.2</version>
    <scope>test</scope>
</dependency>
```

| Scope | Available When | Typical Use |
| ----- | -------------- | ----------- |
| `compile` (default) | Compiling, testing and running, and it is **packaged with app** | most libraries |
| `provided` | Compiling and testing only. The server supplies it at run time. | Typically used for libraries like servlet APIs(which are already included in a server like Tomcat or Jetty).
| `runtime` | Testing and running, but not for compiling | Used for libraries like JDBC drivers or logging frameworks that are needed when the application is running, but not during compilation. |
| `test` | Only when running tests | A test library such as JUnit | 

## When Library dosent exists

```xml
[ERROR] Failed to execute goal on project demo-app: Could not resolve dependencies for project com.example.demo:demo-app:jar:1.0.0-SNAPSHOT
[ERROR] dependency: com.fasterxml.jackson.core:jackson-databind-missing:jar:2.17.2 (compile)

```

## Version conflicts in dependencies

```mermaid

graph TD;

X --> Y;
Y --> Z["Z \n v1.0"]
X --> G;
G --> W["Z \n v2.0"];

```

To solve it maven will look for node nearest to root and take its version.

If nodes are at same level then the Z found first will be used.

Better way is to manually add latest version of Z (hoping that it provides backward compatibility).

Or a BOM file which list outs all the version that all the dependencies should agree.

- A BOM is a special kind of POM that is used to control the versions of a project’s dependencies and provide a central place to define and update those versions.

- https://www.baeldung.com/spring-maven-bom

We can exclude the unwanted transitive dependency usng `<exclusion>` block.


## Maven Plugins

In Maven a plugin is essentially a piece of re-usable logic that performs a task during the build process. If you think of Maven as an orchestration engine, plugins are the workers that get things done. Each task inside a plugin has a goal.

- Each plugin is made up of one or more goals which represent fine-grained tasks.

- The `maven-compiler-plugin` has goals such as `compile` and `testCompile`.

- The `maven-surefire-plugin` has a test goal that executes unit tests.

- The `maven-deploy-plugin` has a deploy goal for publishing artifacts to a remote repository.

- The `maven-dependency-plugin` , on the other hand, offers over a dozen useful goals, such as, for example: copy , list , get, tree , unpack (to name just a few).

```bash
mvn dependency:tree

# this runs the tree goal of the dependency plugin
```

## Lifecyle

A lifecycle is a fixed list of phases. A phase is names step of build. The default lifecycle has three main phases, in order:

```mermaid

graph LR;

A["validate"] --> B["compile"];
B --> C["test"];
C --> D["package \n (makes the jar)"];
D --> E["verify"];
E --> F["install"];
F --> G["deploy \n (leaves your machine)"];
```


example of executing `mvn package`

```bash

[INFO] --- resources:3.3.1:resources (default-resources) @ demo-app ---
[INFO] --- compiler:3.13.0:compile (default-compile) @ demo-app ---
[INFO] --- resources:3.3.1:testResources (default-testResources) @ demo-app ---
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ demo-app ---
[INFO] --- surefire:3.2.5:test (default-test) @ demo-app ---
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO] --- jar:3.4.1:jar (default-jar) @ demo-app ---
[INFO] Building jar: .../demo/target/demo-app-1.0.0-SNAPSHOT.jar
[INFO] BUILD SUCCESS

```

Resources are copied first then main code compiled, testResources are copied then compiled then tested and finally jar is built. If a test fails, the build stops before jar step.

### Commands
| command | what it does | when you use it |
| ------- | ------------ | --------------- |
| `mvn -v` | Shows the maven, java and os versions | check your setup |
| `mvn validate` | checks the project is correct and all needed information is available | a quick check before build |
| `mvn compile` | compiles the main code | a quick "does it compile check" |
| `mvn test` | compiles and runs the unit tests | before every commit |
| `mvn package` | builds the jar or war into `target` | to get the artifact |
| `mvn verify` | `package` plus integration tests and checks | on a ci server |
| `mvn install` | `package`, then copy to `~m2` | share a library between your own projects |
| `mvn clean` | deletes the `target` folder | when a build behaves strangely |
| `mvn clean install` | delete, then building everthing and install | the usual full build |
| `mvn clean package -DskipTests` | build without running tests | when you need the jar fast |
| `mvn test - Dtest=AppTest` | runs one test class | fast feedback while coding |
| `mvn dependency:tree` | shows all dependencies, including transitive ones | Find where a library came from |
| `mvn help:effective-pom` | prints the final pom after inheritance | see what a parent adds |
| `mvn -q ...` | queit: prints only errors (and whatever your own program prints) | cleaner output |
| `mvn -e ...` | prints the full error stack trace | when a message is not enough |
| `mvn -X ...` | very detailed debug output | last resort |
| `mvn -o ...` | offline: never use the network | when everything is already cached |
| `mvn -U ..` | force a recheck of snapshorts and failed downloads | after a bad download |
| `mvnw ...` | the same commands through the maven wrapper | projects that include it |

- `-DskipTests` is a **system property**: -D followed by a name. Use it for speed during development, not for a real release build.

- Donot rely on **mvn clean package -DskipTests as your normal build. Skipped tests hide broken code.

- In Powershell an option which conatains a dot is written as `mvn test "-Dtest=AppTest". 

## Thin jar

```bash
java -jar target/demo-app-1.0.0-SNAPSHOT.jar


no main manifest attribute, in target/demo-app-1.0.0-SNAPSHOT.jar
```

```bash
jar tf target/demo-app-1.0.0-SNAPSHOT.jar

```

```bash

META-INF/
META-INF/MANIFEST.MF
com/
com/example/
com/example/demo/
META-INF/maven/
META-INF/maven/com.example.demo/
META-INF/maven/com.example.demo/demo-app/
com/example/demo/App.class
META-INF/maven/com.example.demo/demo-app/pom.xml
META-INF/maven/com.example.demo/demo-app/pom.properties

```

- The maifest which is a small file `META-INF/MANIFEST.MF`, does not say which class has the `main` method. Also, none of our libraries are inside it.

## fat jar (executable jar)

- A fat jar contains all our classes, libraries and manifest that names the starting class. You get one by adding a plugin to the build. With a fat jar, `java -jar app.jar` just works, which is why many server application are shipped that way. With a fat jar, `java -jar app.jar` works, which is why server applications are shipped that way.

- We can also run a thin jar by naming the main class and libraries using `java -cp`.

## Common errors

| what we see | likely cause | fix |
| ----------- | ------------ | --- |
| `The JAVA_HOME environment variable is not defined correctly` |   `JAVA HOME` is missing or points to a wrong folder | Set it to the JDK folder, not its  `bin` folder. |
| `No compiler is provided in this environment | A  JRE is installed not a JDK | Install a JDK |
| `release version 21 not supported` | Maven runs on an older java than the one we asked for | Run `mvn-v` and fix `JAVA_HOME` |
| `Could not resolve dependencies` | A typo in a coordinate, no network or `-o` before the library was downloaded | check the coordinates and network and run without -o |
| `Unknwown lifecyle phase "compil"` | a typo in a phase name | fix the name |
| `COMPILATION ERROR` | a normal java error | read the first [`ERROR `] line. It has the file and the line number | 
| `Strange errors after a dowload failed` | A broken file in `~/.m2` | Delete that library's folder under `~/.m2/repository` and run with -U. |

### Some error messages

```bash

[ERROR] Unknown lifecycle phase "compil". You must specify a valid lifecycle phase or a goal in the format <plugin-prefix>:<goal> or <plugin-group-id>:<plugin-artifact-id>[:<plugin-version>]:<goal>.

```

```bash

[ERROR] COMPILATION ERROR :
[ERROR] .../demo/src/main/java/com/example/demo/App.java:[5,50] ';' expected

```

```bash

The JAVA_HOME environment variable is not defined correctly,
this environment variable is needed to run this program.

```

- java -version and mvn -v" donot show same java. They can differ. Maven uses the java from `JAVA_HOME`, so check `mvn -v` when  a build says your java is too old.

- `mvn install` copies the artifact into local directory **m2** whereas `mvn deploy` uploads it to remote directory that other people can use.

## Gradle equivalents 

| maven | gradle |
| ----- | ------ |
`mvn compile` | `gradle compileJava` |
| `mvn test` | `gradle test` |
| `mvn package` | `gradle build` or `gradle jar` |
| `mvn clean` | `gradle clean` |
| `mvn dependency:tree` | `gradle dependencies` |
| `./mvnw` | `./gradlew` |

## Pahse descriptions

| phase | what happens |
| ----- | ------------ |
| `validate` | check that the project and `pom.xml` are correct. |
| `compile` | compile `src/main/java` into `target/classes`. |
| `test` | run the unit tests from `src/test/java`. |
| `package` | build the jar (or war) in `target`. |
| `verify` | run extra checks, such as integration tests. |
| `install` | copy the jar into your local repository `~/.m2`, so other projects on your machine can use it. |
| `deploy` | upload the jar to a remote repository, usually done by a CI server. |