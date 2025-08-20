package com.google.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class u extends a2 {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f792d = Logger.getLogger(u.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f793e = p2.f740e;
    public l0.j c;

    public static int T(int i5) {
        return k0(i5) + 1;
    }

    public static int U(int i5, n nVar) {
        int k02 = k0(i5);
        int size = nVar.size();
        return m0(size) + size + k02;
    }

    public static int V(int i5) {
        return k0(i5) + 8;
    }

    public static int W(int i5, int i6) {
        return c0(i6) + k0(i5);
    }

    public static int X(int i5) {
        return k0(i5) + 4;
    }

    public static int Y(int i5) {
        return k0(i5) + 8;
    }

    public static int Z(int i5) {
        return k0(i5) + 4;
    }

    public static int a0(int i5, b bVar, v1 v1Var) {
        return bVar.c(v1Var) + (k0(i5) * 2);
    }

    public static int b0(int i5, int i6) {
        return c0(i6) + k0(i5);
    }

    public static int c0(int i5) {
        if (i5 >= 0) {
            return m0(i5);
        }
        return 10;
    }

    public static int d0(long j5, int i5) {
        return o0(j5) + k0(i5);
    }

    public static int e0(int i5) {
        return k0(i5) + 4;
    }

    public static int f0(int i5) {
        return k0(i5) + 8;
    }

    public static int g0(int i5, int i6) {
        return m0((i6 >> 31) ^ (i6 << 1)) + k0(i5);
    }

    public static int h0(long j5, int i5) {
        return o0((j5 >> 63) ^ (j5 << 1)) + k0(i5);
    }

    public static int i0(String str, int i5) {
        return j0(str) + k0(i5);
    }

    public static int j0(String str) {
        int length;
        try {
            length = s2.c(str);
        } catch (r2 unused) {
            length = str.getBytes(o0.f724a).length;
        }
        return m0(length) + length;
    }

    public static int k0(int i5) {
        return m0(i5 << 3);
    }

    public static int l0(int i5, int i6) {
        return m0(i6) + k0(i5);
    }

    public static int m0(int i5) {
        if ((i5 & (-128)) == 0) {
            return 1;
        }
        if ((i5 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i5) == 0) {
            return 3;
        }
        return (i5 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int n0(long j5, int i5) {
        return o0(j5) + k0(i5);
    }

    public static int o0(long j5) {
        int i5;
        if (((-128) & j5) == 0) {
            return 1;
        }
        if (j5 < 0) {
            return 10;
        }
        if (((-34359738368L) & j5) != 0) {
            j5 >>>= 28;
            i5 = 6;
        } else {
            i5 = 2;
        }
        if (((-2097152) & j5) != 0) {
            i5 += 2;
            j5 >>>= 14;
        }
        return (j5 & (-16384)) != 0 ? i5 + 1 : i5;
    }

    public abstract void A0(int i5);

    public abstract void B0(int i5, b bVar, v1 v1Var);

    public abstract void C0(b bVar);

    public abstract void D0(String str, int i5);

    public abstract void E0(String str);

    public abstract void F0(int i5, int i6);

    public abstract void G0(int i5, int i6);

    public abstract void H0(int i5);

    public abstract void I0(long j5, int i5);

    public abstract void J0(long j5);

    public final void p0(String str, r2 r2Var) {
        f792d.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) r2Var);
        byte[] bytes = str.getBytes(o0.f724a);
        try {
            H0(bytes.length);
            S(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e6) {
            throw new n2.b(e6);
        }
    }

    public abstract void q0(byte b6);

    public abstract void r0(int i5, boolean z5);

    public abstract void s0(byte[] bArr, int i5);

    public abstract void t0(int i5, n nVar);

    public abstract void u0(n nVar);

    public abstract void v0(int i5, int i6);

    public abstract void w0(int i5);

    public abstract void x0(long j5, int i5);

    public abstract void y0(long j5);

    public abstract void z0(int i5, int i6);
}
