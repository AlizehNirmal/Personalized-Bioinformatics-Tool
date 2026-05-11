# Personalized-Bioinformatics-Tool

My Health Map is a Java-based bioinformatics application designed to bridge the gap between genomic data and clinical insights. It allows users to input specific gene variants and instantly retrieve their chromosomal location, mutation types, associated diseases, and recommended medical treatments.

## Project Structure
The project is organized as a standard NetBeans Java Ant project:

PersonalizedHealth.java: The core application logic containing the JavaFX GUI and CSV parsing algorithms.

HGV.csv: The primary data source containing genomic records, mutation details, and treatment protocols.

build/classes/: Contains the compiled .class files ready for JVM execution.

nbproject/: Configuration files for the NetBeans IDE environment.

## Key Features
### 1. Interactive Gene Exploration
The application features a specialized ComboBox populated with over 100 high-priority genes (such as BRCA, NF1, PKD1, and HBB). Users can quickly select a gene to begin the analysis.

### 2. Genomic Data Retrieval
Upon searching, the system performs a linear scan of the HGV.csv file to extract:

Locus & Chromosome: Precise mapping of the gene's location.

Molecular Data: Specific protein alterations and codon changes.

Clinical Context: The specific disease associated with the identified mutation.

### 3. Dynamic Clinical Recommendations
A unique "Treat" module remains hidden until a valid gene is identified. Once triggered, it provides:

Treatment Protocols: Suggested medical interventions based on the genomic profile.

Pharmaceutical Insights: Specific medicines commonly used to manage the condition.

## Technical Implementation
GUI Framework: Built using JavaFX for a responsive and clean user experience.

Data Handling: Uses java.util.Scanner for efficient row-by-row parsing of biological datasets.

Search Logic: Implements an optimized search loop that terminates immediately upon finding a match, minimizing resource usage.

State Management: The UI dynamically updates button visibility (treatmentButton.setVisible(true)) based on successful data retrieval.

## Prerequisites & Setup
### Requirements
Java Development Kit (JDK): version 8 or higher.

JavaFX SDK: Required for the graphical interface.

IDE: Optimized for NetBeans, but compatible with IntelliJ IDEA or Eclipse.

### Local Configuration
[!IMPORTANT]
The current version uses an absolute file path for the database. To run the project on your machine, you must update the csvFile path in PersonalizedHealth.java:

Java
File csvFile = new File("YOUR_LOCAL_PATH_TO_HGV.csv");
