* @MappedSuperclass annotation used to convert object-oriented inheritance in the db form and this annotation declared
inside the parent class.

* If we want to create parent class also created in db with child class table then we have three ways : 
    (1)@SingleTable :- Parent class and child class attributes created only in single table


* To set up database migration we use flyway dependency and also add jpa buddy plugin.


* When we create spring boot project first time then we have to select the flyway init migration and select source type as model then add in resources/db/migration.


* If init migration done already then we do versioned migration.