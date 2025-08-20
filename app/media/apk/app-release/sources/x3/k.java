package x3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public final class k implements t0 {
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3809d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3810e;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3) {
        this.c = obj;
        this.f3809d = obj2;
        this.f3810e = obj3;
    }

    public static Method e(Class cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return e(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    @Override // x3.t0
    public final void a(int i5) {
        ((x3) this.c).a(new o0.h0(this, new n0.o(i5, 2, this)));
    }

    @Override // x3.t0
    public final void b(t4 t4Var) {
        ((x3) this.c).a(new i(this, new y1(this, 1, t4Var), new g((y3.s) t4Var)));
    }

    public final Method c(Class cls) {
        Class cls2;
        String str = (String) this.f3809d;
        if (str != null) {
            Method e6 = e(cls, str, (Class[]) this.f3810e);
            if (e6 == null || (cls2 = (Class) this.c) == null || cls2.isAssignableFrom(e6.getReturnType())) {
                return e6;
            }
            return null;
        }
        return null;
    }

    @Override // x3.t0
    public final void close() {
        ((z3) this.f3810e).f4167u = true;
        ((x3) this.c).a(new o0.h0(this, new h(this, 1)));
    }

    @Override // x3.t0
    public final void d(int i5) {
        ((z3) this.f3810e).f4151d = i5;
    }

    public final Object f(Object obj, Object... objArr) {
        Method c = c(obj.getClass());
        if (c == null) {
            throw new AssertionError("Method " + ((String) this.f3809d) + " not supported for object " + obj);
        }
        try {
            return c.invoke(obj, objArr);
        } catch (IllegalAccessException e6) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + c);
            assertionError.initCause(e6);
            throw assertionError;
        }
    }

    public final void g(Object obj, Object... objArr) {
        try {
            Method c = c(obj.getClass());
            if (c != null) {
                try {
                    c.invoke(obj, objArr);
                } catch (IllegalAccessException unused) {
                }
            }
        } catch (InvocationTargetException e6) {
            Throwable targetException = e6.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object h(Object obj, Object... objArr) {
        try {
            return f(obj, objArr);
        } catch (InvocationTargetException e6) {
            Throwable targetException = e6.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    @Override // x3.t0
    public final void p(v3.o oVar) {
        ((z3) this.f3810e).p(oVar);
    }

    @Override // x3.t0
    public final void q() {
        ((x3) this.c).a(new o0.h0(this, new h(this, 0)));
    }

    public k(x xVar, v3.n1 n1Var, v3.e eVar) {
        this.f3810e = xVar;
        this.c = n1Var;
        this.f3809d = eVar;
    }

    public k(w1 w1Var, w1 w1Var2, z3 z3Var) {
        e6 e6Var = new e6(w1Var);
        this.c = e6Var;
        m mVar = new m(e6Var, w1Var2);
        this.f3809d = mVar;
        z3Var.c = mVar;
        this.f3810e = z3Var;
    }
}
