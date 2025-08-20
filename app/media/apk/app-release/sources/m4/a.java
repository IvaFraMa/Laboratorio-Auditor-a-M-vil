package m4;

import h4.i;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f2031a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        i.d(methods);
        int length = methods.length;
        int i5 = 0;
        while (true) {
            method = null;
            if (i5 >= length) {
                break;
            }
            Method method2 = methods[i5];
            if (i.b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                i.f(parameterTypes, "getParameterTypes(...)");
                if (parameterTypes.length == 1) {
                    method = parameterTypes[0];
                }
                if (i.b(method, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i5++;
        }
        f2031a = method;
        int length2 = methods.length;
        for (int i6 = 0; i6 < length2 && !i.b(methods[i6].getName(), "getSuppressed"); i6++) {
        }
    }
}
