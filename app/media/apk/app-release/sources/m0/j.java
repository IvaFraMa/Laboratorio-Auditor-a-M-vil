package m0;
/* loaded from: classes.dex */
public final class j extends UnsupportedOperationException {
    public final l0.c c;

    public j(l0.c cVar) {
        this.c = cVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.c));
    }
}
