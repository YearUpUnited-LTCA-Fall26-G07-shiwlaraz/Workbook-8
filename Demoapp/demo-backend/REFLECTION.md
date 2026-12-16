Exercise 1 — Changing an Endpoint
1. Why did we need to change both the Controller and the Service?
   The Controller receives the query parameter from the user and decides which service method to call. The Service performs the actual filtering and returns the matching candidates.
2. What happens if a candidate has null as their field of study?
   The original code could throw a NullPointerException because we cannot call equalsIgnoreCase() on a null value.
3. How would you add a second optional filter by name?
   We would add another optional parameter to the Controller (@RequestParam(required = false) String name)
   Then update the Service to support filtering by both name and field of study.

Exercise 2 — Adding Functionality
1. How does Spring Boot know which GET method to call?
   Spring Boot looks at the HTTP method and URL to decide which Controller method to call.
   Even though all the endpoints use GET, each endpoint has a different URL mapping.
2. What happens if a candidate's name is null? How could you prevent this?
   If a candidate's name is null, calling toLowerCase() will cause a NullPointerException. 
   We can prevent this by checking whether the name is null before comparing it with the search value.
3. When can a new controller endpoint reuse an existing service method?
   If an existing Service method already performs the functionality we need, 
   we can reuse it instead of writing the same code again. 
   This helps reduce duplicate code and makes the application easier to maintain.