public class ReportDirector {

    public void createReport(IReportBuilder builder) {

        builder.setHeader("Заголовок отчета");
        builder.setContent("Основное содержимое");
        builder.addSection("Раздел 1", "Данные 1");
        builder.addSection("Раздел 2", "Данные 2");
        builder.setFooter("Конец отчета");
    }
}
