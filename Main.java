import java.lang.reflect.Field;
import java.util.List;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        SampleEnum sampleEnum = SampleEnum.TUESDAY;

        System.out.println(sampleEnum.getDescription());

        System.out.println(sampleEnum.ordinal());

        System.out.println("MONDAY" == sampleEnum.name());

        Class clazz = Class.forName("SampleEnum");
        List<Field> fields = List.of(clazz.getDeclaredFields());
        System.out.println(fields);

        String canonicalName = Class.forName("SampleEnum").getCanonicalName();
        System.out.println(canonicalName);
    }
}
