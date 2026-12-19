
package com.studyroom;

import com.studyroom.model.Student;
import com.studyroom.model.StudyRoom;
import com.studyroom.model.StudySession;
import com.studyroom.model.DoubtSession;

import com.studyroom.service.AuthService;
import com.studyroom.service.StudyRoomService;
import com.studyroom.service.SessionService;
import com.studyroom.service.BookingService;
import com.studyroom.service.DoubtSessionService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final AuthService authService = new AuthService();
    private static final StudyRoomService roomService = new StudyRoomService();
    private static final SessionService sessionService = new SessionService();
    private static final BookingService bookingService = new BookingService();
    private static final DoubtSessionService doubtService =
            new DoubtSessionService();

    private static Student loggedInStudent = null;

    public static void main(String[] args) {

        System.out.println("===== UPDATED STUDY SCHEDULER VERSION =====");

        while (true) {

            if (loggedInStudent == null) {
                showMainMenu();
            } else {
                showDashboard();
            }
        }
    }

    // ==========================================
    // MAIN MENU
    // ==========================================

    private static void showMainMenu() {

        System.out.println("\n========== STUDY SCHEDULER ==========");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1:
                registerStudent();
                break;

            case 2:
                loginStudent();
                break;

            case 3:
                System.out.println("Thank you for using Study Scheduler!");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    // ==========================================
    // STUDENT REGISTRATION
    // ==========================================

    private static void registerStudent() {

        System.out.println("\n========== STUDENT REGISTRATION ==========");

        try {

            System.out.print("Enter full name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter course: ");
            String course = sc.nextLine().trim();

            System.out.print("Create password: ");
            String password = sc.nextLine();

            System.out.print("Confirm password: ");
            String confirmPassword = sc.nextLine();

            if (!password.equals(confirmPassword)) {
                System.out.println("Passwords do not match!");
                return;
            }

            String result = authService.register(
                    name, email, course, password
            );

            System.out.println(result);

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Registration error: " + e.getMessage());
        }
    }

    // ==========================================
    // STUDENT LOGIN
    // ==========================================

    private static void loginStudent() {

        System.out.println("\n========== STUDENT LOGIN ==========");

        try {

            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            Student student = authService.login(email, password);

            if (student != null) {

                loggedInStudent = student;

                System.out.println("\nLogin successful!");
                System.out.println("Welcome, " + student.getFullName());

            } else {
                System.out.println("Invalid email or password.");
            }

        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
    }

    // ==========================================
    // STUDENT DASHBOARD
    // ==========================================

    private static void showDashboard() {

        System.out.println("\n========== STUDENT DASHBOARD ==========");
        System.out.println("Logged in as: " + loggedInStudent.getFullName());

        System.out.println("\n----- STUDENT MANAGEMENT -----");
        System.out.println("1. View Profile");

        System.out.println("\n----- STUDY ROOM MANAGEMENT -----");
        System.out.println("2. Create Study Room");
        System.out.println("3. View All Study Rooms");
        System.out.println("4. Join Study Room");

        System.out.println("\n----- STUDY SESSION MANAGEMENT -----");
        System.out.println("5. Schedule Study Session");
        System.out.println("6. View All Study Sessions");

        System.out.println("\n----- BOOKING MANAGEMENT -----");
        System.out.println("7. Book a Study Session");
        System.out.println("8. Cancel Booking");

        System.out.println("\n----- DOUBT SESSION MANAGEMENT -----");
        System.out.println("9. Post a Doubt");
        System.out.println("10. View Open Doubts");
        System.out.println("11. Offer Help");
        System.out.println("12. Resolve a Doubt");

        System.out.println("\n13. Logout");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1:
                viewProfile();
                break;

            case 2:
                createStudyRoom();
                break;

            case 3:
                viewAllRooms();
                break;

            case 4:
                joinStudyRoom();
                break;

            case 5:
                scheduleStudySession();
                break;

            case 6:
                viewAllStudySessions();
                break;

            case 7:
                bookStudySession();
                break;

            case 8:
                cancelBooking();
                break;

            case 9:
                postDoubt();
                break;
            case 10:
                viewOpenDoubts();
                pauseForEnter();
                break;

            case 11:
                offerHelp();
                break;

            case 12:
                resolveDoubt();
                break;

            case 13:
                loggedInStudent = null;
                System.out.println("Logged out successfully!");
                break;

            default:
                System.out.println("Invalid choice. Please enter 1-13.");
        }
    }

    // ==========================================
    // VIEW PROFILE
    // ==========================================

    private static void viewProfile() {

        System.out.println("\n========== STUDENT PROFILE ==========");

        try {

            Student student = authService.getProfile(
                    loggedInStudent.getStudentId()
            );

            if (student == null) {
                System.out.println("Student profile not found.");
                return;
            }

            System.out.println("Student ID : " + student.getStudentId());
            System.out.println("Name       : " + student.getFullName());
            System.out.println("Email      : " + student.getEmail());
            System.out.println("Course     : " + student.getCourse());

        } catch (SQLException e) {
            System.out.println("Profile error: " + e.getMessage());
        }
    }

    // ==========================================
    // CREATE STUDY ROOM
    // ==========================================

    private static void createStudyRoom() {

        System.out.println("\n========== CREATE STUDY ROOM ==========");

        try {

            System.out.print("Enter room name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter room description: ");
            String description = sc.nextLine().trim();

            int capacity = readInt("Enter maximum room capacity: ");

            if (capacity <= 0) {
                System.out.println("Capacity must be greater than zero.");
                return;
            }

            boolean created = roomService.createRoom(
                    name,
                    description,
                    capacity,
                    loggedInStudent.getStudentId()
            );

            if (created) {
                System.out.println("Study room created successfully!");
            } else {
                System.out.println("Unable to create study room.");
            }

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Room creation error: " + e.getMessage());
        }
    }

    // ==========================================
    // VIEW ALL STUDY ROOMS
    // ==========================================

    private static void viewAllRooms() {

        System.out.println("\n========== ALL STUDY ROOMS ==========");

        try {

            List<StudyRoom> rooms = roomService.getAllRooms();

            if (rooms.isEmpty()) {
                System.out.println("No study rooms available.");
                return;
            }

            for (StudyRoom room : rooms) {

                System.out.println("\nRoom ID         : " + room.getRoomId());
                System.out.println("Room Name       : " + room.getRoomName());
                System.out.println("Description     : " + room.getDescription());
                System.out.println("Capacity        : " + room.getCapacity());
                System.out.println("Current Members : " + room.getCurrentMembers());
                System.out.println("Created By      : " + room.getCreatedBy());

                System.out.println("--------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error fetching rooms: " + e.getMessage());
        }
    }

    // ==========================================
    // JOIN STUDY ROOM
    // ==========================================

    private static void joinStudyRoom() {

        System.out.println("\n========== JOIN STUDY ROOM ==========");

        int roomId = readInt("Enter Room ID: ");

        if (roomId <= 0) {
            System.out.println("Invalid Room ID.");
            return;
        }

        try {

            String result = roomService.joinRoom(
                    roomId,
                    loggedInStudent.getStudentId()
            );

            System.out.println(result);

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Join room error: " + e.getMessage());
        }
    }

    // ==========================================
    // SCHEDULE STUDY SESSION
    // ==========================================

    private static void scheduleStudySession() {

        System.out.println("\n========== SCHEDULE STUDY SESSION ==========");

        try {

            int roomId = readInt("Enter Room ID: ");

            System.out.print("Enter session topic: ");
            String topic = sc.nextLine().trim();

            System.out.print("Enter session date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(sc.nextLine().trim());

            System.out.print("Enter start time (HH:MM): ");
            LocalTime startTime = LocalTime.parse(sc.nextLine().trim());

            System.out.print("Enter end time (HH:MM): ");
            LocalTime endTime = LocalTime.parse(sc.nextLine().trim());

            int maxParticipants =
                    readInt("Enter maximum participants: ");

            boolean created = sessionService.createSession(
                    roomId,
                    loggedInStudent.getStudentId(),
                    topic,
                    date,
                    startTime,
                    endTime,
                    maxParticipants
            );

            if (created) {
                System.out.println("Study session scheduled successfully!");
            } else {
                System.out.println("Unable to schedule study session.");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date or time format.");
            System.out.println("Date example: 2026-12-25");
            System.out.println("Time example: 14:30");

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Session scheduling error: " + e.getMessage());
        }
    }

    // ==========================================
    // VIEW ALL STUDY SESSIONS
    // ==========================================

    private static void viewAllStudySessions() {

        System.out.println("\n========== ALL STUDY SESSIONS ==========");

        try {

            List<StudySession> sessions = sessionService.getAllSessions();

            if (sessions.isEmpty()) {
                System.out.println("No study sessions available.");
                return;
            }

            for (StudySession session : sessions) {

                System.out.println("\nSession ID       : " + session.getSessionId());
                System.out.println("Room ID          : " + session.getRoomId());
                System.out.println("Host ID          : " + session.getHostId());
                System.out.println("Topic            : " + session.getTopic());
                System.out.println("Date             : " + session.getSessionDate());
                System.out.println("Start Time       : " + session.getStartTime());
                System.out.println("End Time         : " + session.getEndTime());
                System.out.println("Participants     : "
                        + session.getCurrentBookings()
                        + "/" + session.getMaxParticipants());
                System.out.println("Status           : " + session.getStatus());

                System.out.println("--------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error fetching sessions: " + e.getMessage());
        }
    }

    // ==========================================
    // BOOK STUDY SESSION
    // ==========================================

    private static void bookStudySession() {

        System.out.println("\n========== BOOK STUDY SESSION ==========");

        int sessionId = readInt("Enter Session ID: ");

        if (sessionId <= 0) {
            System.out.println("Invalid Session ID.");
            return;
        }

        try {

            String result = bookingService.bookSession(
                    sessionId,
                    loggedInStudent.getStudentId()
            );

            System.out.println(result);

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Booking error: " + e.getMessage());
        }
    }

    // ==========================================
    // CANCEL BOOKING
    // ==========================================

    private static void cancelBooking() {

        System.out.println("\n========== CANCEL BOOKING ==========");

        int sessionId = readInt("Enter Session ID: ");

        if (sessionId <= 0) {
            System.out.println("Invalid Session ID.");
            return;
        }

        try {

            String result = bookingService.cancelBooking(
                    sessionId,
                    loggedInStudent.getStudentId()
            );

            System.out.println(result);

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Cancellation error: " + e.getMessage());
        }
    }

    // ==========================================
    // POST A DOUBT
    // ==========================================

    private static void postDoubt() {

        System.out.println("\n========== POST A DOUBT ==========");

        try {

            System.out.print("Enter subject: ");
            String subject = sc.nextLine().trim();

            System.out.print("Enter your question: ");
            String question = sc.nextLine().trim();

            System.out.print("Enter preferred date (YYYY-MM-DD) or press Enter to skip: ");
            String dateInput = sc.nextLine().trim();

            LocalDate preferredDate = null;

            if (!dateInput.isEmpty()) {
                preferredDate = LocalDate.parse(dateInput);
            }

            System.out.print("Enter preferred time (HH:MM) or press Enter to skip: ");
            String timeInput = sc.nextLine().trim();

            LocalTime preferredTime = null;

            if (!timeInput.isEmpty()) {
                preferredTime = LocalTime.parse(timeInput);
            }

            boolean created = doubtService.createDoubt(
                    loggedInStudent.getStudentId(),
                    subject,
                    question,
                    preferredDate,
                    preferredTime
            );

            if (created) {
                System.out.println("Doubt posted successfully!");
            } else {
                System.out.println("Unable to post doubt.");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date or time format.");

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Doubt posting error: " + e.getMessage());
        }
    }

    // ==========================================
    // VIEW OPEN DOUBTS - OPTION 10
    // ==========================================

    private static void viewOpenDoubts() {

        System.out.println("\n========== OPEN DOUBTS ==========");

        try {

            System.out.println("Fetching doubts from database...");

            List<DoubtSession> doubts = doubtService.getOpenDoubts();

            System.out.println("Records found: " + doubts.size());

            if (doubts.isEmpty()) {
                System.out.println("No open doubts available.");
                return;
            }

            for (DoubtSession doubt : doubts) {

                System.out.println("\nDoubt ID       : " + doubt.getDoubtId());
                System.out.println("Student ID     : " + doubt.getStudentId());
                System.out.println("Subject        : " + doubt.getSubject());
                System.out.println("Question       : " + doubt.getQuestion());

                System.out.println("Preferred Date : "
                        + (doubt.getPreferredDate() == null
                        ? "Not specified" : doubt.getPreferredDate()));

                System.out.println("Preferred Time : "
                        + (doubt.getPreferredTime() == null
                        ? "Not specified" : doubt.getPreferredTime()));

                System.out.println("Status         : " + doubt.getStatus());

                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {

            System.out.println("Database error while fetching doubts: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    // ==========================================
    // OFFER HELP
    // ==========================================

    private static void offerHelp() {

        System.out.println("\n========== OFFER HELP ==========");

        int doubtId = readInt("Enter Doubt ID: ");

        if (doubtId <= 0) {
            System.out.println("Invalid Doubt ID.");
            return;
        }

        try {

            String result = doubtService.offerHelp(
                    doubtId,
                    loggedInStudent.getStudentId()
            );

            System.out.println(result);

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Offer help error: " + e.getMessage());
        }
    }

    // ==========================================
    // RESOLVE DOUBT
    // ==========================================

    private static void resolveDoubt() {

        System.out.println("\n========== RESOLVE DOUBT ==========");

        int doubtId = readInt("Enter Doubt ID: ");

        if (doubtId <= 0) {
            System.out.println("Invalid Doubt ID.");
            return;
        }

        try {

            String result = doubtService.resolveDoubt(
                    doubtId,
                    loggedInStudent.getStudentId()
            );

            System.out.println(result);

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Resolve doubt error: " + e.getMessage());
        }
    }

    // ==========================================
    // INTEGER INPUT HANDLING
    // ==========================================

    private static void pauseForEnter() {

    System.out.println("\nPress ENTER to return to dashboard...");
    sc.nextLine();
}

    private static int readInt(String message) {

        System.out.print(message);

        String input = sc.nextLine().trim();

        try {
            return Integer.parseInt(input);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return -1;
            
        }
    }
}
