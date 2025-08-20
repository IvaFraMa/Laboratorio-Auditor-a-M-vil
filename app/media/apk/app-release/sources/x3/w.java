package x3;

import java.io.InputStream;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class w implements h6 {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public Object f4082d;

    public w() {
        this.c = 3;
        this.f4082d = new ArrayList();
    }

    public static void a(w wVar, int i5) {
        int i6;
        u1 u1Var = (u1) wVar.f4082d;
        int i7 = u1Var.f4055h - u1Var.f4054g;
        if (i7 > 0) {
            int min = Math.min(i7, i5);
            u1 u1Var2 = (u1) wVar.f4082d;
            u1Var2.f4051d.update(u1Var2.f4053f, u1Var2.f4054g, min);
            ((u1) wVar.f4082d).f4054g += min;
            i6 = i5 - min;
        } else {
            i6 = i5;
        }
        if (i6 > 0) {
            byte[] bArr = new byte[512];
            int i8 = 0;
            while (i8 < i6) {
                int min2 = Math.min(i6 - i8, 512);
                ((u1) wVar.f4082d).c.L(bArr, 0, min2);
                ((u1) wVar.f4082d).f4051d.update(bArr, 0, min2);
                i8 += min2;
            }
        }
        ((u1) wVar.f4082d).f4062o += i5;
    }

    public final void b(Object obj) {
        ((ArrayList) this.f4082d).add(String.valueOf(obj));
    }

    public final void c(Object obj, String str) {
        ((ArrayList) this.f4082d).add(str + "=" + obj);
    }

    public final void d() {
        if (((x) this.f4082d).f4094b.decrementAndGet() == 0) {
            x.i((x) this.f4082d);
        }
    }

    public final int e() {
        int A;
        u1 u1Var = (u1) this.f4082d;
        int i5 = u1Var.f4055h;
        int i6 = u1Var.f4054g;
        if (i5 - i6 > 0) {
            A = u1Var.f4053f[i6] & 255;
            u1Var.f4054g = i6 + 1;
        } else {
            A = u1Var.c.A();
        }
        ((u1) this.f4082d).f4051d.update(A);
        ((u1) this.f4082d).f4062o++;
        return A;
    }

    public final int f() {
        return e() | (e() << 8);
    }

    public final int g() {
        Object obj = this.f4082d;
        return (((u1) obj).f4055h - ((u1) obj).f4054g) + ((u1) obj).c.f3934e;
    }

    @Override // x3.h6
    public final InputStream next() {
        InputStream inputStream = (InputStream) this.f4082d;
        this.f4082d = null;
        return inputStream;
    }

    public final String toString() {
        switch (this.c) {
            case 3:
                return ((ArrayList) this.f4082d).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ w(int i5, Object obj) {
        this.c = i5;
        this.f4082d = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(InputStream inputStream) {
        this(4, inputStream);
        this.c = 4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(h0 h0Var) {
        this(1, h0Var);
        this.c = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(u1 u1Var) {
        this(2, u1Var);
        this.c = 2;
    }
}
