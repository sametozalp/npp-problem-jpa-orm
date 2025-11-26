# N+1 Problem Demo with Spring Boot, JPA, and H2

This project demonstrates the **N+1 query problem** in JPA/Hibernate and shows how it can be solved using **Fetch Join**.  
It provides two REST endpoints:

- One that **causes** an N+1 problem.
- One that **prevents** it.

The goal is to help developers understand how JPA lazy loading works and how to optimize database queries.

## 🚩 What Is the N+1 Query Problem?

The **N+1 problem** occurs when:

1. The application loads a list of parent entities with **1 main query**.
2. It then executes **N additional queries**, one per parent entity, to fetch related child entities lazily.

In this project:

- `Author` = parent entity  
- `Book` = child entity  

With default `LAZY` loading, accessing `author.getBooks()` triggers an extra query for each author.

Resulting pattern:

```
1 query → load all authors  
N queries → load books for each author  
```

This can lead to severe performance issues.

## 🧪 Endpoints Demonstrating the Problem

### ❌ Endpoint with N+1 Problem

```java
@GetMapping
public List<Author> getAuthors() {
    return authorRepository.findAll();
}
```

### ✅ Endpoint Solving the N+1 Problem

```java
@GetMapping("/fetch")
public List<Author> getAuthorsFetch() {
    return authorRepository.findAllAuthorsWithBooks();
}
```

Repository query:

```java
@Query("SELECT a FROM Author a JOIN FETCH a.books")
List<Author> findAllAuthorsWithBooks();
```

## 🏗️ Technologies Used

| Technology | Purpose |
|-----------|---------|
| Spring Boot | Application framework |
| Spring Web | REST endpoints |
| Spring Data JPA | ORM abstraction |
| Hibernate | JPA implementation |
| H2 Database | Lombok | 

## 📚 Project Structure

```
src/main/java
 └── com.ozalp.npp
      ├── controllers
      ├── entities
      ├── dataAccess
      └── NppApplication
```

## 🚀 Running the Project

```bash
./mvnw spring-boot:run
```

Endpoints:

- N+1 Example → `GET /authors`
- Fixed Version → `GET /authors/fetch`
