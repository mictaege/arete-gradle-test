# Manage Shopping Cart Spec

Manage Shopping Cart Spec

> Narrative:
> > As a *traveler* I want to *check and manage my shopping cart* to *start (or cancel) a booking*.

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

## Feature: Check Offers In Shopping Cart

Check Offers In Shopping Cart

### Scenario: Show Room Details

Show Room Details
- **Given** Given a registered traveler
- **Given** And some offers in the shopping cart
- **When** When selecting an offer
- **Then** Then the offers room details should be shown

### Scenario: Show The Total Costs Of An Offer

Show The Total Costs Of An Offer
- **Given** Given a registered traveler
- **Given** And some offers in the shopping cart
- **When** When selecting an offer
- **Then** Then the total costs should be shown

#### Examples: Calculate total costs for different number of days and prices per night
- 1. Single day) 1 days, 45.33 € per night => Total: 45.33 €
- 2. Short stay) 3 days, 120.25 € per night => Total: 360.75 €
- 3. Whole week) 7 days, 74.66 € per night => Total: 522.62 €
- 4. Two weeks) 14 days, 69.99 € per night => Total: 979.86 €

## Feature: Change Time Of Stay

Change Time Of Stay

### Scenario: Change Time Of Stay Successfully

Change Time Of Stay Successfully
- **Given** Given a registered traveler
- **Given** And some offers in the shopping cart
- **When** When selecting an offer
- **When** And the time of stay is changed
- **Then** Then the time of stay should be changed in the shopping cart

### Scenario: Change Time Of Stay Not Possible If Room Not Available

Change Time Of Stay Not Possible If Room Not Available
- **Given** Given a registered traveler
- **Given** And some offers in the shopping cart
- **Given** And the room is booked at other times
- **When** When selecting an offer
- **When** And the time of stay is changed to a time when the room is already booked
- **Then** Then the change is rejected
- **Then** And the offer remains unchanged

## Scenario: Check Out An Offer

Check Out An Offer
- **Given** Given a registered traveler
- **Given** And some offers in the shopping cart
- **When** When selecting an offer
- **When** And check it out
- **Then** Then the offer is checked out
- **Then** And the shopping cart should not contain the offer anymore

## Scenario: Remove Offer From Shopping Cart

Remove Offer From Shopping Cart
- **Given** Given a registered traveler
- **Given** And some offers in the shopping cart
- **When** When selecting an offer
- **When** And remove from shopping cart
- **Then** Then the shopping cart should not contain the offer anymore
