package x4;
/* loaded from: classes.dex */
public final class e0 implements m0 {
    public final boolean c;

    public e0(boolean z5) {
        this.c = z5;
    }

    @Override // x4.m0
    public final boolean b() {
        return this.c;
    }

    @Override // x4.m0
    public final a1 f() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.c ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
