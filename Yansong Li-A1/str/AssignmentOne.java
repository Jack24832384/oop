import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 主类 - 包含main方法和程序入口
 */
public class AssignmentOne {

    // 用于存储预约的ArrayList
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    // 🔥 新增验证方法
    private static boolean isValidAustralianMobile(String mobile) {
        return mobile != null && mobile.matches("^04\\d{8}$");
    }

    // 🔥 新增验证方法
    private static boolean isValidTimeSlot(String timeSlot) {
        if (timeSlot == null) return false;
        return timeSlot.matches("^([01]?[0-9]|2[0-3]):[0-5][0-9]$");
    }

    // 🔥 新增验证方法
    private static boolean isValidPatientName(String name) {
        return name != null && name.trim().length() >= 2 && name.matches("^[a-zA-Z\\s]+$");
    }

    // 🔥 新增：使用Stream API的高级查询方法
    public static List<Appointment> getAppointmentsByDoctor(HealthProfessional doctor) {
        return appointments.stream()
                .filter(apt -> apt.getDoctor().equals(doctor))
                .collect(Collectors.toList());
    }

    // 🔥 新增：统计医生预约数量
    public static long countAppointmentsByDoctor(HealthProfessional doctor) {
        return appointments.stream()
                .filter(apt -> apt.getDoctor().equals(doctor))
                .count();
    }

    // 🔥 新增：按时间排序预约
    public static List<Appointment> getAppointmentsSortedByTime() {
        return appointments.stream()
                .sorted((a1, a2) -> a1.getTimeSlot().compareTo(a2.getTimeSlot()))
                .collect(Collectors.toList());
    }

    // 🔥 新增：查找患者预约
    public static Optional<Appointment> findAppointmentByPatientMobile(String mobile) {
        return appointments.stream()
                .filter(apt -> apt.getPatientMobile().equals(mobile))
                .findFirst();
    }

    public static void main(String[] args) {

        // Part 3 – Using classes and objects
        System.out.println("// Part 3 – Using classes and objects");

        // 创建三个全科医生对象
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Smith", "Family Medicine", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Johnson", "Primary Care", true);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Brown", "General Practice", false);

        // 创建两个外科医生对象
        Surgeon surgeon1 = new Surgeon(201, "Dr. Wilson", "Surgery", "Cardiac Surgery");
        Surgeon surgeon2 = new Surgeon(202, "Dr. Davis", "Surgery", "Neuro Surgery");

        // 打印所有健康专业人员的详细信息
        gp1.printHealthProfessionalDetails();
        gp2.printHealthProfessionalDetails();
        gp3.printHealthProfessionalDetails();
        surgeon1.printHealthProfessionalDetails();
        surgeon2.printHealthProfessionalDetails();

        // 🔥 多态演示
        System.out.println("\n--- Polymorphism Demonstration ---");
        HealthProfessional[] professionals = {gp1, gp2, surgeon1, surgeon2};
        for (HealthProfessional professional : professionals) {
            System.out.println(professional.getName() + ": " + professional.getRoleDescription());
            professional.performDuty();
            System.out.println();
        }

        System.out.println("---");

        // Part 5 – Collection of appointments
        System.out.println("// Part 5 – Collection of appointments");

        // 🔥 使用try-catch处理可能的异常
        try {
            createAppointment("John Doe", "0412345678", "09:00", gp1);
            createAppointment("Jane Smith", "0498765432", "10:30", gp2);
            createAppointment("Mike Johnson", "0432145698", "14:00", surgeon1);
            createAppointment("Sarah Wilson", "0456789123", "15:30", surgeon2);

            // 🔥 测试错误情况（演示异常处理）
            createAppointment("", "0412345678", "09:00", gp1); // 无效姓名
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Appointment creation failed: " + e.getMessage());
        }

        // 打印现有预约
        printExistingAppointments();

        // 🔥 演示高级集合功能
        System.out.println("\n--- Advanced Collection Features ---");
        System.out.println("Appointments with Dr. Smith: " + countAppointmentsByDoctor(gp1));

        List<Appointment> sortedAppointments = getAppointmentsSortedByTime();
        System.out.println("Appointments sorted by time:");
        sortedAppointments.forEach(Appointment::printAppointmentDetails);

        // 取消一个预约
        cancelBooking("0498765432");

        // 再次打印现有预约以展示更新后的集合
        printExistingAppointments();

        System.out.println("---");
    }

    /**
     * 创建新预约并添加到ArrayList
     * 利用多态处理不同类型的健康专业人员
     */
    public static void createAppointment(String patientName, String patientMobile,
                                         String timeSlot, HealthProfessional doctor) {
        // 🔥 增强验证
        if (!isValidPatientName(patientName)) {
            throw new IllegalArgumentException("Invalid patient name. Must be at least 2 letters and contain only letters and spaces.");
        }
        if (!isValidAustralianMobile(patientMobile)) {
            throw new IllegalArgumentException("Invalid Australian mobile format. Must be 04XXXXXXXX.");
        }
        if (!isValidTimeSlot(timeSlot)) {
            throw new IllegalArgumentException("Time slot must be in HH:mm format (24-hour).");
        }
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor must be specified.");
        }

        // 创建新预约并添加到列表
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created successfully for " + patientName + " at " + timeSlot);
    }

    /**
     * 显示ArrayList中的现有预约
     */
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }

        System.out.println("Existing Appointments (" + appointments.size() + "):");
        System.out.println("======================");

        for (Appointment appointment : appointments) {
            appointment.printAppointmentDetails();
        }
    }

    /**
     * 使用患者手机号取消预约
     */
    public static void cancelBooking(String patientMobile) {
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Mobile number must be provided.");
            return;
        }

        // 🔥 使用新的状态管理方法
        Optional<Appointment> appointment = findAppointmentByPatientMobile(patientMobile);
        if (appointment.isPresent() && appointment.get().isActive()) {
            appointment.get().cancel();
            appointments.remove(appointment.get());
        } else {
            System.out.println("Error: No active appointment found for mobile number: " + patientMobile);
        }
    }
}