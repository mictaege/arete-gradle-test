---
id: 7564116578116951908
module: :kotlin-specs
package: com.github.mictaege.travel_agency_ktx
class: FindAndSelectRoomsSpec
tags: [Traveller, Offer, Room]
refs: []
seeAlso: [com.github.mictaege.travel_agency_ktx.DisplayRoomDetailsSpec]
---
# Find And Select Rooms Spec <a id="7564116578116951908"></a>

## Contents
- [Feature: Find Available Rooms](#_2702809815721180922)
- [Feature: Select Best Offer From List](#_7646588229473607395)
- [Scenario: Add Selected Room To Shopping Cart](#5773277229795243366)
- [Scenario: Do Not List Rooms In Other Cities](#_3964162184019683681)
- [Scenario: Do Not List Rooms That Are Already Booked](#_2571482536746429236)
- [Scenario: Do Not List Rooms That Are To Small](#8511344574792057935)
- [Scenario: Do Not List Rooms With Missing Facilities](#_5073373872696216321)
- [Scenario: Find Available Rooms By City](#8513992832568828342)
- [Scenario: Show Advertisement](#_4436075718825041637)
- [Scenario: Show Room Details](#1426551937484405518)
- [Scenario: Sort Offers By Best Price](#_412880652306163015)
- [Scenario: Sort Offers By Number Of Persons](#6018160662661496700)
- [Scenario: Sort Offers By Popularity](#7048388241293701071)

Tags: Traveller, Offer, Room

> Narrative:
> As a *traveler* I want to *find available rooms* for my trip *so that I can book a room for my stay*.
> 

```plantuml
@startuml
left to right direction
:Traveler:
Traveler --> (Find available rooms)
Traveler --> (Select best offer from list)
Traveler --> (Add to shopping cart)
@enduml
```

```plantuml
@startuml
start
repeat :Insert search criteria;
:Review provided offers;
backward:Refine search criteria;
repeat while (one offered room acceptable) is (no)
-> yes;
:Select room;
:Add to shopping cart;
stop
@enduml
```

```plantuml
@startsalt
{
{
^2 Pers.^ | "City, Postalcode, ..." | ^2026-01-06^ | ^2026-01-18^ | [Search <&magnifying-glass>]
}
{
[] Shower | [] Bathrobe | [X] Hairdryer | [] Television | [X] WiFi
[] Minibar | [X] Safe | [X] Balcony | [] Iron | [X] Desk
}
{T#
Persons | City | Accommodation | Address | Bed | Details | Book
2 | Munich | Hotel Krone | Schlossallee 123 |Double Bed | <&external-link> | <&task>
4 | Munich | Parkhotel | Wittelbacherstr. 48 |2 King-Size | <&external-link> |
}
{
[Book <&basket>]
}
}
@endsalt
```

## Feature: Find Available Rooms <a id="_2702809815721180922"></a>

### Scenario: Do Not List Rooms In Other Cities <a id="_3964162184019683681"></a>
- **Given** rooms only available in berlin
- **When** traveler looks for available rooms in munich
- **Then** he should receive no offers for rooms in berlin

### Scenario: Do Not List Rooms That Are Already Booked <a id="_2571482536746429236"></a>
- **Given** some already booked rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive no offers for already booked rooms

#### Availability for different booking situations and dates:

| Booked Room From | Booked Room To | Request From | Request To | Room Available? |
| --- | --- | --- | --- | --- |
| 2026.01.05 | 2026.01.10 | 2026.01.12 | 2026.01.14 | ✅ |
| 2026.01.05 | 2026.01.10 | 2026.01.10 | 2026.01.12 | ❌ |
| 2026.01.05 | 2026.01.10 | 2026.01.06 | 2026.01.08 | ❌ |
| 2026.01.05 | 2026.01.10 | 2026.01.02 | 2026.01.12 | ❌ |
| 2026.01.05 | 2026.01.10 | 2026.01.02 | 2026.01.05 | ❌ |
| 2026.01.05 | 2026.01.10 | 2026.01.02 | 2026.01.04 | ✅ |

### Scenario: Do Not List Rooms That Are To Small <a id="8511344574792057935"></a>
- **Given** some available rooms in munich for one or two persons
- **When** traveler looks for available rooms for five persons in munich
- **Then** he should receive no offers for smaller rooms

### Scenario: Do Not List Rooms With Missing Facilities <a id="_5073373872696216321"></a>
- **Given** some available rooms in munich without balcony
- **When** traveler looks for available rooms with balcony in munich
- **Then** he should receive no offers for rooms missing the balcony

### Scenario: Find Available Rooms By City <a id="8513992832568828342"></a>
- **Given** some available rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive offers for the available rooms in munich

### Scenario: Show Advertisement <a id="_4436075718825041637"></a>
- **Given** some available rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive offers for the available rooms in munich and advertisements

## Feature: Select Best Offer From List <a id="_7646588229473607395"></a>

### Scenario: Show Room Details <a id="1426551937484405518"></a>

See also: [Display Room Details Spec](./DisplayRoomDetailsSpec-10637542.md)
- **Given** some offers for available rooms
- **When** select an offer
- **Then** the offers room details should be shown

### Scenario: Sort Offers By Best Price <a id="_412880652306163015"></a>
- **Given** some offers for available rooms
- **When** sort offers by best price
- **Then** the offers should be listed beginning with the cheapest rooms first

### Scenario: Sort Offers By Number Of Persons <a id="6018160662661496700"></a>
- **Given** some offers for available rooms
- **When** sort offers by number of persons
- **Then** the offers should be listed beginning with the smallest rooms first

### Scenario: Sort Offers By Popularity <a id="7048388241293701071"></a>
- **Given** some offers for available rooms
- **When** sort offers by popularity
- **Then** the offers should be listed beginning with the most popular rooms first

## Scenario: Add Selected Room To Shopping Cart <a id="5773277229795243366"></a>
- **Given** a registered traveler
- **And** some available rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive offers for the available rooms in munich
- **When** traveler selects the best offer
- **And** adds it to the shopping cart
- **Then** the room is added to the travelers shopping cart
