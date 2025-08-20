package x3;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class o0 extends d {

    /* renamed from: g  reason: collision with root package name */
    public static final v3.x0 f3928g = new v3.x0(6);

    /* renamed from: h  reason: collision with root package name */
    public static final v3.x0 f3929h = new v3.x0(7);

    /* renamed from: i  reason: collision with root package name */
    public static final v3.x0 f3930i = new v3.x0(8);

    /* renamed from: j  reason: collision with root package name */
    public static final v3.x0 f3931j = new v3.x0(9);

    /* renamed from: k  reason: collision with root package name */
    public static final v3.x0 f3932k = new v3.x0(10);
    public final ArrayDeque c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayDeque f3933d;

    /* renamed from: e  reason: collision with root package name */
    public int f3934e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3935f;

    public o0() {
        new ArrayDeque(2);
        this.c = new ArrayDeque();
    }

    @Override // x3.t4
    public final int A() {
        return q(f3928g, 1, null, 0);
    }

    @Override // x3.t4
    public final void E(ByteBuffer byteBuffer) {
        q(f3931j, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // x3.t4
    public final void L(byte[] bArr, int i5, int i6) {
        q(f3930i, i6, bArr, i5);
    }

    public final void b(t4 t4Var) {
        boolean z5;
        boolean z6 = this.f3935f;
        ArrayDeque arrayDeque = this.c;
        if (z6 && arrayDeque.isEmpty()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!(t4Var instanceof o0)) {
            arrayDeque.add(t4Var);
            this.f3934e = t4Var.j() + this.f3934e;
        } else {
            o0 o0Var = (o0) t4Var;
            while (!o0Var.c.isEmpty()) {
                arrayDeque.add((t4) o0Var.c.remove());
            }
            this.f3934e += o0Var.f3934e;
            o0Var.f3934e = 0;
            o0Var.close();
        }
        if (z5) {
            ((t4) arrayDeque.peek()).k();
        }
    }

    @Override // x3.d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (true) {
            ArrayDeque arrayDeque = this.c;
            if (arrayDeque.isEmpty()) {
                break;
            }
            ((t4) arrayDeque.remove()).close();
        }
        if (this.f3933d != null) {
            while (!this.f3933d.isEmpty()) {
                ((t4) this.f3933d.remove()).close();
            }
        }
    }

    public final void d() {
        boolean z5 = this.f3935f;
        ArrayDeque arrayDeque = this.c;
        if (!z5) {
            ((t4) arrayDeque.remove()).close();
            return;
        }
        this.f3933d.add((t4) arrayDeque.remove());
        t4 t4Var = (t4) arrayDeque.peek();
        if (t4Var != null) {
            t4Var.k();
        }
    }

    @Override // x3.t4
    public final void f(int i5) {
        q(f3929h, i5, null, 0);
    }

    @Override // x3.t4
    public final void h(OutputStream outputStream, int i5) {
        p(f3932k, i5, outputStream, 0);
    }

    @Override // x3.t4
    public final int j() {
        return this.f3934e;
    }

    @Override // x3.d, x3.t4
    public final void k() {
        ArrayDeque arrayDeque = this.f3933d;
        ArrayDeque arrayDeque2 = this.c;
        if (arrayDeque == null) {
            this.f3933d = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f3933d.isEmpty()) {
            ((t4) this.f3933d.remove()).close();
        }
        this.f3935f = true;
        t4 t4Var = (t4) arrayDeque2.peek();
        if (t4Var != null) {
            t4Var.k();
        }
    }

    @Override // x3.d, x3.t4
    public final boolean markSupported() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            if (!((t4) it.next()).markSupported()) {
                return false;
            }
        }
        return true;
    }

    public final int p(v3.x0 x0Var, int i5, Object obj, int i6) {
        a(i5);
        ArrayDeque arrayDeque = this.c;
        if (!arrayDeque.isEmpty() && ((t4) arrayDeque.peek()).j() == 0) {
            d();
        }
        while (i5 > 0 && !arrayDeque.isEmpty()) {
            t4 t4Var = (t4) arrayDeque.peek();
            int min = Math.min(i5, t4Var.j());
            int i7 = 0;
            int i8 = x0Var.f3306a;
            switch (i8) {
                case 6:
                    Void r10 = (Void) obj;
                    switch (i8) {
                        case 6:
                            i7 = t4Var.A();
                            break;
                        default:
                            t4Var.f(min);
                            break;
                    }
                    i6 = i7;
                    break;
                case 7:
                    Void r102 = (Void) obj;
                    switch (i8) {
                        case 6:
                            i7 = t4Var.A();
                            break;
                        default:
                            t4Var.f(min);
                            break;
                    }
                    i6 = i7;
                    break;
                case 8:
                    t4Var.L((byte[]) obj, i6, min);
                    i6 += min;
                    break;
                case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    int limit = byteBuffer.limit();
                    byteBuffer.limit(byteBuffer.position() + min);
                    t4Var.E(byteBuffer);
                    byteBuffer.limit(limit);
                    i6 = 0;
                    break;
                default:
                    t4Var.h((OutputStream) obj, min);
                    i6 = 0;
                    break;
            }
            i5 -= min;
            this.f3934e -= min;
            if (((t4) arrayDeque.peek()).j() == 0) {
                d();
            }
        }
        if (i5 <= 0) {
            return i6;
        }
        throw new AssertionError("Failed executing read operation");
    }

    public final int q(v3.x0 x0Var, int i5, Object obj, int i6) {
        try {
            return p(x0Var, i5, obj, i6);
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }

    @Override // x3.d, x3.t4
    public final void reset() {
        if (!this.f3935f) {
            throw new InvalidMarkException();
        }
        ArrayDeque arrayDeque = this.c;
        t4 t4Var = (t4) arrayDeque.peek();
        if (t4Var != null) {
            int j5 = t4Var.j();
            t4Var.reset();
            this.f3934e = (t4Var.j() - j5) + this.f3934e;
        }
        while (true) {
            t4 t4Var2 = (t4) this.f3933d.pollLast();
            if (t4Var2 == null) {
                return;
            }
            t4Var2.reset();
            arrayDeque.addFirst(t4Var2);
            this.f3934e = t4Var2.j() + this.f3934e;
        }
    }

    @Override // x3.t4
    public final t4 u(int i5) {
        t4 t4Var;
        int i6;
        t4 t4Var2;
        if (i5 <= 0) {
            return w4.f4092a;
        }
        a(i5);
        this.f3934e -= i5;
        o0 o0Var = null;
        o0 o0Var2 = null;
        while (true) {
            ArrayDeque arrayDeque = this.c;
            t4 t4Var3 = (t4) arrayDeque.peek();
            int j5 = t4Var3.j();
            if (j5 > i5) {
                t4Var2 = t4Var3.u(i5);
                i6 = 0;
            } else {
                if (this.f3935f) {
                    t4Var = t4Var3.u(j5);
                    d();
                } else {
                    t4Var = (t4) arrayDeque.poll();
                }
                t4 t4Var4 = t4Var;
                i6 = i5 - j5;
                t4Var2 = t4Var4;
            }
            if (o0Var == null) {
                o0Var = t4Var2;
            } else {
                if (o0Var2 == null) {
                    int i7 = 2;
                    if (i6 != 0) {
                        i7 = Math.min(arrayDeque.size() + 2, 16);
                    }
                    o0Var2 = new o0(i7);
                    o0Var2.b(o0Var);
                    o0Var = o0Var2;
                }
                o0Var2.b(t4Var2);
            }
            if (i6 <= 0) {
                return o0Var;
            }
            i5 = i6;
        }
    }

    public o0(int i5) {
        new ArrayDeque(2);
        this.c = new ArrayDeque(i5);
    }
}
