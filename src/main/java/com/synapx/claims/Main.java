package com.synapx.claims;

import java.io.File;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        // -------- Read FNOL TXT --------
        Map<String, String> fnolData = new HashMap<>();

        File file = new File("src/main/resources/fnol_sample.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.contains("=")) {
                String[] parts = line.split("=", 2);
                fnolData.put(parts[0].trim(), parts[1].trim());
            }
        }
        scanner.close();

        // -------- Extract Fields --------
        String policyNumber = fnolData.getOrDefault("PolicyNumber", "");
        String policyholderName = fnolData.getOrDefault("PolicyholderName", "");
        String effectiveDates = fnolData.getOrDefault("EffectiveDates", "");

        String incidentDate = fnolData.getOrDefault("IncidentDate", "");
        String incidentTime = fnolData.getOrDefault("IncidentTime", "");
        String location = fnolData.getOrDefault("Location", "");
        String description = fnolData.getOrDefault("Description", "");

        String claimant = fnolData.getOrDefault("Claimant", "");
        String thirdParty = fnolData.getOrDefault("ThirdParty", "");
        String contactDetails = fnolData.getOrDefault("ContactDetails", "");

        String assetType = fnolData.getOrDefault("AssetType", "");
        String assetId = fnolData.getOrDefault("AssetId", "");
        double estimatedDamage = Double.parseDouble(
                fnolData.getOrDefault("EstimatedDamage", "0")
        );

        String claimType = fnolData.getOrDefault("ClaimType", "");
        boolean attachmentsProvided = Boolean.parseBoolean(
                fnolData.getOrDefault("AttachmentsProvided", "false")
        );
        double initialEstimate = Double.parseDouble(
                fnolData.getOrDefault("InitialEstimate", "0")
        );

        // -------- Extracted Fields --------
        Map<String, String> extractedFields = new LinkedHashMap<>();
        extractedFields.put("PolicyNumber", policyNumber);
        extractedFields.put("PolicyholderName", policyholderName);
        extractedFields.put("EffectiveDates", effectiveDates);
        extractedFields.put("IncidentDate", incidentDate);
        extractedFields.put("IncidentTime", incidentTime);
        extractedFields.put("Location", location);
        extractedFields.put("Description", description);
        extractedFields.put("Claimant", claimant);
        extractedFields.put("ThirdParty", thirdParty);
        extractedFields.put("ContactDetails", contactDetails);
        extractedFields.put("AssetType", assetType);
        extractedFields.put("AssetId", assetId);
        extractedFields.put("EstimatedDamage", String.valueOf(estimatedDamage));
        extractedFields.put("ClaimType", claimType);

        // -------- Missing Fields --------
        List<String> missingFields = new ArrayList<>();
        if (policyNumber.isEmpty()) missingFields.add("Policy Number");
        if (claimType.isEmpty()) missingFields.add("Claim Type");
        if (!attachmentsProvided) missingFields.add("Attachments");

        // -------- Routing Logic --------
        String route;
        if (!missingFields.isEmpty()) {
            route = "Manual Review";
        } else if (description.toLowerCase().contains("fraud")
                || description.toLowerCase().contains("inconsistent")
                || description.toLowerCase().contains("staged")) {
            route = "Investigation Flag";
        } else if (claimType.equalsIgnoreCase("injury")) {
            route = "Specialist Queue";
        } else if (estimatedDamage < 25000) {
            route = "Fast-track";
        } else {
            route = "Standard Processing";
        }

        // -------- Reasoning --------
        String reasoning = "Claim routed based on FNOL field extraction, "
                + "mandatory field validation, and routing rules.";

        // -------- Output --------
        System.out.println("{");
        System.out.println("  \"extractedFields\": " + extractedFields + ",");
        System.out.println("  \"missingFields\": " + missingFields + ",");
        System.out.println("  \"recommendedRoute\": \"" + route + "\",");
        System.out.println("  \"reasoning\": \"" + reasoning + "\"");
        System.out.println("}");
    }
}
