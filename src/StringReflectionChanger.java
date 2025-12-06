import java.lang.reflect.Field;
import java.util.Scanner;
import java.nio.charset.StandardCharsets;

public class StringReflectionChanger {

    public static void changeStringViaReflection(String targetString, String newValue) {
        System.out.println("\n--- Запуск зміни через рефлексію ---");

        try {
            Field valueField = String.class.getDeclaredField("value");

            valueField.setAccessible(true);

            if (valueField.getType().equals(char[].class)) {
                System.out.println("Виявлено: char[] (стара версія Java).");
                valueField.set(targetString, newValue.toCharArray());

            } else if (valueField.getType().equals(byte[].class)) {
                System.out.println("Виявлено: byte[] (нова версія Java).");

                byte[] newValueBytes = newValue.getBytes(StandardCharsets.UTF_8);
                valueField.set(targetString, newValueBytes);


            } else {
                System.err.println("Помилка: Невідомий тип внутрішнього поля 'value'.");
                return;
            }

            System.out.println("Зміна успішна (!!!).");

        } catch (java.lang.reflect.InaccessibleObjectException e) {
            System.err.println("ПОМИЛКА ДОСТУПУ (Java 9+): " + e.getMessage());
            System.err.println("--> Спробуйте запустити з аргументом:");
            System.err.println("    java -cp src --add-opens java.base/java.lang=ALL-UNNAMED StringReflectionChanger");

        } catch (NoSuchFieldException e) {
            System.err.println("Помилка: Поле 'value' не знайдено.");
            e.printStackTrace();

        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("--- Кінець зміни через рефлексію ---\n");
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String programReplacement = ">>> ЗМІНЕНО ПРОГРАМНО <<<";

        System.out.println("=================================================");
        System.out.println("--- 1. Строковий Літерал (String Literal) ---");
        String literalString = "Оригінальний рядок-літерал";

        System.out.println("ДО зміни (літерал): " + literalString);

        changeStringViaReflection(literalString, programReplacement);

        System.out.print("ПІСЛЯ зміни (літерал): ");
        System.out.println(literalString);
        System.out.println("=================================================");


        System.out.println("\n=================================================");
        System.out.println("--- 2. Введення з Клавіатури (Keyboard Input) ---");

        System.out.print("Введіть рядок для ініціалізації: ");
        String keyboardString = scanner.nextLine();

        System.out.print("Введіть нове значення для заміни: ");
        String replacementFromKeyboard = scanner.nextLine();

        System.out.println("ДО зміни (введення): " + keyboardString);

        changeStringViaReflection(keyboardString, replacementFromKeyboard);


        System.out.print("ПІСЛЯ зміни (введення): ");
        System.out.println(keyboardString);
        System.out.println("=================================================");

        scanner.close();
    }
}









