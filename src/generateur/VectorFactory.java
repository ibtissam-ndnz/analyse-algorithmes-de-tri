package generateur;
import java.util.*;

public class VectorFactory {

    public static Vector<Integer> createIntegerVector(int size) {

        ArrayList<Integer> data = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            data.add(Integer.valueOf(i));
        }

        return new ArrayVector<>(data);
    }

    // To do !!!!!!!!! adapter avec le way de StrVector
    public static Vector<String> createStringVector(int size) {

        ArrayList<String> data = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            data.add(String.format("S%04d", i));
        }

        return new ArrayVector<>(data);
    }
}

