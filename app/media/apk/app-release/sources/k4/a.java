package k4;

import h4.i;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import x3.k;
/* loaded from: classes.dex */
public abstract class a implements i4.e, d, Serializable {
    public final i4.e c;

    public a(i4.e eVar) {
        this.c = eVar;
    }

    public i4.e b(Object obj, i4.e eVar) {
        i.g(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final StackTraceElement c() {
        int i5;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Integer num;
        int i6;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null) {
            return null;
        }
        int v5 = eVar.v();
        if (v5 <= 1) {
            int i7 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj4 = declaredField.get(this);
                if (obj4 instanceof Integer) {
                    num = (Integer) obj4;
                } else {
                    num = null;
                }
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = 0;
                }
                i5 = i6 - 1;
            } catch (Exception unused) {
                i5 = -1;
            }
            if (i5 >= 0) {
                i7 = eVar.l()[i5];
            }
            k kVar = f.f1881b;
            k kVar2 = f.f1880a;
            if (kVar == null) {
                try {
                    k kVar3 = new k(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                    f.f1881b = kVar3;
                    kVar = kVar3;
                } catch (Exception unused2) {
                    f.f1881b = kVar2;
                    kVar = kVar2;
                }
            }
            if (kVar != kVar2) {
                Method method = (Method) kVar.c;
                if (method != null) {
                    obj = method.invoke(getClass(), new Object[0]);
                } else {
                    obj = null;
                }
                if (obj != null) {
                    Method method2 = (Method) kVar.f3809d;
                    if (method2 != null) {
                        obj2 = method2.invoke(obj, new Object[0]);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        Method method3 = (Method) kVar.f3810e;
                        if (method3 != null) {
                            obj3 = method3.invoke(obj2, new Object[0]);
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof String) {
                            str2 = obj3;
                        }
                    }
                }
            }
            if (str2 == null) {
                str = eVar.c();
            } else {
                str = str2 + '/' + eVar.c();
            }
            return new StackTraceElement(str, eVar.m(), eVar.f(), i7);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v5 + ". Please update the Kotlin standard library.").toString());
    }

    @Override // k4.d
    public final d e() {
        i4.e eVar = this.c;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public abstract Object i(Object obj);

    @Override // i4.e
    public final void j(Object obj) {
        i4.e eVar = this;
        while (true) {
            a aVar = (a) eVar;
            i4.e eVar2 = aVar.c;
            i.d(eVar2);
            try {
                obj = aVar.i(obj);
                if (obj == j4.a.c) {
                    return;
                }
            } catch (Throwable th) {
                obj = t0.a.t(th);
            }
            aVar.k();
            if (!(eVar2 instanceof a)) {
                eVar2.j(obj);
                return;
            }
            eVar = eVar2;
        }
    }

    public abstract void k();

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object c = c();
        if (c == null) {
            c = getClass().getName();
        }
        sb.append(c);
        return sb.toString();
    }
}
