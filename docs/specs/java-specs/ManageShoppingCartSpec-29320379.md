---
id: 2843843234129320379
module: :java-specs
package: com.github.mictaege.travel_agency
class: ManageShoppingCartSpec
tags: [Traveller, Offer, Room]
refs: []
seeAlso: [com.github.mictaege.travel_agency.BookingProcessSpec, com.github.mictaege.travel_agency.DisplayRoomDetailsSpec]
---
# Manage Shopping Cart Spec <a id="2843843234129320379"></a>

## Contents
- [Feature: Change Time Of Stay](#70230849985559140)
- [Feature: Check Offers In Shopping Cart](#_408787998498752339)
- [Scenario: Change Time Of Stay Not Possible If Room Not Available](#1948730470330557301)
- [Scenario: Change Time Of Stay Successfully](#800606189092792305)
- [Scenario: Check Out An Offer](#2643243143091444148)
- [Scenario: Remove Offer From Shopping Cart](#_3592284065692284898)
- [Scenario: Show Room Details](#_6104319806011352041)
- [Scenario: Show The Total Costs Of An Offer](#6417466303973301139)

Tags: Traveller, Offer, Room

> Narrative:
> As a *traveler* I want to *check and manage my shopping cart* to *start (or cancel) a booking*.
> 

```plantuml
@startuml

left to right direction

:Traveler:
Traveler --> (Check offer)
Traveler --> (Remove offer)
Traveler --> (Change offer)
Traveler --> (Check out offer)
@enduml
```

## Feature: Change Time Of Stay <a id="70230849985559140"></a>

### Scenario: Change Time Of Stay Not Possible If Room Not Available <a id="1948730470330557301"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **And** the room is booked at other times
- **When** selecting an offer
- **And** the time of stay is changed to a time when the room is already booked
- **Then** the change is rejected
- **And** the offer remains unchanged

### Scenario: Change Time Of Stay Successfully <a id="800606189092792305"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **And** the time of stay is changed
- **Then** the time of stay should be changed in the shopping cart

## Feature: Check Offers In Shopping Cart <a id="_408787998498752339"></a>

### Scenario: Show Room Details <a id="_6104319806011352041"></a>

See also: [Display Room Details Spec](./DisplayRoomDetailsSpec-56741788.md)
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **Then** the offers room details should be shown

### Scenario: Show The Total Costs Of An Offer <a id="6417466303973301139"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **Then** the total costs should be shown

#### Examples: Calculate total costs for different number of days and prices per night
- 1. Single day)  1 days, 45.33 € per night => Total: 45.33 €
- 2. Short stay)  3 days, 120.25 € per night => Total: 360.75 €
- 3. Whole week)  7 days, 74.66 € per night => Total: 522.62 €
- 4. Two weeks)  14 days, 69.99 € per night => Total: 979.86 €

## Scenario: Check Out An Offer <a id="2643243143091444148"></a>

See also: [Booking Process Spec](./BookingProcessSpec-86593381.md)
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **And** check it out
- **Then** the offer is checked out
- **And** the shopping cart should not contain the offer anymore

## Scenario: Remove Offer From Shopping Cart <a id="_3592284065692284898"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **And** remove from shopping cart
- **Then** the shopping cart should not contain the offer anymore
