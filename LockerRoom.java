public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the number of lockers must be 1 or more");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    private Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student) {
        if (findByName(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree() && lockers[i].getSize() >= student.getBagSize()) {
                if (best == null || lockers[i].getSize() < best.getSize()) {
                    best = lockers[i];
                }
            }
        }

        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker find(String name) {
        Locker locker = findByName(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker;
    }

    public Locker take(String name) {
        Locker locker = find(name);
        locker.take();
        return locker;
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            text += "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                text += "free\n";
            } else {
                text += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l\n";
            }
        }
        return text;
    }

    public String getReport() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;
        int empty = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            text += "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                text += "free\n";
                freeVolume += l.getSize();
            } else {
                text += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize()
                        + " l, empty " + l.getEmptySpace() + " l\n";
                occupied++;
                occupiedVolume += l.getSize();
                bags += l.getOwner().getBagSize();
                empty += l.getEmptySpace();
            }
        }

        text += "Occupied lockers: " + occupied + " of " + count + "\n";
        text += "Free volume: " + freeVolume + " l\n";
        text += "Occupied volume: " + occupiedVolume + " l (bags " + bags + " l, empty " + empty + " l)\n";
        return text;
    }
}