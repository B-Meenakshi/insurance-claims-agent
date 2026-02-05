# Autonomous Insurance Claims Processing Agent (Java)

## Overview
This project is a lightweight Java console application that simulates an autonomous insurance claims processing agent.

## Problem Solved
The agent:
- Extracts key fields from FNOL (First Notice of Loss) data
- Identifies missing or incomplete mandatory fields
- Applies business routing rules
- Provides an explanation for the routing decision

## Approach
- FNOL data is simulated as structured input to focus on core claim-processing logic
- The application is designed to be lightweight and easy to extend
- Routing decisions are implemented using simple conditional logic

## Extracted Fields
- Policy Number
- Policyholder Name
- Claim Type
- Estimated Damage
- Description

## Routing Rules
- Estimated damage < 25,000 → Fast-track
- Missing mandatory fields → Manual Review
- Fraud-related keywords → Investigation Flag
- Injury claims → Specialist Queue

## Output
The application prints the result in JSON format containing:
- Extracted fields
- Missing fields
- Recommended route
- Reasoning

## How to Run
1. Navigate to src/main/java
2. Compile:
   javac com/synapx/claims/Main.java
3. Run:
   java com.synapx.claims.Main

## Notes
- No UI included
- Plain Java implementation
- Designed for clarity and extensibility
