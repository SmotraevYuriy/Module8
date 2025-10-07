package Medium1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int capacity = 10;
        Library library = new Library(capacity);
        library.addMaterial(new Books("Война и мир", "Лев Толстой"));
        library.addMaterial(new Papers("Экспресс", "Каламбур"));
        library.addMaterial(new Publications("Физика", "Учёный"));
        library.deleteMaterial("Физика");
        library.deleteMaterial("Математика");
        library.showAllMaterials();
        library.findMaterial("Война и мир");
        library.findMaterial("Неизвестная книга");
    }
}
