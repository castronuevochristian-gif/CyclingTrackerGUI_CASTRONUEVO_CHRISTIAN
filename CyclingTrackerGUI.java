import javax.swing.*;        // creates buttons, frames, text fields
import java.awt.*;           // sets colors, fonts, layout
import java.awt.event.*;     // listens for button clicks


/*
PURPOSE OF:Cycling Tracker GUI

Helps user to record and monitor their cycling activities within the week. The program allows the user to set
the number of cycling sessions(Note: How many sessions, not daily session), input the distance and time for each
ride, and automatically calculate the average speed. It also provides a weekly summary showing the total rides, total 
distance, total time, and overall average speed.


HOW TO USE:Cycling Tracker GUI

Step 1: Open the Program

Step 2: Set the Number of Weekly Rides

Step 3: Enter Ride Information
-In the Distance (km) field, enter the distance of the ride in kilometers.
-In the Time (minutes) field, enter how long the ride took in minutes.

Step 4: Click the "Add Ride" Button
-Repeat Steps 3 and 4 until all rides for the week are recorded.

Step 5: View the Weekly Summary

Step 6: Finish or Start a New Week

*/




public class CyclingTrackerGUI {

      // Arrays to store distance and time for each ride in a week
    static double[] distances;
    static double[] times;

    // Variables to control number of rides
    static int maxRides = 0;  // How many rides did this week
    static int rideCount = 0;  // Starting count of added rides this week

    public static void main(String[] args) {

        // Create the main application window
        JFrame frame = new JFrame("Cycling Fitness Tracker");
        frame.setSize(520, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Manual layout for beginner clarity
        frame.setLocationRelativeTo(null); // Center the window
        frame.getContentPane().setBackground(new Color(245, 247, 250));

        // Fonts used throughout the interface
        Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 12);

        // Title label displayed at the top
        JLabel title = new JLabel("CYCLING FITNESS TRACKER");
        title.setFont(titleFont);
        title.setBounds(120, 10, 300, 30);
        frame.add(title);

        // Panel for setting number of rides in a week
        JPanel setupPanel = new JPanel();
        setupPanel.setLayout(null);
        setupPanel.setBounds(20, 50, 460, 70);
        setupPanel.setBorder(BorderFactory.createTitledBorder("Weekly Setup"));
        setupPanel.setBackground(new Color(230, 240, 255));

        // Label asking for number of weekly rides
        JLabel ridesLabel = new JLabel("Number of Rides This Week:");
        ridesLabel.setFont(labelFont);
        ridesLabel.setBounds(20, 30, 200, 20);

        // Text field where user inputs total rides for the week
        JTextField ridesField = new JTextField();
        ridesField.setBounds(220, 30, 80, 22);

        // Button to confirm weekly ride count
        JButton setBtn = new JButton("Set");
        setBtn.setFont(buttonFont);
        setBtn.setBounds(320, 28, 80, 25);

        // Add components to weekly setup panel
        setupPanel.add(ridesLabel);
        setupPanel.add(ridesField);
        setupPanel.add(setBtn);
        frame.add(setupPanel);

        // Panel for entering individual ride data
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(null);
        inputPanel.setBounds(20, 130, 460, 130);
        inputPanel.setBorder(BorderFactory.createTitledBorder("Ride Input"));
        inputPanel.setBackground(Color.WHITE);

        // Label and input for distance
        JLabel distanceLabel = new JLabel("Distance (km):");
        distanceLabel.setFont(labelFont);
        distanceLabel.setBounds(30, 35, 120, 20);

        JTextField distanceField = new JTextField();
        distanceField.setBounds(150, 35, 100, 22);
        distanceField.setToolTipText("Enter distance in kilometers");

        // Label and input for time
        JLabel timeLabel = new JLabel("Time (minutes):");
        timeLabel.setFont(labelFont);
        timeLabel.setBounds(30, 70, 120, 20);

        JTextField timeField = new JTextField();
        timeField.setBounds(150, 70, 100, 22);
        timeField.setToolTipText("Enter time in minutes");

        // Button to add a ride entry
        JButton addRideBtn = new JButton("Add Ride");
        addRideBtn.setFont(buttonFont);
        addRideBtn.setBounds(300, 50, 120, 30);
        addRideBtn.setEnabled(false); // Disabled until weekly rides are set
        addRideBtn.setBackground(new Color(60, 120, 200));
        addRideBtn.setForeground(Color.WHITE);
        addRideBtn.setFocusPainted(false);
        addRideBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Add components to input panel
        inputPanel.add(distanceLabel);
        inputPanel.add(distanceField);
        inputPanel.add(timeLabel);
        inputPanel.add(timeField);
        inputPanel.add(addRideBtn);
        frame.add(inputPanel);

        // Text area to display ride logs and summaries
        JTextArea output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Consolas", Font.PLAIN, 12));

        // Scroll pane for the text area
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBounds(20, 270, 460, 160);
        frame.add(scroll);

        // Button to show weekly performance summary
        JButton summaryBtn = new JButton("Weekly Summary");
        summaryBtn.setFont(buttonFont);
        summaryBtn.setBounds(180, 440, 160, 30);
        summaryBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        frame.add(summaryBtn);

        // Action for setting weekly rides
        setBtn.addActionListener(e -> {
            try {
                maxRides = Integer.parseInt(ridesField.getText());

                // Validate input range
                if (maxRides <= 0 || maxRides > 20) {
                    JOptionPane.showMessageDialog(frame,
                            "Enter a value between 1 and 20",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Initialize arrays based on weekly rides
                distances = new double[maxRides];
                times = new double[maxRides];
                rideCount = 0;

                // Clear previous output
                output.setText("");

                // Enable add ride button
                addRideBtn.setEnabled(true);

                JOptionPane.showMessageDialog(frame,
                        "Weekly rides set to " + maxRides,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid number",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Action for adding a ride
        addRideBtn.addActionListener(e -> {
            try {
                // Prevent adding more rides than allowed
                if (rideCount >= maxRides) {
                    JOptionPane.showMessageDialog(frame,
                            "All rides already recorded",
                            "Information",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                // Read distance and time inputs
                double distance = Double.parseDouble(distanceField.getText());
                double time = Double.parseDouble(timeField.getText());

                // Validate values
                if (distance <= 0 || time <= 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Values must be greater than zero",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Store values in arrays
                distances[rideCount] = distance;
                times[rideCount] = time;

                // Calculate average speed
                double speed = (distance / time) * 60;

                // Display ride data
                output.append("Ride " + (rideCount + 1) + "\n");
                output.append("Distance: " + distance + " km\n");
                output.append("Time: " + time + " minutes\n");
                output.append("Average Speed: " + String.format("%.2f", speed) + " km/h\n");
                output.append("____________________________\n");

                // Increase ride count
                rideCount++;

                // Clear fields after input
                distanceField.setText("");
                timeField.setText("");
                distanceField.requestFocus();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numbers",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Action for weekly summary
        summaryBtn.addActionListener(e -> {
            if (rideCount == 0) {
                JOptionPane.showMessageDialog(frame,
                        "No rides recorded yet",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            double totalDistance = 0;
            double totalTime = 0;

            // Loop to compute totals
            for (int i = 0; i < rideCount; i++) {
                totalDistance += distances[i];
                totalTime += times[i];
            }

            double avgSpeed = (totalDistance / totalTime) * 60;

            // Display summary
            output.append("\nWeekly Summary\n");
            output.append("Total Rides: " + rideCount + "\n");
            output.append("Total Distance: " + String.format("%.2f", totalDistance) + " km\n");
            output.append("Total Time: " + String.format("%.2f", totalTime) + " minutes\n");
            output.append("Average Speed: " + String.format("%.2f", avgSpeed) + " km/h\n");
            output.append("____________________________\n");
        });

        // Make the window visible
        frame.setVisible(true);
    }
}