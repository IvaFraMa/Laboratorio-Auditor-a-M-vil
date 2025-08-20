package a3;

import android.content.Context;
import android.view.KeyEvent;
import s3.t1;
import s3.y1;
/* loaded from: classes.dex */
public final class e0 {
    public static y1 c;

    /* renamed from: a  reason: collision with root package name */
    public boolean f90a = false;

    /* renamed from: b  reason: collision with root package name */
    public final Object f91b;

    public e0(Context context, j3.f fVar) {
        this.f91b = context;
        new q.w(fVar, "dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.initializeWithPreferredRenderer", s3.c0.f2655d, null).i(new p1.a(14, this));
    }

    public final void a(boolean z5) {
        if (!this.f90a) {
            this.f90a = true;
            Object obj = this.f91b;
            ((n0.j) obj).c--;
            n0.j jVar = (n0.j) obj;
            jVar.f2074b = z5 | jVar.f2074b;
            if (((n0.j) obj).c == 0 && !((n0.j) obj).f2074b) {
                ((androidx.lifecycle.l0) ((n0.j) obj).f2073a).R((KeyEvent) ((n0.j) obj).f2075d);
                return;
            }
            return;
        }
        throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
    }

    public final void b(int i5) {
        t1 t1Var;
        this.f90a = true;
        y1 y1Var = c;
        if (y1Var != null) {
            if (i5 == 0) {
                throw null;
            }
            int i6 = i5 - 1;
            if (i6 == 0) {
                t1Var = t1.f2862d;
            } else if (i6 != 1) {
                y1Var.a(new s3.w("Unknown renderer type", "Initialized with unknown renderer type", o3.e0.i(i5)));
                c = null;
            } else {
                t1Var = t1.f2863e;
            }
            y1Var.b(t1Var);
            c = null;
        }
    }

    public e0(n0.j jVar) {
        this.f91b = jVar;
    }
}
