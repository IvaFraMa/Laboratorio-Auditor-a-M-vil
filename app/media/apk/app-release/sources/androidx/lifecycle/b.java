package androidx.lifecycle;

import java.lang.reflect.Method;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f251a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f252b;

    public b(int i5, Method method) {
        this.f251a = i5;
        this.f252b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return this.f251a == bVar.f251a && this.f252b.getName().equals(bVar.f252b.getName());
        }
        return false;
    }

    public final int hashCode() {
        return this.f252b.getName().hashCode() + (this.f251a * 31);
    }
}
