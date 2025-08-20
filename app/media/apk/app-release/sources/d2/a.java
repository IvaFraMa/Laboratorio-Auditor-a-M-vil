package d2;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f865d;

    public /* synthetic */ a(c cVar, int i5) {
        this.c = i5;
        this.f865d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i5 = this.c;
        c cVar = this.f865d;
        switch (i5) {
            case 0:
                c0 c0Var = cVar.f892i;
                if (c0Var == c0.f901h) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("State should still be backoff but was %s", z5, c0Var);
                cVar.f892i = c0.c;
                cVar.g();
                z3.d.x("Stream should have started", cVar.d(), new Object[0]);
                return;
            default:
                if (cVar.c()) {
                    cVar.f892i = c0.f899f;
                    return;
                }
                return;
        }
    }
}
