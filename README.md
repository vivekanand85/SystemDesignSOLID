Question — SOLID Principles
A telecom system needs to support multiple mobile network providers such
as Jio, Airtel, and Vodafone. Each provider offers two main services:
1. Route outbound calls
2. Handle data usage requests
All providers must route these calls and data requests through a Central
Telecom Exchange, which logs the request and forwards it appropriately.
Currently, the company plans to add more providers in the future (e.g.,
BSNL, MTNL), and also expects providers to change their routing logic
independently.

Task
Design a software architecture following the SOLID principles to support
this scenario.
Your design must:
1. Allow each provider to implement its own routing strategy for calls
and data.
2. Allow new providers to be added without modifying existing code.
3. Allow the Central Exchange to handle generic provider requests
without knowing the details of each provider.
4. Keep responsibilities separated and avoid tightly coupled classes.
