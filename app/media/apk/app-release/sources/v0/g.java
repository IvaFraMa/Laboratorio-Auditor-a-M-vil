package v0;

import android.util.Log;
import e2.q;
import java.lang.reflect.Method;
import z1.g0;
import z1.h0;
import z1.i1;
import z1.l0;
import z1.m0;
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static ClassLoader f3130a;

    /* renamed from: b  reason: collision with root package name */
    public static Thread f3131b;
    public static final /* synthetic */ int c = 0;

    public static boolean b(Method method, q4.d dVar) {
        Class a6 = dVar.a();
        h4.i.e(a6, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(a6);
    }

    public static int c(int i5, int i6) {
        if (i6 >= 0) {
            int i7 = i5 + (i5 >> 1) + 1;
            if (i7 < i6) {
                i7 = Integer.highestOneBit(i6 - 1) << 1;
            }
            if (i7 < 0) {
                return Integer.MAX_VALUE;
            }
            return i7;
        }
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }

    public static final boolean r(String str, p4.a aVar) {
        String str2;
        try {
            boolean booleanValue = ((Boolean) aVar.a()).booleanValue();
            if (!booleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            str2 = "ClassNotFound: ";
            Log.e("ReflectionGuard", str2.concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            str2 = "NoSuchMethod: ";
            Log.e("ReflectionGuard", str2.concat(str));
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
        if (r1 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.ClassLoader s() {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.g.s():java.lang.ClassLoader");
    }

    public abstract void a(t0.a aVar);

    public abstract z1.a d();

    public abstract z1.b e(v1.f fVar);

    public abstract z1.e f();

    public abstract z1.h g(v1.f fVar);

    public abstract g0 h(v1.f fVar, z1.h hVar);

    public abstract h0 i();

    public abstract l0 j();

    public abstract m0 k();

    public abstract i1 l();

    public abstract boolean m();

    public abstract Object n(String str, q qVar);

    public abstract void o(String str, Runnable runnable);

    public abstract void p();

    public abstract void q();
}
