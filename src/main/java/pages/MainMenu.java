package pages;

public enum MainMenu {
    KITZBAOT("קצבאות והטבות"),
    DMEI_BITUAH("דמי ביטוח"),
    SERVICE("שירות אישי"),
    EMPLOYERS("מעסיקים"),
    RIGHTS("מיצוי זכויות");

    private final String title;

    MainMenu(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
