import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedResource {
    private int data = 0;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    // Reader method
    public void read(String readerName) {
        lock.readLock().lock();
        try {
            System.out.println(readerName + " is reading: " + data);
            Thread.sleep(100); // Simulate read time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(readerName + " finished reading.");
            lock.readLock().unlock();
        }
    }

    // Writer method
    public void write(String writerName, int newData) {
        lock.writeLock().lock();
        try {
            System.out.println(writerName + " is writing: " + newData);
            data = newData;
            Thread.sleep(200); // Simulate write time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(writerName + " finished writing.");
            lock.writeLock().unlock();
        }
    }
}

class Reader implements Runnable {
    private final SharedResource resource;
    private final String name;

    public Reader(SharedResource resource, String name) {
        this.resource = resource;
        this.name = name;
    }

    @Override
    public void run() {
        resource.read(name);
    }
}

class Writer implements Runnable {
    private final SharedResource resource;
    private final String name;
    private final int newData;

    public Writer(SharedResource resource, String name, int newData) {
        this.resource = resource;
        this.name = name;
        this.newData = newData;
    }

    @Override
    public void run() {
        resource.write(name, newData);
    }
}

public class ReaderWriterDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        // Create multiple readers and writers
        Thread r1 = new Thread(new Reader(resource, "Reader1"));
        Thread r2 = new Thread(new Reader(resource, "Reader2"));
        Thread w1 = new Thread(new Writer(resource, "Writer1", 42));
        Thread r3 = new Thread(new Reader(resource, "Reader3"));
        Thread w2 = new Thread(new Writer(resource, "Writer2", 99));

        // Start threads
        r1.start();
        r2.start();
        w1.start();
        r3.start();
        w2.start();
    }
}