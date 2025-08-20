package d2;

import z1.w0;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: b  reason: collision with root package name */
    public int f992b;
    public w0 c;

    /* renamed from: e  reason: collision with root package name */
    public final e2.g f994e;

    /* renamed from: f  reason: collision with root package name */
    public final p1.a f995f;

    /* renamed from: a  reason: collision with root package name */
    public int f991a = 1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f993d = true;

    public w(e2.g gVar, p1.a aVar) {
        this.f994e = gVar;
        this.f995f = aVar;
    }

    public final void a(String str) {
        String format = String.format("Could not reach Cloud Firestore backend. %s\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.", str);
        Object[] objArr = new Object[1];
        if (!this.f993d) {
            objArr[0] = format;
            z3.d.m("OnlineStateTracker", "%s", objArr);
            return;
        }
        objArr[0] = format;
        z3.d.W("OnlineStateTracker", "%s", objArr);
        this.f993d = false;
    }

    public final void b(int i5) {
        if (i5 != this.f991a) {
            this.f991a = i5;
            ((a0) this.f995f.f2380b).a(i5);
        }
    }

    public final void c(int i5) {
        w0 w0Var = this.c;
        if (w0Var != null) {
            w0Var.g();
            this.c = null;
        }
        this.f992b = 0;
        if (i5 == 2) {
            this.f993d = false;
        }
        b(i5);
    }
}
