## JDBC Practice
A basic CLI java program that uses JDBC and mysql to add, save, and remove items to an inventory
Last updated 12/23/26

## How it works: 
- App.java: runs the main logic
- Database.java handles the connection and database information
- ItemDAO.java handles actions involving the database, returns data as an Item object
- Item.java handles all operations involving an object and returns values
- ConsoleInput.java handles all userInput validation

## What I learned:
- The basics of how I can connect my java code to a mysql database
- How to properly config dependancies
- How to use packages to organize files
- Basics of maven
- Using .env files to store secrets such as the database password
- Basics of streams and lambdas
- Using git branches to safely fix/make new features


## Some challenges that I ran into:
- I'm limited on my SQL knowledge so making the String queries were difficult to me,
  I ended having Claude generate me the SQL queries as I was more focused on learning the JDBC than SQL itself
- Understanding how the JDBC works and connects with the mysql database
- I'm not too familiar with java.util.Properties and how it works to the full extent and struggled to get that working
- Since this was my first external library in java, I had difficulties understanding
- I'm not too familiar with java streams and all the different things I can do with them
  A lot of the specifics regarding which specific operation to use was chosen with the help of Claude
- Lambdas took me a while to get down but I think I started understanding the basics of them
  

