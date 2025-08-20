package v3;

import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicLong f3230d = new AtomicLong();

    /* renamed from: a  reason: collision with root package name */
    public final String f3231a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3232b;
    public final long c;

    public n0(String str, String str2, long j5) {
        m2.d0.j(str, "typeName");
        m2.d0.d("empty type", !str.isEmpty());
        this.f3231a = str;
        this.f3232b = str2;
        this.c = j5;
    }

    public static n0 a(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new n0(simpleName, str, f3230d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3231a + "<" + this.c + ">");
        String str = this.f3232b;
        if (str != null) {
            sb.append(": (");
            sb.append(str);
            sb.append(')');
        }
        return sb.toString();
    }
}
