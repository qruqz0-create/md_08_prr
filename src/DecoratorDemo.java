interface IReport {
    String generate();
}

class SalesReport implements IReport {
    public String generate() {
        return "Sales report: Order1 - 100$, Order2 - 200$";
    }
}

abstract class ReportDecorator implements IReport {
    protected IReport report;

    public ReportDecorator(IReport report) {
        this.report = report;
    }

    public String generate() {
        return report.generate();
    }
}

class DateFilterDecorator extends ReportDecorator {

    public DateFilterDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\nFilter: by date";
    }
}

class SortingDecorator extends ReportDecorator {

    public SortingDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\nSorted by amount";
    }
}

class CsvExportDecorator extends ReportDecorator {

    public CsvExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\nExported to CSV";
    }
}

public class DecoratorDemo {

    public static void main(String[] args) {

        IReport report = new SalesReport();

        report = new DateFilterDecorator(report);
        report = new SortingDecorator(report);
        report = new CsvExportDecorator(report);

        System.out.println(report.generate());
    }
}