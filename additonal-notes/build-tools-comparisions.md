| COMPARE | ANT | MAVEN | GRADLE |
|-------- | ----| ----- | -----  | 
| Build File   | build.xml | pom.xml | build.gradle or build.gradle.kts |
| Style        | You write every step yourself | You describe the project and fixed steps already exists | A short script in a real language (Groovy or Kotlin) |  
| Convention | None | Strong: fixed folders and a fixed lifecyle | Strong defaults, and you can change them with code |
| Dependency Management | Not built (an add-on called Ivy does it) | Built in | Built in | 
| Where you see it | Older projects | Most enterprise java projects | Android and many newer projects  

## build.xml

```xml

<project name="hello" default="jar">
    <target name="compile">
        <mkdir dir="build"/>
        <javac srcdir="src" destdir="build" includeantruntime="false"/>
    </target>
    <target name="jar" depends="compile">
        <jar destfile="hello.jar" basedir="build"/>
    </target>
</project>

```

## pom.xml

```xml

<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>hello</artifactId>
    <version>1.0.0</version>
    <properties>
        <maven.compiler.release>21</maven.compiler.release>
    </properties>
    <dependencies>
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>2.17.2</version>
        </dependency>
    </dependencies>
</project>


```

## build.gradle

```gradle
plugins {
    id 'java'
}

repositories {
    mavenCentral()
}

dependencies {
    implementation 'com.fasterxml.jackson.core:jackson-databind:2.17.2'
}

```

- With **ant** we write every step ourself whereas in **maven** we describe the projects and the steps already exists by convention.

## Maven

### Maven convention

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

### pom.xml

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

### Properties

- `maven.compiler.release` is the Java version to compile for.

- `project.build.sourceEncoding` is text encoding of our source files. Without it maven prints warning such as `File encoding has not been set, using patform encoding UTF-8,ie, build is platform dependent!`. It implies that build could behave differently in a machine with a different default encoding. Set it to `UTF-8`.

- Properties removes repeated values. If three jackson libraries need the same version, write it once in `jackson.version` and use `${jackson.version}`.

### Packaging
