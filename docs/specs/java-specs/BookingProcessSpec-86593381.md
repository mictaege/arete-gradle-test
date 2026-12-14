---
id: _1947279629186593381
module: :java-specs
package: com.github.mictaege.travel_agency
class: BookingProcessSpec
tags: [Accommodation, Traveller, Booking, Room, Payment-Service]
refs: [arete-5, arete-6, arete-gradle-14, arete-gradle-16]
seeAlso: []
---
# Booking Process Spec <a id="_1947279629186593381"></a>

## Contents
- [Scenario: Booking Process Interrupted](#4399948121125270879)
- [Scenario: Successful Booking](#_3880233229719250789)
- [Scenario: Unsecure Payment Method](#2500650856037474134)

Tags: Accommodation, Traveller, Booking, Room, Payment-Service

Refs: [arete-5](https://github.com/mictaege/arete/issues/5), [arete-6](https://github.com/mictaege/arete/issues/6), [arete-gradle-14](https://github.com/mictaege/arete-gradle/issues/14), [arete-gradle-16](https://github.com/mictaege/arete-gradle/issues/16)

> Narrative:
> As a *traveler* I want to *select a payment method* so that I can *define which of my accounts will be charged*
> and I want that *the transaction is save* so that I could *be sure that my money is not lost*
> and I want to *receive a booking confirmation* so that I can *prove the booking has been made*
> and I want to *receive an invoice* so that I can *claim the expenses for tax purposes*.
> 
> As an *accommodation* I want that *the transaction is save* so that I could *be sure that I will receive the money*.
> 

```plantuml
@startuml

left to right direction

:Traveler:
:Accommodation:
:PaymentService:

Traveler --> (Book Room)
Traveler --> (Select Payment Method)
Accommodation --> (Offer Payment Methods)
(Book Room) .> (Select Payment Method) : <<include>>
PaymentService --> (Ensure Secure Transaction)
(Offer Payment Methods) .> (Ensure Secure Transaction) : <<include>>
(Select Payment Method) .> (Ensure Secure Transaction) : <<include>>
Traveler --> (Receive Booking Confirmation)
Traveler --> (Receive Invoice)
@enduml
```

```plantuml
@startuml

start

:Traveler inits booking;
:Accommodation offers payment method;
:Traveler selects payment method;

partition "Payment Service" {
  :Transaction will be initialized;
  :Transactions security is checked;
  if (Transaction secure?) then (Yes)
    :Confirm booking;
  else (No)
    :Show error message;
    stop
  endif
}

:Send booking confirmation;
:Send invoice;

stop

@enduml
```

## Scenario: Booking Process Interrupted <a id="4399948121125270879"></a>
- **Given** a registered traveler
- **When** traveler checks out an offer
- **Then** the accommodation offers some payment methods
- **When** traveler selects a secure payment method
- **And** the booking is interrupted
- **Then** the traveler receives an error message

## Scenario: Successful Booking <a id="_3880233229719250789"></a>

Tags: Traveller
- **Given** a registered traveler
- **When** traveler checks out an offer
- **Then** the accommodation offers some payment methods
- **When** traveler selects a secure payment method
- **Then** the booking is confirmed
- **And** the traveler receives a confirmation
- **And** the traveler receives an invoice

## Scenario: Unsecure Payment Method <a id="2500650856037474134"></a>

Tags: Accommodation, Traveller
- **Given** a registered traveler
- **When** traveler checks out an offer
- **Then** the accommodation offers some payment methods
- **When** traveler selects an unsecure payment method
- **Then** the traveler receives an error message
