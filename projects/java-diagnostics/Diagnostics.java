// Standalone adaptation of the original class-origin diagnostic utility.
// Uses only standard Java APIs and accepts class names as arguments.
public class Diagnostics {
    public static void main(String[] args) {
        for (String name : args) {
            try {
                printSource(Class.forName(name, false, Diagnostics.class.getClassLoader()));
            } catch (ClassNotFoundException e) {
                System.out.println(name + " -> class not found");
            }
        }
    }

    static void printSource(Class<?> clazz) {
        try {
            java.security.CodeSource source = clazz.getProtectionDomain().getCodeSource();
            System.out.println(clazz.getName() + " -> " +
                (source == null ? "unknown" : source.getLocation()));
        } catch (Exception e) {
            System.out.println(clazz.getName() + " -> ERROR: " + e.getMessage());
        }
    }
}
