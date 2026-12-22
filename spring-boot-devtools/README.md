# Spring Boot DevTools

A small web application for trying the development feedback loop.

## Concepts

Spring Boot DevTools supports a faster local development loop. It can restart the application when compiled classpath files change and provides development-oriented defaults. The application still needs to be compiled for source changes to reach the classpath.

### Restart behavior

DevTools uses separate class loaders for frequently changing application classes and relatively stable dependencies. A restart reloads the application classes. An IDE build can trigger this process after editing source code.

### Controller response

The example's `TestController` maps `/add`. `@ResponseBody` writes its return value to the HTTP response. The method currently returns a short text value.

```java
@RequestMapping("/add")
@ResponseBody
public String test() {
    return "hii";
}
```

## Walk through the code

1. Inspect the Maven dependencies for the web starter and DevTools.
2. Start `BootdevtoolApplication` from IntelliJ.
3. Request `/add` and record the response.
4. Change the response text, compile the project and request the route again.

## Worked example

Start the application and request `/add`. The handler returns text through `@ResponseBody`. Change the text, build the project in IntelliJ and wait for the restart log before requesting the route again.

If the response remains unchanged, check whether the compiled class was updated and whether the application restarted. Browser refresh alone does not compile Java source.

## Points to remember

- Editing a source file alone may not update the runtime classpath.
- IntelliJ's build action can compile changed classes.
- Restart and browser refresh are separate actions.
- DevTools is intended for development and is normally excluded from packaged production applications.
- Changes to dependencies can require a full restart.
- This example returns text directly through `@ResponseBody`.

## Check your understanding

**Why might the browser show the old response?** The changed source may not have been compiled or the restart may not have completed.

**Does DevTools replace the running method in every case?** Its restart mechanism reloads application classes and has limitations.

## Practice

Add a second route, build the project and observe the restart log. Compare the response before and after the build.

## Further reading

The [Spring Boot DevTools reference](https://docs.spring.io/spring-boot/reference/using/devtools.html) explains restart triggers and development settings.

## Source links

- [BootdevtoolApplication.java](src/main/java/com/test/bootdevtool/BootdevtoolApplication.java)
- [TestController.java](src/main/java/com/test/bootdevtool/TestController.java)
- [pom.xml](pom.xml)

## Related study guides

- [Spring Boot lifecycle](../docs/spring-boot-lifecycle.md)

## Getting started

Build tooling: Maven. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `./mvnw test` or `.\mvnw.cmd test` on Windows if the wrapper is present. Otherwise use `mvn test` with Maven installed. For web applications, run the application entry point in your IDE or deploy the configured web application to a compatible servlet container.

Build check: `./mvnw test` (Windows: `.\mvnw.cmd test`).
