---
id: 1410205827087119591
module: :kotlin-specs
package: com.github.mictaege.travel_agency_ktx
class: ManageShoppingCartSpec
tags: [Traveller, Offer, Room]
refs: []
seeAlso: [com.github.mictaege.travel_agency_ktx.DisplayRoomDetailsSpec, com.github.mictaege.travel_agency_ktx.BookingProcessSpec]
---
# Manage Shopping Cart Spec <a id="1410205827087119591"></a>

## Contents
- [Feature: Change Time Of Stay](#_2327932045239747588)
- [Feature: Check Offers In Shopping Cart](#7703271809007774366)
- [Scenario: Change Time Of Stay Not Possible If Room Not Available](#_3333046853172107205)
- [Scenario: Change Time Of Stay Successfully](#601747883922091994)
- [Scenario: Check Out An Offer](#8839251350512168945)
- [Scenario: Remove Offer From Shopping Cart](#7535346860885987353)
- [Scenario: Show Room Details](#_4326763160575798640)
- [Scenario: Show The Total Costs Of An Offer](#8266282006430154065)

Tags: Traveller, Offer, Room

> Narrative:
> As a *traveler* I want to *check and manage my shopping cart* to *start (or cancel) a booking*.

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

## Feature: Change Time Of Stay <a id="_2327932045239747588"></a>

### Scenario: Change Time Of Stay Not Possible If Room Not Available <a id="_3333046853172107205"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **And** the room is booked at other times
- **When** selecting an offer
- **And** the time of stay is changed to a time when the room is already booked
- **Then** the change is rejected
- **And** the offer remains unchanged

### Scenario: Change Time Of Stay Successfully <a id="601747883922091994"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **And** the time of stay is changed
- **Then** the time of stay should be changed in the shopping cart

## Feature: Check Offers In Shopping Cart <a id="7703271809007774366"></a>

### Scenario: Show Room Details <a id="_4326763160575798640"></a>

See also: [Display Room Details Spec](./DisplayRoomDetailsSpec-10637542.md)
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **Then** the offers room details should be shown

### Scenario: Show The Total Costs Of An Offer <a id="8266282006430154065"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **Then** the total costs should be shown

#### Examples: Calculate total costs for different number of days and prices per night
- 1. Single day) 1 days, 45.33 € per night => Total: 45.33 €
- 2. Short stay) 3 days, 120.25 € per night => Total: 360.75 €
- 3. Whole week) 7 days, 74.66 € per night => Total: 522.62 €
- 4. Two weeks) 14 days, 69.99 € per night => Total: 979.86 €

## Scenario: Check Out An Offer <a id="8839251350512168945"></a>

See also: [Booking Process Spec](./BookingProcessSpec-02737361.md)
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **And** check it out
- **Then** the offer is checked out
- **And** the shopping cart should not contain the offer anymore

## Scenario: Remove Offer From Shopping Cart <a id="7535346860885987353"></a>
- **Given** a registered traveler
- **And** some offers in the shopping cart
- **When** selecting an offer
- **And** remove from shopping cart
- **Then** the shopping cart should not contain the offer anymore
