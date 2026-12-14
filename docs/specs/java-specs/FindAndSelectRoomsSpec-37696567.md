---
id: _2312296983137696567
module: :java-specs
package: com.github.mictaege.travel_agency
class: FindAndSelectRoomsSpec
tags: [Traveller, Offer, Room]
refs: []
seeAlso: [com.github.mictaege.travel_agency.DisplayRoomDetailsSpec]
---
# Find And Select Rooms Spec <a id="_2312296983137696567"></a>

## Contents
- [Feature: Find Available Rooms](#_5950789997418601436)
- [Scenario: Find Available Rooms By City](#3394589183346916799)
- [Scenario: Sort Offers By Number Of Persons](#2790323273670464283)
- [Feature: Select Best Offer From List](#5563977854909659823)
- [Scenario: Do Not List Rooms In Other Cities](#1112291931163792640)
- [Scenario: Sort Offers By Popularity](#_5435138412731372799)
- [Scenario: Add Selected Room To Shopping Cart](#4652412439040570515)
- [Scenario: Do Not List Rooms That Are To Small](#_1396034431422758251)
- [Scenario: Sort Offers By Best Price](#5024850728399494217)
- [Scenario: Do Not List Rooms With Missing Facilities](#2975005656876376374)
- [Scenario: Show Room Details](#_8031598069305937824)
- [Scenario: Do Not List Rooms That Are Already Booked](#3621377483085125540)
- [Scenario: Show Advertisement](#_193042934298035015)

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

## Feature: Find Available Rooms <a id="_5950789997418601436"></a>

### Scenario: Find Available Rooms By City <a id="3394589183346916799"></a>
- **Given** some available rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive offers for the available rooms in munich

### Scenario: Do Not List Rooms In Other Cities <a id="1112291931163792640"></a>
- **Given** rooms only available in berlin
- **When** traveler looks for available rooms in munich
- **Then** he should receive no offers for rooms in berlin

### Scenario: Do Not List Rooms That Are To Small <a id="_1396034431422758251"></a>
- **Given** some available rooms in munich for one or two persons
- **When** traveler looks for available rooms for five persons in munich
- **Then** he should receive no offers for smaller rooms

### Scenario: Do Not List Rooms With Missing Facilities <a id="2975005656876376374"></a>
- **Given** some available rooms in munich without balcony
- **When** traveler looks for available rooms with balcony in munich
- **Then** he should receive no offers for rooms missing the balcony

### Scenario: Do Not List Rooms That Are Already Booked <a id="3621377483085125540"></a>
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

### Scenario: Show Advertisement <a id="_193042934298035015"></a>
- **Given** some available rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive offers for the available rooms in munich and advertisements

## Feature: Select Best Offer From List <a id="5563977854909659823"></a>

### Scenario: Sort Offers By Number Of Persons <a id="2790323273670464283"></a>
- **Given** some offers for available rooms
- **When** sort offers by number of persons
- **Then** the offers should be listed beginning with the smallest rooms first

### Scenario: Sort Offers By Popularity <a id="_5435138412731372799"></a>
- **Given** some offers for available rooms
- **When** sort offers by popularity
- **Then** the offers should be listed beginning with the most popular rooms first

### Scenario: Sort Offers By Best Price <a id="5024850728399494217"></a>
- **Given** some offers for available rooms
- **When** sort offers by best price
- **Then** the offers should be listed beginning with the cheapest rooms first

### Scenario: Show Room Details <a id="_8031598069305937824"></a>

See also: [Display Room Details Spec](./DisplayRoomDetailsSpec-56741788.md)
- **Given** some offers for available rooms
- **When** select an offer
- **Then** the offers room details should be shown

## Scenario: Add Selected Room To Shopping Cart <a id="4652412439040570515"></a>
- **Given** a registered traveler
- **And** some available rooms in munich
- **When** traveler looks for available rooms in munich
- **Then** he should receive offers for the available rooms in munich
- **When** traveler selects the best offer
- **And** adds it to the shopping cart
- **Then** the room is added to the travelers shopping cart
