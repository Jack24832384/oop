/**
 * 外科医生类
 * 继承自 HealthProfessional
 */
public class Surgeon extends HealthProfessional {
    // 额外实例变量：区分外科医生和其他健康专业人员
    private String specialty; // 专业领域（如：心脏外科、神经外科等）

    // 默认构造函数
    public Surgeon() {
        super(); // 调用父类默认构造函数
        this.specialty = "General Surgery";
    }

    // 带参数的构造函数
    public Surgeon(int id, String name, String department, String specialty) {
        super(id, name, department); // 调用父类构造函数
        this.specialty = specialty;
    }

    // 🔥 实现抽象方法
    @Override
    public String getRoleDescription() {
        return "Surgeon specializing in " + specialty;
    }

    // 🔥 实现抽象方法
    @Override
    public void performDuty() {
        System.out.println(getName() + " is performing " + specialty + " surgery");
    }

    // 打印健康专业人员详细信息（包括类型）
    public void printHealthProfessionalDetails() {
        System.out.println("Health Professional Type: Surgeon");
        System.out.println("The health professional details are:");
        super.printDetails(); // 调用父类的打印方法
        System.out.println("Specialty: " + specialty);
        System.out.println("Role Description: " + getRoleDescription()); // 🔥 新增角色描述
        System.out.println(); // 空行用于格式化
    }

    // Getter 和 Setter
    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
}