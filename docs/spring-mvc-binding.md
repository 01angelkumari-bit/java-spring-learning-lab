# Spring MVC form binding and templates

## Form fields and Java properties

An HTML form submits named fields. Spring can bind those values to a model object. A field named `firstName` maps to a compatible property such as `setFirstName`. Conversion is needed when text represents a date or number.

## Binding results

An adjacent `BindingResult` parameter lets a controller inspect binding and validation errors. Return the form view with the model when errors need to be displayed. After a successful submission, a redirect can initiate a fresh request.

```java
@PostMapping("/students")
public String submit(@ModelAttribute StudentForm form,
                     BindingResult errors) {
    if (errors.hasErrors()) {
        return "student-form";
    }
    return "redirect:/students";
}
```

This illustrative handler checks binding errors. Bean validation requires the corresponding validation setup and annotations.

## JSP and Thymeleaf

JSP views use servlet-container rendering and a configured view resolver. Thymeleaf renders HTML templates with attributes such as `th:text` and `th:each`. Both can receive values through the MVC model.

## Multipart forms

A multipart form can submit text fields and a file together. Spring can bind the file to a `MultipartFile` argument. The MVC workbook combines that argument with an `UploadUser` model.

## Points to remember

- Form names and Java properties must agree.
- Conversion errors can occur before business logic runs.
- Place `BindingResult` immediately after the bound model argument when using it.
- A redirect creates another request.
- Template names must match the configured view location.

## Practice and review

Follow the form in [Spring MVC workbook](../spring-mvc-workbook/README.md). Add a date field in a local copy and try an invalid value. Compare the resulting binding flow with the model-to-template flow in [Thymeleaf](../spring-boot-thymeleaf/README.md).

Read the [Spring MVC reference](https://docs.spring.io/spring-framework/reference/web/webmvc.html) and [Thymeleaf tutorial](https://www.thymeleaf.org/doc/tutorials/3.1/usingthymeleaf.html).
