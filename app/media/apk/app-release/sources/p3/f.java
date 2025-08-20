package p3;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.l0;
import com.google.firebase.firestore.FirebaseFirestore;
import e2.o;
import j3.g;
import j3.h;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import p1.r;
import u1.m1;
import x1.q0;
/* loaded from: classes.dex */
public final class f implements h {

    /* renamed from: a  reason: collision with root package name */
    public final r f2448a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f2449b;
    public final Long c;

    /* renamed from: d  reason: collision with root package name */
    public final Long f2450d;

    /* renamed from: f  reason: collision with root package name */
    public int f2452f;

    /* renamed from: g  reason: collision with root package name */
    public List f2453g;

    /* renamed from: e  reason: collision with root package name */
    public final Semaphore f2451e = new Semaphore(0);

    /* renamed from: h  reason: collision with root package name */
    public final Handler f2454h = new Handler(Looper.getMainLooper());

    public f(r rVar, FirebaseFirestore firebaseFirestore, Long l5, Long l6) {
        this.f2448a = rVar;
        this.f2449b = firebaseFirestore;
        this.c = l5;
        this.f2450d = l6;
    }

    @Override // j3.h
    public final void a(g gVar) {
        int intValue = this.f2450d.intValue();
        if (intValue >= 1) {
            m1 m1Var = new m1(intValue);
            final e eVar = new e(this, gVar);
            final FirebaseFirestore firebaseFirestore = this.f2449b;
            firebaseFirestore.getClass();
            final ThreadPoolExecutor threadPoolExecutor = q0.f3506g;
            l0 l0Var = firebaseFirestore.f643k;
            l0Var.I();
            ((f1.h) l0Var.F(new r(m1Var, 1, new o() { // from class: u1.g0
                @Override // e2.o
                public final Object apply(Object obj) {
                    FirebaseFirestore firebaseFirestore2 = FirebaseFirestore.this;
                    firebaseFirestore2.getClass();
                    return x4.x.b(threadPoolExecutor, new q1.e(firebaseFirestore2, eVar, (x1.q0) obj, 1));
                }
            }))).b(new e(this, gVar));
            return;
        }
        throw new IllegalArgumentException("Max attempts must be at least 1");
    }

    @Override // j3.h
    public final void b() {
        this.f2451e.release();
    }
}
