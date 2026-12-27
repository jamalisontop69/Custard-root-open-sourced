package F1;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final w a;

    static {
        w wVar = null;
        try {
            wVar = (w) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (wVar == null) {
            wVar = new w();
        }
        a = wVar;
    }

    public static e a(Class cls) {
        a.getClass();
        return new e(cls);
    }
}
