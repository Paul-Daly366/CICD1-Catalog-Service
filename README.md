CICD1 Lab Work

Catalog Service :8082

Intended to run with Order Service :8083

Endpoints:

Retrieve products: '/products'

Create product: '/products/'

Get product by id: '/products/{id}'

Get products of price above a number: '/products/min-price?'

Get products of a specific category: '/products/by-category?'

Wk2: Add JPA + H2 - Done

Wk3: Add OpenFeign communication with Order Service - Done

Wk4: SQL Experimenting

Wk5: JPQL/JPA

## SQL and Normalization Lab
Final db<>fiddle session: https://dbfiddle.uk/kawdX-9t

Lab 7 - Docker


## Lab 9 Reflection Questions

* Mock is used for creating tests with Mockito for service layer testing, and MockitoBean is used for testing with MockMVC for controller layer testing.
* ProductService relies on two repositories (as products need valid categories to be created), so it is necessary to mock them to allow ProductService to run as normal in the test. The two repositories are the Product Repo and the Category Repo.
* We want to test whether the functionality is actually working as intended, a code of 200 just states that nothing went wrong. Testing the size of the returned list allows us to be sure the list is behaving as properly, and making sure the repository call happened proves the service was using the repository.
* If a category is invalid, the product should not be saved into the repository. If it does, the code is not working as intended. Verifying this save() never happens helps validate our code is working properly, if save() was called, then the code attempted to save the product anyway.
* No, these tests would not detect faulty repository logic. A test designed for the repository class would be needed to verify this behavior.

The pull request failed as the tests failed, this is due to the tests not being coded right when they were pushed to this branch. Unfortunately I do not have time to fix these tests before submitting. It was interesting to see the effects of the tests failing however.
