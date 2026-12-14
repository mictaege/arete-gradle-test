---
id: 4592444393774488480
module: :kotlin-specs
package: com.github.mictaege.travel_agency_ktx
class: ManageBookingsSpec
tags: [Accommodation, Traveller, Reservation, Milestone-1]
refs: []
seeAlso: []
---
# Manage Bookings Spec <a id="4592444393774488480"></a>

## Contents
- [Scenario: Cancel Upcoming Booking](#5438875488963321929)
- [Scenario: List Booking History](#7043184231921580256)
- [Scenario: List Upcoming Bookings](#_844197817252824362)

Tags: Accommodation, Traveller, Reservation, Milestone-1

> Narrative:
> As a *traveler* I want to *list my bookings* so that I can *see my upcoming bookings*
> and I want to *list my booking history* so that I can *track my past bookings*
> and I want to *cancel an upcoming booking* if I *don't need the room anymore*.

```plantuml
@startuml
left to right direction
:Traveler:
Traveler --> (List upcoming bookings)
Traveler --> (List booking history)
Traveler --> (Cancel upcoming booking)
@enduml
```

## Scenario: Cancel Upcoming Booking <a id="5438875488963321929"></a>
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

## Scenario: List Booking History <a id="7043184231921580256"></a>
- **When** traveler lists booking history
- **Then** all past bookings are shown

## Scenario: List Upcoming Bookings <a id="_844197817252824362"></a>
- **When** traveler lists upcoming bookings
- **Then** all upcoming bookings are shown
