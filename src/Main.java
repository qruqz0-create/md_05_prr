public class Main {

    public static void main(String[] args) {

        // создаём стиль
        ReportStyle style = new ReportStyle("White", "Black", 12);

        // создаём билдер
        IReportBuilder builder = new TextReportBuilder();

        // директор
        ReportDirector director = new ReportDirector();
        director.createReport(builder);

        // получаем отчёт
        Report report = builder.getReport();

        // выводим
        report.show();
    }
}