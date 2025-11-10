/**
 * 全科医生类
 * 继承自 HealthProfessional
 */
public class GeneralPractitioner extends HealthProfessional {
    // 额外实例变量：区分全科医生和其他健康专业人员
    private boolean canPrescribeMedication; // 是否能开处方药

    // 默认构造函数
    public GeneralPractitioner() {
        super(); // 调用父类默认构造函数
        this.canPrescribeMedication = true; // 全科医生默认可以开药
    }

    // 带参数的构造函数
    public GeneralPractitioner(int id, String name, String department, boolean canPrescribeMedication) {
        super(id, name, department); // 调用父类构造函数
        this.canPrescribeMedication = canPrescribeMedication;
    }

    // 🔥 实现抽象方法
    @Override
    public String getRoleDescription() {
        return "General Practitioner providing primary healthcare services";
    }

    // 🔥 实现抽象方法
    @Override
    public void performDuty() {
        System.out.println(getName() + " is conducting a general health checkup");
    }

    // 打印健康专业人员详细信息（包括类型）
    public void printHealthProfessionalDetails() {
        System.out.println("Health Professional Type: General Practitioner");
        System.out.println("The health professional details are:");
        super.printDetails(); // 调用父类的打印方法
        System.out.println("Can Prescribe Medication: " + (canPrescribeMedication ? "Yes" : "No"));
        System.out.println("Role Description: " + getRoleDescription()); // 🔥 新增角色描述
        System.out.println(); // 空行用于格式化
    }

    // Getter 和 Setter
    public boolean canPrescribeMedication() {
        return canPrescribeMedication;
    }

    public void setCanPrescribeMedication(boolean canPrescribeMedication) {
        this.canPrescribeMedication = canPrescribeMedication;
    }
}