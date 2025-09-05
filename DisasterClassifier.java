import java.awt.*;
import java.awt.event.*;

public class DisasterClassifier extends Frame implements ActionListener {
    Label title, typeLabel, severityLabel, resultLabel;
    Choice disasterType, severityLevel;
    Button classifyButton;

    public DisasterClassifier() {
        // Frame setup
        setTitle("Disaster Classification");
        setSize(400, 300);
        setLayout(null);
        setVisible(true);

        // Title
        title = new Label("Disaster Classification System");
        title.setBounds(80, 40, 250, 20);
        add(title);

        // Disaster Type
        typeLabel = new Label("Disaster Type:");
        typeLabel.setBounds(50, 80, 100, 20);
        add(typeLabel);

        disasterType = new Choice();
        disasterType.setBounds(160, 80, 150, 20);
        disasterType.add("Earthquake");
        disasterType.add("Flood");
        disasterType.add("Cyclone");
        disasterType.add("Wildfire");
        disasterType.add("Landslide");
        add(disasterType);

        // Severity Level
        severityLabel = new Label("Severity Level:");
        severityLabel.setBounds(50, 120, 100, 20);
        add(severityLabel);

        severityLevel = new Choice();
        severityLevel.setBounds(160, 120, 150, 20);
        severityLevel.add("Low");
        severityLevel.add("Moderate");
        severityLevel.add("High");
        severityLevel.add("Critical");
        add(severityLevel);

        // Button
        classifyButton = new Button("Classify");
        classifyButton.setBounds(150, 160, 80, 30);
        classifyButton.addActionListener(this);
        add(classifyButton);

        // Result Label
        resultLabel = new Label("");
        resultLabel.setBounds(50, 210, 300, 20);
        add(resultLabel);

        // Window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String type = disasterType.getSelectedItem();
        String severity = severityLevel.getSelectedItem();
        String classification = classifyDisaster(type, severity);
        resultLabel.setText("Classification: " + classification);
    }

    private String classifyDisaster(String type, String severity) {
        // Simple logic for demonstration
        if (severity.equals("Critical")) return "Emergency Response Required";
        if (severity.equals("High")) return "Immediate Action Needed";
        if (severity.equals("Moderate")) return "Monitor Closely";
        return "Low Risk";
    }

    public static void main(String[] args) {
        new DisasterClassifier();
    }
}