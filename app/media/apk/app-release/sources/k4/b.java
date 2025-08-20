package k4;

import i4.j;
/* loaded from: classes.dex */
public final class b implements i4.e {
    public static final b c = new Object();

    @Override // i4.e
    public final j f() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // i4.e
    public final void j(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
