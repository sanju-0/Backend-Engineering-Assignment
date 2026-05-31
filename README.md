# Global Class Offering Booking System

## Overview

Backend service for managing global online class offerings where teachers create course offerings and parents book them.

## Tech Stack

* Java 21
* Spring Boot 3.x
* Spring Data JPA
* H2 Database
* Maven
* Swagger 

## Features

### Teacher APIs

* Create Teacher
* Create Course
* Create Offering
* Add Sessions
* View Offerings

### Parent APIs

* Create Parent
* View Offerings
* Book Offering
* View Bookings

## Booking Rules

### Offering Level Booking

Parents book complete offerings rather than individual sessions.

### Conflict Detection

A booking is rejected if any session overlaps with already booked sessions.

Overlap Logic:

newStart < existingEnd AND newEnd > existingStart

### Concurrency Handling

Implemented using:

* @Transactional
* Pessimistic Locking

This prevents race conditions and duplicate bookings.

## Timezone Strategy

All session times are stored in UTC using Instant.

Session times can be converted to the parent's local timezone during response generation.

## Running The Project

mvn clean install

mvn spring-boot:run

## Swagger

http://localhost:8080/swagger-ui/index.html
