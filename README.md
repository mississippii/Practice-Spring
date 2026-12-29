# Practice-Spring

A small student enrollment app for learning core Spring (no Spring Boot, no web).

## Run

```bash
mvn test                # run the tests
mvn compile exec:java   # run the app
```

Needs Java 21 and Maven.

## Structure

| Package | Role | Spring idea to learn |
|---|---|---|
| `config` | Spring setup | `@Configuration`, `@ImportResource`, `@ComponentScan`, `@PropertySource`, `@Bean` |
| `model` | Students and courses with their rules | XML beans: constructor and setter injection, `ref`, init and destroy |
| `repository` | Stores and finds data | `@Repository` |
| `service` | Business rules | `@Service`, constructor injection |
| `notification` | Tells the student | `@Component`, `@Value`, one interface with two beans |
| `App` | Starts the container | The only place that calls `getBean()` |

## Flow

```
App -> EnrollmentService -> StudentRepository      find the student
                         -> CourseRepository       find the course
                         -> Course                 check seats, duplicates and limits
                         -> EnrollmentRepository   save the enrollment
                         -> Notifier (all)         email and SMS
```

## Reading order

1. `App` 2. `AppConfig` 3. `applicationContext.xml` 4. `Student` and `Course` 5. `EnrollmentService` 6. repositories 7. notifiers 8. tests

## Three ways to create a bean

| Way | Where | Beans |
|---|---|---|
| XML | `applicationContext.xml` | `st1`, `st2`, `springCourse`, `javaCourse` |
| Annotation | `@Service`, `@Repository`, `@Component` classes | service, repositories, notifiers |
| `@Bean` | `AppConfig` | `clock` |

Students and courses are beans here to practise XML. In a real project they would come from a database.
