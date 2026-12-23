public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("there is no student");
        }
        if (!isFree()) {
            throw new IllegalArgumentException("locker " + number + " is not free");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag does not fit locker " + number);
        }
        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already free");
        }
        owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return 0;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}