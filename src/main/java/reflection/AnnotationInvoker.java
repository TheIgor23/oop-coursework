package reflection;

import java.lang.reflect.Method;
import java.util.function.Consumer;

public class AnnotationInvoker {
    Consumer<String> out;
    Worker worker;
    Class<?> clazz;
    Method[] methods;

    public AnnotationInvoker(Consumer<String> out) {
        this.out = out;
        this.worker = new Worker(out);
        this.clazz = worker.getClass();
        this.methods = clazz.getDeclaredMethods();
    }

    public void Run() {
        for (Method method : methods) {
            Repeat annotation = method.getAnnotation(Repeat.class);

            if (annotation == null) {
                continue;
            }

            method.setAccessible(true);

            int count = annotation.count();

            Class<?>[] argsTypes = method.getParameterTypes();

            Object[] argsVal;
            ArgGenerator argGenerator = new ArgGenerator();

            try {
                argsVal =  argGenerator.getArgs(argsTypes);
                out.accept("\nMethod call: " + method.getName());
                for (int i = 0; i < count; i++) {
                    method.invoke(worker, argsVal);
                }
            } catch (ReflectiveOperationException e) {
                out.accept("Error while calling" + " - " + e.getMessage());
            }
        }
    }
}
