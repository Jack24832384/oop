import java.util.Optional;

/**
 * 预约类
 * 包含患者详情、预约时间和选择的医生
 */
public class Appointment {
    // 🔥 新增枚举类型
    public enum AppointmentStatus {
        SCHEDULED, CONFIRMED, CANCELLED, COMPLETED, IN_PROGRESS
    }

    // 实例变量
    private String patientName;     // 患者姓名
    private String patientMobile;   // 患者手机号
    private String timeSlot;        // 预约时间段
    private HealthProfessional doctor; // 选择的医生（利用多态）

    // 🔥 新增状态字段
    private AppointmentStatus status;

    // 默认构造函数
    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "Unknown";
        this.timeSlot = "Unknown";
        this.doctor = null;
        this.status = AppointmentStatus.SCHEDULED; // 🔥 默认状态
    }

    // 带参数的构造函数
    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.doctor = doctor;
        this.status = AppointmentStatus.SCHEDULED; // 🔥 默认状态
    }

    // 🔥 新增状态管理方法
    public void confirm() {
        this.status = AppointmentStatus.CONFIRMED;
        System.out.println("Appointment confirmed for " + patientName);
    }

    public void cancel() {
        this.status = AppointmentStatus.CANCELLED;
        System.out.println("Appointment cancelled for " + patientName);
    }

    public void complete() {
        this.status = AppointmentStatus.COMPLETED;
        System.out.println("Appointment completed for " + patientName);
    }

    public boolean isActive() {
        return status == AppointmentStatus.SCHEDULED || status == AppointmentStatus.CONFIRMED;
    }

    // 修改打印方法以包含状态
    public void printAppointmentDetails() {
        System.out.println("Appointment Details:");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Time Slot: " + timeSlot);
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Status: " + status); // 🔥 显示状态
        System.out.println(); // 空行用于格式化
    }

    // Getter 和 Setter 方法
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientMobile() {
        return patientMobile;
    }

    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public HealthProfessional getDoctor() {
        return doctor;
    }

    public void setDoctor(HealthProfessional doctor) {
        this.doctor = doctor;
    }

    // 🔥 新增Getter和Setter
    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
}