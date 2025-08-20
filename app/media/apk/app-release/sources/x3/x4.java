package x3;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class x4 implements u2 {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f4112b = Logger.getLogger(x4.class.getName());
    public static final Constructor c;

    /* renamed from: d  reason: collision with root package name */
    public static final Method f4113d;

    /* renamed from: e  reason: collision with root package name */
    public static final RuntimeException f4114e;

    /* renamed from: f  reason: collision with root package name */
    public static final Object[] f4115f;

    /* renamed from: a  reason: collision with root package name */
    public final Object f4116a;

    static {
        Method method;
        Constructor<?> constructor;
        Class<?> cls;
        RuntimeException runtimeException = null;
        try {
            cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
        } catch (Throwable th) {
            th = th;
            method = null;
        }
        try {
            cls.getMethod("sum", new Class[0]);
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    constructor = null;
                    break;
                }
                constructor = constructors[i5];
                if (constructor.getParameterTypes().length == 0) {
                    break;
                }
                i5++;
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
            f4112b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
            constructor = null;
            if (th == null) {
            }
            c = null;
            f4113d = null;
            runtimeException = new RuntimeException(th);
            f4114e = runtimeException;
            f4115f = new Object[]{1L};
        }
        if (th == null || constructor == null) {
            c = null;
            f4113d = null;
            runtimeException = new RuntimeException(th);
        } else {
            c = constructor;
            f4113d = method;
        }
        f4114e = runtimeException;
        f4115f = new Object[]{1L};
    }

    public x4() {
        RuntimeException runtimeException = f4114e;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.f4116a = c.newInstance(new Object[0]);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException(e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // x3.u2
    public final void a() {
        try {
            f4113d.invoke(this.f4116a, f4115f);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }
}
