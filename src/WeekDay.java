public class WeekDay {
    private String name;
    private String[] slotList = new String[7];

    public enum DAYS {
        SUNDAY ("Воскресение"),
        MONDAY ("Понедельник"),
        TUESDAY ("Вторник"),
        WEDNESDAY ("Среда"),
        THURSDAY ("Четверг"),
        FRIDAY ("Пятница"),
        SATURDAY("Суббота");

        public String title;

        DAYS(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }
    }

    public WeekDay(DAYS day) {
        this.name = day.getTitle();
    }

    public String getName() {
        return name;
    }

    public void add(int slotNumber, String title) {
        if (slotNumber < 0 || slotNumber >= slotList.length) {
            System.out.println("Некорректный номер слота!");
            return;
        }
        slotList[slotNumber] = title;
    }

    public void remove(int slotNumber) {
        if (slotNumber < 0 || slotNumber >= slotList.length) {
            System.out.println("Некорректный номер слота!");
            return;
        }
        if (slotList[slotNumber] == null) {
            System.out.println("Слот уже пуст!");
        } else {
            slotList[slotNumber] = null;
            System.out.println("Предмет удалён.");
        }
    }

    public void print() {
        System.out.println(name);
        boolean hasSubjects = false;
        for (int i = 0; i < slotList.length; i++) {
            if (slotList[i] != null) {
                System.out.print(i + ") ");
                System.out.println(slotList[i]);
                hasSubjects = true;
            }
        }
        if (!hasSubjects) {
            System.out.println("В этот день занятий нет.");
        }
    }

    public int findSlotByTitle(String title) {
        for (int i = 0; i < slotList.length; i++) {
            if (title.equals(slotList[i])) {
                return i;
            }
        }
        return -1;
    }
}