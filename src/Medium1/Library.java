package Medium1;

public class Library {
    private Materials[] materials;

    public Library(int capacity) {
        this.materials = new Materials[capacity];
    }

    public void addMaterial(Materials material) {
        int a = 0;
        for (int i = 0; i < materials.length; i++) {
            if (materials[i] == null) {
                materials[i] = material;
                System.out.println(material);
                System.out.println("Материал добавлен");
                a++;
                break;
            }
        }
        if (a == 0) {
            System.out.println("Массив заполнен");
        }
    }

    public void deleteMaterial(String name) {
        int a = 0;
        for (int i = 0; i < materials.length; i++) {
            if (materials[i] != null) {
                if (materials[i].getName().equals(name)) {
                    materials[i] = null;
                    System.out.println("Книга удалена");
                    a++;
                }
            }
        }
        if (a == 0) {
            System.out.println("Книги не найдено");
        }
    }

    public void showAllMaterials() {
        System.out.println("Все материалы:");
        for (int i = 0; i < materials.length; i++) {
            if (materials[i] != null) {
                System.out.println(materials[i]);
            }
        }
    }

    public void findMaterial(String name) {
        int a = 0;
        for (int i = 0; i < materials.length; i++) {
            if (materials[i] != null) {
                if (materials[i].getName().equals(name)) {
                    System.out.println("Книга найдена: " + materials[i]);
                    a++;
                }
            }
        }
        if (a == 0) {
            System.out.println("Книга не найдена");
        }
    }

}
