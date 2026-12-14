---
id: _2266144928283052542
module: :java-specs
package: com.github.mictaege.travel_agency
class: ManageBookingsSpec
tags: [Accommodation, Traveller, Reservation, Milestone-1]
refs: []
seeAlso: []
---
# Manage Bookings Spec <a id="_2266144928283052542"></a>

## Contents
- [Scenario: List Upcoming Bookings](#4128679108869656650)
- [Scenario: List Booking History](#8924834675540348979)
- [Scenario: Cancel Upcoming Booking](#9083251831252244881)

Tags: Accommodation, Traveller, Reservation, Milestone-1

> Narrative:
> As a *traveler* I want to *list my bookings* so that I can *see my upcoming bookings*
> and I want to *list my booking history* so that I can *track my past bookings*
> and I want to *cancel an upcoming booking* if I *don't need the room anymore*.
> 

```plantuml
@startuml

left to right direction

:Traveler:
Traveler --> (List upcoming bookings)
Traveler --> (List booking history)
Traveler --> (Cancel upcoming booking)
@enduml
```

## Scenario: List Upcoming Bookings <a id="4128679108869656650"></a>
- **When** traveler lists upcoming bookings
- **Then** all upcoming bookings are shown

## Scenario: List Booking History <a id="8924834675540348979"></a>
- **When** traveler lists booking history
- **Then** all past bookings are shown

## Scenario: Cancel Upcoming Booking <a id="9083251831252244881"></a>
- **Given** is a booking for which cancellation is still possible
- **When** traveler cancels the booking
- **Then** the cancellation was successful

### Examples: Cancellation at different times before start

| Start of stay in x days | Cancellation possible x days before start | Cancellation possible? |
| --- | --- | --- |
| 8 | 4 | true |
| 6 | 4 | true |
| 4 | 4 | true |
| 2 | 4 | false |
| -2 | 4 | false |
| 2 | 0 | false |
| 0 | 0 | false |
| -2 | 0 | false |
