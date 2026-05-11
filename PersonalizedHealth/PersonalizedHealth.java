package personalizedhealth;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class PersonalizedHealth extends Application {

    private ComboBox<String> geneComboBox; // ComboBox for gene selection
    private TextArea resultArea;
    private Button treatmentButton; // Declare the treatment button

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("My Health Map");

        // Initialize the ComboBox with gene names
        geneComboBox = new ComboBox<>();
        List<String> genes = Arrays.asList(
            "DYNC2H1", "H3F3A", "HEXA", "APC", "CFAP43", "CDKL5", "ERCC8", "MLH1", "SYNE1",
            "SQSTM1", "BICD2", "RNASEH2B", "MORC2", "APOA1", "PROS1", "IGFALS", "FLNC",
            "ATP7B", "USP9X", "NF1", "PKD1", "HBB", "CRTAP", "TNNI3", "NFKB1", "BBS2",
            "BARD1", "LMX1B", "MAP3K7", "FBN2", "L1CAM", "CACNA1A", "GJA1", "DLG4", "WNT10A",
            "GABBR1", "COL7A1", "FBN1", "PTCH1", "SPEG", "TMEM38B", "HIBCH", "KCTD3", "HCN1",
            "KLHL15", "HECW2", "BCOR", "UBA2", "PRNP", "DCN", "NOG", "SHQ1", "GRIA3", "WNT10A",
            "GCK", "COL4A5", "EPS8", "SLC5A2", "BCL11B", "NSD1", "FLNA", "COL2A1", "MSH6",
            "RNPEPL1", "CAPN10", "GPR35", "AQP12B", "AQP12A", "KIF1A", "AGXT", "MAB21L4",
            "SNED1", "MTERF4", "PASK", "PPP1R7", "ANO7", "HDLBP", "FARP2", "STK25", "BOK",
            "THAP4", "ATG4B", "DTYMK", "ING5", "D2HGDH", "GAL3ST2", "NEU4", "PDCD1", "RTP5",
            "ERCC6", "ATRX", "SLC19A3", "ASL", "CRYBB2", "SGCE", "DSG2", "GRID2", "SDHB",
            "COL4A1", "TUBB4A", "GPC3", "AKT3", "PRDM13", "CCNC", "TSTD3"
        );
        geneComboBox.getItems().addAll(genes);
        geneComboBox.setPromptText("Select Gene");

        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> searchGene());

        treatmentButton = new Button("Treat");
        treatmentButton.setOnAction(e -> getTreatmentAndMedicines());
        treatmentButton.setVisible(false); // Initially hide the treatment button

        resultArea = new TextArea();
        resultArea.setEditable(false);

        VBox layout = new VBox(10);
        layout.getChildren().addAll(geneComboBox, searchButton, treatmentButton, resultArea);

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void searchGene() {
        String geneName = geneComboBox.getValue(); 
        if (geneName == null) {
            resultArea.setText("Please select a gene.");
            return;
        }

        StringBuilder result = new StringBuilder();

        File csvFile = new File("C:\\Users\\My PC\\OneDrive\\Documents\\NetBeansProjects\\PersonalizedHealth\\HGV.csv");

        try (Scanner sc = new Scanner(csvFile)) {
            boolean found = false;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(","); // Split the line into data

                if (data[0].equalsIgnoreCase(geneName)) {
                    result.append("Gene Name: ").append(data[0]).append("\n")
                          .append("Locus: ").append(data[1]).append("\n")
                          .append("Mutation Type: ").append(data[2]).append("\n")
                          .append("Disease: ").append(data[3]).append("\n")
                          .append("Protein Alteration: ").append(data[6]).append("\n")
                          .append("Codon change: ").append(data[7]).append("\n")
                          .append("Chromosome: ").append(data[8]).append("\n");
                    found = true;
                    break; // Exit the loop once the gene is found
                }
            }

            if (!found) {
                result.append("Gene not found.");
            } else {
                treatmentButton.setVisible(true); // Show the treatment button if the gene is found
            }

        } catch (FileNotFoundException e) {
            result.append("Error reading file: ").append(e.getMessage());
        }

        resultArea.setText(result.toString());
    }

    private void getTreatmentAndMedicines() {
        String geneName = geneComboBox.getValue(); // Get selected gene from ComboBox
        StringBuilder result = new StringBuilder();

        // Update the file path to your CSV file
        File csvFile = new File("C:\\Users\\My PC\\OneDrive\\Documents\\NetBeansProjects\\PersonalizedHealth\\HGV.csv");

        try (Scanner sc = new Scanner(csvFile)) {
            boolean found = false;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(","); // Split the line into data

                if (data[0].equalsIgnoreCase(geneName)) {
                    result.append("Treatment: ").append(data[4]).append("\n")
                          .append("Medicines: ").append(data[5]).append("\n");
                    found = true;
                    break; // Exit the loop once the gene is found
                }
            }

            if (!found) {
                result.append("Gene not found.");
            }

        } catch (FileNotFoundException e) {
            result.append("Error reading file: ").append(e.getMessage());
        }

        resultArea.setText(result.toString());
    }
}