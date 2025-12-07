# tasks-manager
A minimal, educational actor-based Task Manager built using Apache Pekko Typed.This project demonstrates:

Immutable in-memory state

Message protocols

Actor behaviors

Fire-and-forget (!) messaging

Request-response (ask-pattern)

Pure functional state updates via behavior recursion

This is ideal for developers learning Pekko, the actor model, or distributed system basics.

Features

Add a task

Delete a task

Get total number of tasks

Retrieve all tasks

Fully in-memory, no external DB

Demonstrates ask-pattern and typed actors


How to Run
1. Install SBT

https://www.scala-sbt.org/

2. Clone the repository
   git clone https://github.com/AraMjb/tasks-manager.git
   cd task-manager-pekko

3. Run the app
   sbt run
