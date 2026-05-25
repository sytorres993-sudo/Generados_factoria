import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class GeneradorPares<T> {
    private final Supplier<T> factory;

    public GeneradorPares(Supplier<T> factory) {
        if (factory == null) throw new NullPointerException("factory no puede ser null");
        this.factory = factory;
    }

    public List<T> generar(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        List<T> lista = new ArrayList<>(Math.max(0, n));
        for (int i = 0; i < n; i++) {
            lista.add(factory.get());
        }
        return lista;
    }
}

