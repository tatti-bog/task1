public class Main {
    static void gen(String p, String r) { //функия которая генирирует перстановку как строку
        if (r.isEmpty()) {
            System.out.println(p);
        }
        else {
            for (int i = 0; i < r.length(); i++) {
                gen(p + r.charAt(i), r.substring(0, i) + r.substring(i + 1));
                // первый аргумент р и элемент из изначальной пеерстановки
                // второй аргумет изначальная перестановка без элемета с индексом i
            }
        }
    }
    public static void main(String[] args) {
        gen("", "1234");

    }
}