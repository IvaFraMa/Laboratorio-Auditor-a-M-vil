package y1;

import q.c0;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final e f4261a;

    /* renamed from: b  reason: collision with root package name */
    public final b f4262b;
    public final b c;

    /* JADX WARN: Type inference failed for: r0v0, types: [y1.e, java.lang.Object] */
    public c() {
        ?? obj = new Object();
        obj.f4265b = 0;
        obj.f4264a = new byte[1024];
        this.f4261a = obj;
        this.f4262b = new b(this, 0);
        this.c = new b(this, 1);
    }

    public final b a(int i5) {
        return c0.b(i5, 2) ? this.c : this.f4262b;
    }
}
