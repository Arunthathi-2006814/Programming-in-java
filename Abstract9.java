abstract class File {

    String fileName;
    private double storageSize;

    final double MAX_SIZE = 1000;

    File(String fileName, double storageSize) {
        this.fileName = fileName;
        this.storageSize = storageSize;
    }

    public double getStorageSize() {
        return storageSize;
    }

   
    final void validateFile() {

        if (storageSize <= MAX_SIZE && storageSize > 0) {
            System.out.println(fileName + " is valid.");
        } else {
            System.out.println(fileName + " is invalid.");
        }
    }

    
    abstract double calculateCost();

    void display() {
        System.out.println("File Name: " + fileName);
        System.out.println("Storage Size: " + storageSize + " MB");
        System.out.println("Storage Cost: Rs." + calculateCost());
    }
}


class ImageFile extends File {

    ImageFile(String name, double size) {
        super(name, size);
    }

    double calculateCost() {
        return getStorageSize() * 0.5;
    }
}


class VideoFile extends File {

    VideoFile(String name, double size) {
        super(name, size);
    }

    double calculateCost() {
        return getStorageSize() * 2.0;
    }
}


class DocumentFile extends File {

    DocumentFile(String name, double size) {
        super(name, size);
    }

    double calculateCost() {
        return getStorageSize() * 0.2;
    }
}


public class Abstract9 {

    public static void main(String[] args) {

        ImageFile image = new ImageFile("Photo.jpg", 100);

        VideoFile video = new VideoFile("Movie.mp4", 500);

        DocumentFile document = new DocumentFile("Report.pdf", 50);

        System.out.println("----- IMAGE FILE -----");
        image.validateFile();
        image.display();

        System.out.println("\n----- VIDEO FILE -----");
        video.validateFile();
        video.display();

        System.out.println("\n----- DOCUMENT FILE -----");
        document.validateFile();
        document.display();
    }
}
