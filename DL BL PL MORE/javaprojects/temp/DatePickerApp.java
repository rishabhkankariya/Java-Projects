import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class DatePickerApp {

    // Main JFrame setup
    private JFrame frame;
    private JTextField dateTextField;
    private JButton openCalendarButton;

    public DatePickerApp() {
        frame = new JFrame("Date Picker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        // Text field for date input
        dateTextField = new JTextField(15);
        dateTextField.setEditable(false); // To prevent manual editing, only show selected date
        frame.add(dateTextField);

        // Button to open calendar dialog
        openCalendarButton = new JButton("Open Calendar");
        frame.add(openCalendarButton);

        // Action Listener for button to open calendar
        openCalendarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openCalendarDialog();
            }
        });

        frame.setVisible(true);
    }

    // Opens the calendar dialog to select a date
    private void openCalendarDialog() {
        // Create the calendar dialog
        JDialog calendarDialog = new JDialog(frame, "Select Date", true);
        calendarDialog.setSize(300, 300);
        calendarDialog.setLayout(new BorderLayout());

        // Initialize current date
        LocalDate currentDate = LocalDate.now();

        // Create calendar grid panel
        JPanel calendarPanel = new JPanel(new GridLayout(0, 7)); // 7 columns for days of the week
        String[] dayNames = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (String dayName : dayNames) {
            JLabel label = new JLabel(dayName, JLabel.CENTER);
            calendarPanel.add(label);
        }

        // Get the first day of the month and number of days in the month
        YearMonth yearMonth = YearMonth.now();
        int firstDayOfMonth = currentDate.withDayOfMonth(1).getDayOfWeek().getValue(); // 1 = Monday, 7 = Sunday
        int daysInMonth = yearMonth.lengthOfMonth();

        // Add empty labels for days before the first day of the month
        for (int i = 0; i < firstDayOfMonth; i++) {
            calendarPanel.add(new JLabel(""));
        }

        // Add the days of the month to the grid
        for (int day = 1; day <= daysInMonth; day++) {
            String dayText = String.valueOf(day);
            JLabel dayLabel = new JLabel(dayText, JLabel.CENTER);
            dayLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            dayLabel.setPreferredSize(new Dimension(30, 30));

            // Action listener for selecting a day
            dayLabel.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    // Set the selected date in the text field
                    dateTextField.setText(currentDate.withDayOfMonth(Integer.parseInt(dayText)).toString());
                    calendarDialog.dispose(); // Close the calendar dialog
                }
            });

            calendarPanel.add(dayLabel);
        }

        // Add the calendar panel to the dialog
        calendarDialog.add(calendarPanel, BorderLayout.CENTER);

        // Show the dialog
        calendarDialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new DatePickerApp(); // Create the DatePickerApp
            }
        });
    }
}
