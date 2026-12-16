1. Why did we need to change both the Controller and the Service?
   The Controller receives the query parameter from the user and decides which service method to call. The Service performs the actual filtering and returns the matching candidates.
2. What happens if a candidate has null as their field of study?
   The original code could throw a NullPointerException because we cannot call equalsIgnoreCase() on a null value.
3. How would you add a second optional filter by name?
   We would add another optional parameter to the Controller (@RequestParam(required = false) String name)
   Then update the Service to support filtering by both name and field of study.