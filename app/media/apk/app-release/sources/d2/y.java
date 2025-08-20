package d2;

import java.util.Locale;
import v3.y1;
import z1.j1;
import z1.w0;
/* loaded from: classes.dex */
public final class y implements d0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f998a;

    public y(b0 b0Var) {
        this.f998a = b0Var;
    }

    @Override // d2.d0
    public final void a() {
        b0 b0Var = this.f998a;
        for (j1 j1Var : b0Var.f873f.values()) {
            b0Var.f(j1Var);
        }
    }

    @Override // d2.d0
    public final void b(y1 y1Var) {
        boolean z5;
        b0 b0Var = this.f998a;
        b0Var.getClass();
        boolean z6 = true;
        if (y1Var.e()) {
            z3.d.x("Watch stream was stopped gracefully while still needed.", !b0Var.g(), new Object[0]);
        }
        b0Var.f878k = null;
        boolean g5 = b0Var.g();
        w wVar = b0Var.f874g;
        if (g5) {
            if (wVar.f991a == 2) {
                wVar.b(1);
                if (wVar.f992b == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("watchStreamFailures must be 0", z5, new Object[0]);
                if (wVar.c != null) {
                    z6 = false;
                }
                z3.d.x("onlineStateTimer must be null", z6, new Object[0]);
            } else {
                int i5 = wVar.f992b + 1;
                wVar.f992b = i5;
                if (i5 >= 1) {
                    w0 w0Var = wVar.c;
                    if (w0Var != null) {
                        w0Var.g();
                        wVar.c = null;
                    }
                    wVar.a(String.format(Locale.ENGLISH, "Connection failed %d times. Most recent error: %s", 1, y1Var));
                    wVar.b(3);
                }
            }
            b0Var.i();
            return;
        }
        wVar.c(1);
    }
}
