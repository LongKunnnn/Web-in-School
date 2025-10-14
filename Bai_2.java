interface EmailSender {
    void sendEmail();
}

interface Programmer {
    void code();
}

interface Salesperson {
    void sell();
}

class OfficeEmployee implements EmailSender {
    private String name;

    public OfficeEmployee(String name) {
        this.name = name;
    }

    @Override
    public void sendEmail() {
        System.out.println(name + " đang gửi email cho khách hàng...");
    }
}

class TechnicalEmployee implements EmailSender, Programmer {
    private String name;

    public TechnicalEmployee(String name) {
        this.name = name;
    }

    @Override
    public void sendEmail() {
        System.out.println(name + " đang gửi email báo cáo tiến độ dự án...");
    }

    @Override
    public void code() {
        System.out.println(name + " đang lập trình module mới cho hệ thống...");
    }
}

class SalesEmployee implements EmailSender, Salesperson {
    private String name;

    public SalesEmployee(String name) {
        this.name = name;
    }

    @Override
    public void sendEmail() {
        System.out.println(name + " đang gửi email chào hàng cho khách...");
    }

    @Override
    public void sell() {
        System.out.println(name + " đang thực hiện bán hàng cho khách...");
    }
}

public class Bai_2 {
    public static void main(String[] args) {
        OfficeEmployee officeEmp = new OfficeEmployee("Nguyễn Văn A");
        TechnicalEmployee techEmp = new TechnicalEmployee("Trần Thị B");
        SalesEmployee salesEmp = new SalesEmployee("Lê Văn C");

        System.out.println("=== Chức năng của Nhân viên Văn phòng ===");
        officeEmp.sendEmail();

        System.out.println("\n=== Chức năng của Nhân viên Kỹ thuật ===");
        techEmp.code();
        techEmp.sendEmail();

        System.out.println("\n=== Chức năng của Nhân viên Bán hàng ===");
        salesEmp.sell();
        salesEmp.sendEmail();
    }
}
