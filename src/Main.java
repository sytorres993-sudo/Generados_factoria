public class Main {
    public static void main(String[] args) {
        GeneradorPares<StringBuilder> gen = new GeneradorPares<>(() -> new StringBuilder());

        int n = 3;
        var lista = gen.generar(n);

        // Modificar cada StringBuilder para comprobar que son instancias distintas
        for (int i = 0; i < lista.size(); i++) {
            StringBuilder sb = lista.get(i);
            sb.append("Elemento-").append(i);
        }

        // Mostrar contenido y referencias para verificar instancias separadas
        for (int i = 0; i < lista.size(); i++) {
            StringBuilder sb = lista.get(i);
            System.out.println("index=" + i + ", toString='" + sb.toString() + "', identityHashCode=" + System.identityHashCode(sb));
        }
    }
}

