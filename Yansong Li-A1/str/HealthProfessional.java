/**
 * 健康专业人员基类
 * 包含所有健康专业人员的共同属性
 */
public abstract class HealthProfessional {
    // 实例变量
    private int id;          // ID（仅数字）
    private String name;     // 姓名
    private String department; // 部门/科室 - 描述基本信息

    // 默认构造函数
    public HealthProfessional() {
        this.id = 0;
        this.name = "Unknown";
        this.department = "General";
    }

    // 带参数的构造函数
    public HealthProfessional(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // 🔥 新增抽象方法 - 子类必须实现
    public abstract String getRoleDescription();

    // 🔥 新增抽象方法 - 子类必须实现
    public abstract void performDuty();

    // 打印所有实例变量的方法
    public void printDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    // Getter 和 Setter 方法
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}