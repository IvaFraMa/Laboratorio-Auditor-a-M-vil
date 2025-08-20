package p3;

import com.google.firebase.firestore.FirebaseFirestore;
import f1.j;
import g0.i;
import j3.g;
import j3.h;
import java.io.ByteArrayInputStream;
import p1.r;
import u1.t0;
/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: a  reason: collision with root package name */
    public g f2438a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f2439b;
    public final byte[] c;

    public b(FirebaseFirestore firebaseFirestore, byte[] bArr) {
        this.f2439b = firebaseFirestore;
        this.c = bArr;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [u1.s0, java.lang.Object] */
    @Override // j3.h
    public final void a(g gVar) {
        this.f2438a = gVar;
        FirebaseFirestore firebaseFirestore = this.f2439b;
        byte[] bArr = this.c;
        firebaseFirestore.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        t0 t0Var = new t0();
        firebaseFirestore.f643k.S(new i(byteArrayInputStream, t0Var));
        p1.a aVar = new p1.a(12, gVar);
        ?? obj = new Object();
        obj.f3086a = j.f1235a;
        obj.f3087b = aVar;
        synchronized (t0Var.f3090a) {
            t0Var.f3093e.add(obj);
        }
        t0Var.n(new r(this, 11, gVar));
    }

    @Override // j3.h
    public final void b() {
        this.f2438a.a();
    }
}
