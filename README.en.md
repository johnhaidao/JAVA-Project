

# Employee Attendance System

This is a simple employee attendance system that allows administrators to record employee check-in and check-out times and view attendance information.

## Features

- Employee Check-in
- Employee Check-out
- Display Attendance Records
- Show Complete Employee List
- Search Attendance Records by Specific Date

## Usage

To use this attendance system, follow these steps:

1. Run the program.
2. Based on the menu prompts, enter the corresponding number to perform an action:
   - 0: Exit the system
   - 1: Employee Check-in
   - 2: Employee Check-out
   - 3: Display Attendance Records
   - 4: Show Complete Employee List
3. For check-in and check-out operations, enter the employee's name as prompted.
4. To view attendance records for a specific date, enter the date (format: yyyyMMdd) when prompted; if you press Enter directly, records for the current day will be displayed.

## Technical Details

- Programming Language: Java
- Data Structures: `Map` is used to store check-in and check-out times, and `Set` is used to store employee lists and attendance records.
- System Time: Java's `LocalDateTime` and `LocalDate` are used to handle time and date.
- Input: User input is obtained using `Scanner`.
- Output: Attendance records are printed using `System.out.println`.

## Code Structure

- `AttendanceSystem.java`: Main attendance system logic.
- `Main.java`: Example entry point, includes simple welcome messages and loop printing.

## Contribution

If you are interested in contributing to this project, please submit a pull request or open an issue in the project's issue tracking system.

## License

This project is licensed under the MIT License. For details, please refer to the LICENSE file.