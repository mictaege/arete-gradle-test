---
id: 3469583955561831110
module: :kotlin-specs
package: com.github.mictaege.travel_agency_ktx
class: ComplaintMediationSpec
tags: [Accommodation, Agency, Traveller, Mediation, Offer]
refs: [arete-4]
seeAlso: []
---
# Complaint Mediation Spec <a id="3469583955561831110"></a>

Tags: Mediation, Offer

Refs: [arete-4](https://github.com/mictaege/arete/issues/4)

> Narrative:
> As a *traveler* I want to be able to *fill out complaints* in case of *issues with the accommodation*, so that I can *get a refund*.
> 
> As an *accommodation*, I only want to *give refunds* if complaints are justified to *avoid scams*.
> 
> As a *travel agency*, I want to *process complaints* efficiently, so that I can *resolve issues* and *maintain both, customer and accommodation trust*.

## Journey: Complaint Mediation

Tags: Accommodation, Agency, Traveller

### Variant: Justified Complaint
- **Step** Room booking ⏵️ An accommodation offers some rooms
- **Step** Room booking ⏵️ A traveller searches for a room for 2 people in Munich
- **Step** Room booking ⏵️ The traveller books an offered room
- **Step** Traveller complains ⏵️ After arrival the traveller complains about a missing facility that has been offered
- **Step** Mediation ⏵️ Then the accommodation is told to refund the traveller
- **Step** Mediation ⏵️ The accommodation is paying the refund to the traveller
- **Step** Mediation ⏵️ Finally the case is closed

### Variant: Unjustified Complaint
- **Step** Room booking ⏵️ An accommodation offers some rooms
- **Step** Room booking ⏵️ A traveller searches for a room for 2 people in Munich
- **Step** Room booking ⏵️ The traveller books an offered room
- **Step** Traveller complains ⏵️ After arrival the traveller complains about a missing facility that has not been offered
- **Step** Mediation ⏵️ Then the traveller is told that his complaint has been rejected
- **Step** Mediation ⏵️ Finally the case is closed

## Journey: Refund Not Paid

Tags: Accommodation, Agency, Traveller
- **Step** ⏵️ An accommodation is told to pay a refund
- **Step** ⏵️ The traveler has not received a refund after waiting for 2 weeks
- **Step** ⏵️ The traveler complains about the lack of a refund
- **Step** ⏵️ The agency pays the refund on behalf of the accommodation
- **Step** ⏵️ The agency reprimands the accommodation
