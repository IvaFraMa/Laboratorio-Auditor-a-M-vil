package c5;
/* loaded from: classes.dex */
public final class g extends RuntimeException {
    public final transient i4.j c;

    public g(i4.j jVar) {
        this.c = jVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.c.toString();
    }
}
