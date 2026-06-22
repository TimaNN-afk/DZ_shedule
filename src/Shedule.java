public class Shedule {
    private WeekDay[] dayList = new WeekDay[7];

    public Shedule() {
        WeekDay.DAYS[] weekDayList = WeekDay.DAYS.values();
        for (int i = 0; i < weekDayList.length; i++) {
            dayList[i] = new WeekDay(weekDayList[i]);
        }
    }

    public void add(int dayNumber, int slot, String title) {
        if (dayNumber < 1 || dayNumber > 6) {
            System.out.println("Некорректный день недели!");
            return;
        }
        dayList[dayNumber].add(slot, title);
    }

    public void printDay(int dayNumber) {
        if (dayNumber < 1 || dayNumber > 6) {
            System.out.println("Некорректный день недели!");
            return;
        }
        dayList[dayNumber].print();
    }

    public void remove(int dayNumber, int slot) {
        if (dayNumber < 1 || dayNumber > 6) {
            System.out.println("Некорректный день недели!");
            return;
        }
        dayList[dayNumber].remove(slot);
    }

    public void printAll() {
        for (int i = 1; i < dayList.length; i++) {
            dayList[i].print();
        }
    }

    public void findTitle(String title) {
        boolean found = false;
        for (int day = 1; day < dayList.length; day++) {
            int slot = dayList[day].findSlotByTitle(title);
            if (slot != -1) {
                System.out.println("День: " + dayList[day].getName() + ", слот: " + slot);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Предмет не найден в расписании.");
        }
    }
}