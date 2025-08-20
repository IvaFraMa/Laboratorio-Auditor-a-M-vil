package com.google.protobuf;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class n implements Iterable, Serializable {

    /* renamed from: d  reason: collision with root package name */
    public static final m f712d = new m(o0.f725b);

    /* renamed from: e  reason: collision with root package name */
    public static final j f713e;
    public int c = 0;

    static {
        f713e = d.a() ? new j(1, 0) : new j(0, 0);
    }

    public static n g(Iterator it, int i5) {
        u1 u1Var;
        if (i5 >= 1) {
            if (i5 == 1) {
                return (n) it.next();
            }
            int i6 = i5 >>> 1;
            n g5 = g(it, i6);
            n g6 = g(it, i5 - i6);
            if (Integer.MAX_VALUE - g5.size() >= g6.size()) {
                if (g6.size() == 0) {
                    return g5;
                }
                if (g5.size() != 0) {
                    int size = g6.size() + g5.size();
                    if (size < 128) {
                        int size2 = g5.size();
                        int size3 = g6.size();
                        int i7 = size2 + size3;
                        byte[] bArr = new byte[i7];
                        j(0, size2, g5.size());
                        j(0, size2, i7);
                        if (size2 > 0) {
                            g5.l(0, 0, size2, bArr);
                        }
                        j(0, size3, g6.size());
                        j(size2, i7, i7);
                        if (size3 > 0) {
                            g6.l(0, size2, size3, bArr);
                        }
                        return new m(bArr);
                    }
                    if (g5 instanceof u1) {
                        u1 u1Var2 = (u1) g5;
                        n nVar = u1Var2.f797h;
                        int size4 = g6.size() + nVar.size();
                        n nVar2 = u1Var2.f796g;
                        if (size4 < 128) {
                            int size5 = nVar.size();
                            int size6 = g6.size();
                            int i8 = size5 + size6;
                            byte[] bArr2 = new byte[i8];
                            j(0, size5, nVar.size());
                            j(0, size5, i8);
                            if (size5 > 0) {
                                nVar.l(0, 0, size5, bArr2);
                            }
                            j(0, size6, g6.size());
                            j(size5, i8, i8);
                            if (size6 > 0) {
                                g6.l(0, size5, size6, bArr2);
                            }
                            u1Var = new u1(nVar2, new m(bArr2));
                            return u1Var;
                        } else if (nVar2.m() > nVar.m() && u1Var2.f799j > g6.m()) {
                            return new u1(nVar2, new u1(nVar, g6));
                        }
                    }
                    if (size >= u1.x(Math.max(g5.m(), g6.m()) + 1)) {
                        u1Var = new u1(g5, g6);
                        return u1Var;
                    }
                    o.k kVar = new o.k((Object) null);
                    kVar.q(g5);
                    kVar.q(g6);
                    n nVar3 = (n) ((ArrayDeque) kVar.f2173b).pop();
                    while (!((ArrayDeque) kVar.f2173b).isEmpty()) {
                        nVar3 = new u1((n) ((ArrayDeque) kVar.f2173b).pop(), nVar3);
                    }
                    return nVar3;
                }
                return g6;
            }
            throw new IllegalArgumentException("ByteString would be too long: " + g5.size() + "+" + g6.size());
        }
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i5)));
    }

    public static void i(int i5, int i6) {
        if (((i6 - (i5 + 1)) | i5) < 0) {
            if (i5 < 0) {
                throw new ArrayIndexOutOfBoundsException(q.c0.c("Index < 0: ", i5));
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i5 + ", " + i6);
        }
    }

    public static int j(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) < 0) {
            if (i5 < 0) {
                throw new IndexOutOfBoundsException("Beginning index: " + i5 + " < 0");
            } else if (i6 < i5) {
                throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i5 + ", " + i6);
            } else {
                throw new IndexOutOfBoundsException("End index: " + i6 + " >= " + i7);
            }
        }
        return i8;
    }

    public static m k(byte[] bArr, int i5, int i6) {
        byte[] copyOfRange;
        int i7 = i5 + i6;
        j(i5, i7, bArr.length);
        switch (f713e.f686a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i5, i7);
                break;
            default:
                copyOfRange = new byte[i6];
                System.arraycopy(bArr, i5, copyOfRange, 0, i6);
                break;
        }
        return new m(copyOfRange);
    }

    public abstract boolean equals(Object obj);

    public abstract ByteBuffer f();

    public abstract byte h(int i5);

    public final int hashCode() {
        int i5 = this.c;
        if (i5 == 0) {
            int size = size();
            i5 = r(size, 0, size);
            if (i5 == 0) {
                i5 = 1;
            }
            this.c = i5;
        }
        return i5;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract void l(int i5, int i6, int i7, byte[] bArr);

    public abstract int m();

    public abstract byte n(int i5);

    public abstract boolean o();

    public abstract boolean p();

    public abstract r q();

    public abstract int r(int i5, int i6, int i7);

    public abstract int s(int i5, int i6, int i7);

    public abstract int size();

    public abstract n t(int i5, int i6);

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(size());
        if (size() <= 50) {
            str = a2.N(this);
        } else {
            str = a2.N(t(0, 47)) + "...";
        }
        objArr[2] = str;
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public final byte[] u() {
        int size = size();
        if (size == 0) {
            return o0.f725b;
        }
        byte[] bArr = new byte[size];
        l(0, 0, size, bArr);
        return bArr;
    }

    public abstract String v(Charset charset);

    public abstract void w(a2 a2Var);
}
