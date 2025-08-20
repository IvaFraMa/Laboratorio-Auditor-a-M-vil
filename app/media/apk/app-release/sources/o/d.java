package o;

import com.google.protobuf.c0;
import com.google.protobuf.g0;
import com.google.protobuf.k0;
import com.google.protobuf.o0;
import com.google.protobuf.q0;
import com.google.protobuf.q1;
import com.google.protobuf.u0;
import com.google.protobuf.v1;
import com.google.protobuf.x2;
import com.google.protobuf.y0;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public int f2163a;

    /* renamed from: b  reason: collision with root package name */
    public int f2164b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2165d;

    public d() {
        this.f2165d = new int[10];
    }

    public static void A(int i5) {
        if ((i5 & 3) != 0) {
            throw q0.g();
        }
    }

    public static void B(int i5) {
        if ((i5 & 7) != 0) {
            throw q0.g();
        }
    }

    public final int a() {
        int i5 = this.c;
        if (i5 != 0) {
            this.f2163a = i5;
            this.c = 0;
        } else {
            this.f2163a = ((com.google.protobuf.r) this.f2165d).x();
        }
        int i6 = this.f2163a;
        if (i6 == 0 || i6 == this.f2164b) {
            return Integer.MAX_VALUE;
        }
        return i6 >>> 3;
    }

    public final boolean b(int i5) {
        return ((1 << i5) & this.f2163a) != 0;
    }

    public final void c(Object obj, v1 v1Var, com.google.protobuf.x xVar) {
        int i5 = this.f2164b;
        this.f2164b = ((this.f2163a >>> 3) << 3) | 4;
        try {
            v1Var.c(obj, this, xVar);
            if (this.f2163a == this.f2164b) {
                return;
            }
            throw q0.g();
        } finally {
            this.f2164b = i5;
        }
    }

    public final void d(Object obj, v1 v1Var, com.google.protobuf.x xVar) {
        com.google.protobuf.r rVar = (com.google.protobuf.r) this.f2165d;
        int y5 = rVar.y();
        if (rVar.f754a < rVar.f755b) {
            int h5 = rVar.h(y5);
            rVar.f754a++;
            v1Var.c(obj, this, xVar);
            rVar.a(0);
            rVar.f754a--;
            rVar.g(h5);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void e(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof com.google.protobuf.g;
        Object obj = this.f2165d;
        if (z5) {
            com.google.protobuf.g gVar = (com.google.protobuf.g) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        gVar.h(((com.google.protobuf.r) obj).i());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    gVar.h(((com.google.protobuf.r) obj).i());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Boolean.valueOf(((com.google.protobuf.r) obj).i()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Boolean.valueOf(((com.google.protobuf.r) obj).i()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final com.google.protobuf.n f() {
        x(2);
        return ((com.google.protobuf.r) this.f2165d).j();
    }

    public final void g(List list) {
        int x5;
        if ((this.f2163a & 7) == 2) {
            do {
                list.add(f());
                Object obj = this.f2165d;
                if (((com.google.protobuf.r) obj).e()) {
                    return;
                }
                x5 = ((com.google.protobuf.r) obj).x();
            } while (x5 == this.f2163a);
            this.c = x5;
            return;
        }
        throw q0.d();
    }

    public final void h(List list) {
        int x5;
        int x6;
        boolean z5 = list instanceof com.google.protobuf.v;
        Object obj = this.f2165d;
        if (z5) {
            com.google.protobuf.v vVar = (com.google.protobuf.v) list;
            int i5 = this.f2163a & 7;
            if (i5 != 1) {
                if (i5 == 2) {
                    com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                    int y5 = rVar.y();
                    B(y5);
                    int d6 = rVar.d() + y5;
                    do {
                        vVar.h(rVar.k());
                    } while (rVar.d() < d6);
                    return;
                }
                throw q0.d();
            }
            do {
                com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
                vVar.h(rVar2.k());
                if (rVar2.e()) {
                    return;
                }
                x6 = rVar2.x();
            } while (x6 == this.f2163a);
            this.c = x6;
            return;
        }
        int i6 = this.f2163a & 7;
        if (i6 != 1) {
            if (i6 == 2) {
                com.google.protobuf.r rVar3 = (com.google.protobuf.r) obj;
                int y6 = rVar3.y();
                B(y6);
                int d7 = rVar3.d() + y6;
                do {
                    list.add(Double.valueOf(rVar3.k()));
                } while (rVar3.d() < d7);
                return;
            }
            throw q0.d();
        }
        do {
            com.google.protobuf.r rVar4 = (com.google.protobuf.r) obj;
            list.add(Double.valueOf(rVar4.k()));
            if (rVar4.e()) {
                return;
            }
            x5 = rVar4.x();
        } while (x5 == this.f2163a);
        this.c = x5;
    }

    public final void i(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof k0;
        Object obj = this.f2165d;
        if (z5) {
            k0 k0Var = (k0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        k0Var.h(((com.google.protobuf.r) obj).l());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    k0Var.h(((com.google.protobuf.r) obj).l());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Integer.valueOf(((com.google.protobuf.r) obj).l()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Integer.valueOf(((com.google.protobuf.r) obj).l()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final Object j(x2 x2Var, Class cls, com.google.protobuf.x xVar) {
        int ordinal = x2Var.ordinal();
        Object obj = this.f2165d;
        switch (ordinal) {
            case 0:
                x(1);
                return Double.valueOf(((com.google.protobuf.r) obj).k());
            case 1:
                x(5);
                return Float.valueOf(((com.google.protobuf.r) obj).o());
            case 2:
                x(0);
                return Long.valueOf(((com.google.protobuf.r) obj).q());
            case 3:
                x(0);
                return Long.valueOf(((com.google.protobuf.r) obj).z());
            case 4:
                x(0);
                return Integer.valueOf(((com.google.protobuf.r) obj).p());
            case 5:
                x(1);
                return Long.valueOf(((com.google.protobuf.r) obj).n());
            case 6:
                x(5);
                return Integer.valueOf(((com.google.protobuf.r) obj).m());
            case 7:
                x(0);
                return Boolean.valueOf(((com.google.protobuf.r) obj).i());
            case 8:
                x(2);
                return ((com.google.protobuf.r) obj).w();
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                x(2);
                v1 a6 = q1.c.a(cls);
                g0 h5 = a6.h();
                d(h5, a6, xVar);
                a6.i(h5);
                return h5;
            case 11:
                return f();
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                x(0);
                return Integer.valueOf(((com.google.protobuf.r) obj).y());
            case 13:
                x(0);
                return Integer.valueOf(((com.google.protobuf.r) obj).l());
            case 14:
                x(5);
                return Integer.valueOf(((com.google.protobuf.r) obj).r());
            case 15:
                x(1);
                return Long.valueOf(((com.google.protobuf.r) obj).s());
            case 16:
                x(0);
                return Integer.valueOf(((com.google.protobuf.r) obj).t());
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                x(0);
                return Long.valueOf(((com.google.protobuf.r) obj).u());
        }
    }

    public final void k(List list) {
        int x5;
        int x6;
        boolean z5 = list instanceof k0;
        Object obj = this.f2165d;
        if (z5) {
            k0 k0Var = (k0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 2) {
                if (i5 == 5) {
                    do {
                        com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                        k0Var.h(rVar.m());
                        if (rVar.e()) {
                            return;
                        }
                        x6 = rVar.x();
                    } while (x6 == this.f2163a);
                    this.c = x6;
                    return;
                }
                throw q0.d();
            }
            com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
            int y5 = rVar2.y();
            A(y5);
            int d6 = rVar2.d() + y5;
            do {
                k0Var.h(rVar2.m());
            } while (rVar2.d() < d6);
            return;
        }
        int i6 = this.f2163a & 7;
        if (i6 != 2) {
            if (i6 == 5) {
                do {
                    com.google.protobuf.r rVar3 = (com.google.protobuf.r) obj;
                    list.add(Integer.valueOf(rVar3.m()));
                    if (rVar3.e()) {
                        return;
                    }
                    x5 = rVar3.x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
            throw q0.d();
        }
        com.google.protobuf.r rVar4 = (com.google.protobuf.r) obj;
        int y6 = rVar4.y();
        A(y6);
        int d7 = rVar4.d() + y6;
        do {
            list.add(Integer.valueOf(rVar4.m()));
        } while (rVar4.d() < d7);
    }

    public final void l(List list) {
        int x5;
        int x6;
        boolean z5 = list instanceof y0;
        Object obj = this.f2165d;
        if (z5) {
            y0 y0Var = (y0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 1) {
                if (i5 == 2) {
                    com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                    int y5 = rVar.y();
                    B(y5);
                    int d6 = rVar.d() + y5;
                    do {
                        y0Var.h(rVar.n());
                    } while (rVar.d() < d6);
                    return;
                }
                throw q0.d();
            }
            do {
                com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
                y0Var.h(rVar2.n());
                if (rVar2.e()) {
                    return;
                }
                x6 = rVar2.x();
            } while (x6 == this.f2163a);
            this.c = x6;
            return;
        }
        int i6 = this.f2163a & 7;
        if (i6 != 1) {
            if (i6 == 2) {
                com.google.protobuf.r rVar3 = (com.google.protobuf.r) obj;
                int y6 = rVar3.y();
                B(y6);
                int d7 = rVar3.d() + y6;
                do {
                    list.add(Long.valueOf(rVar3.n()));
                } while (rVar3.d() < d7);
                return;
            }
            throw q0.d();
        }
        do {
            com.google.protobuf.r rVar4 = (com.google.protobuf.r) obj;
            list.add(Long.valueOf(rVar4.n()));
            if (rVar4.e()) {
                return;
            }
            x5 = rVar4.x();
        } while (x5 == this.f2163a);
        this.c = x5;
    }

    public final void m(List list) {
        int x5;
        int x6;
        boolean z5 = list instanceof c0;
        Object obj = this.f2165d;
        if (z5) {
            c0 c0Var = (c0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 2) {
                if (i5 == 5) {
                    do {
                        com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                        c0Var.h(rVar.o());
                        if (rVar.e()) {
                            return;
                        }
                        x6 = rVar.x();
                    } while (x6 == this.f2163a);
                    this.c = x6;
                    return;
                }
                throw q0.d();
            }
            com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
            int y5 = rVar2.y();
            A(y5);
            int d6 = rVar2.d() + y5;
            do {
                c0Var.h(rVar2.o());
            } while (rVar2.d() < d6);
            return;
        }
        int i6 = this.f2163a & 7;
        if (i6 != 2) {
            if (i6 == 5) {
                do {
                    com.google.protobuf.r rVar3 = (com.google.protobuf.r) obj;
                    list.add(Float.valueOf(rVar3.o()));
                    if (rVar3.e()) {
                        return;
                    }
                    x5 = rVar3.x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
            throw q0.d();
        }
        com.google.protobuf.r rVar4 = (com.google.protobuf.r) obj;
        int y6 = rVar4.y();
        A(y6);
        int d7 = rVar4.d() + y6;
        do {
            list.add(Float.valueOf(rVar4.o()));
        } while (rVar4.d() < d7);
    }

    public final void n(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof k0;
        Object obj = this.f2165d;
        if (z5) {
            k0 k0Var = (k0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        k0Var.h(((com.google.protobuf.r) obj).p());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    k0Var.h(((com.google.protobuf.r) obj).p());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Integer.valueOf(((com.google.protobuf.r) obj).p()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Integer.valueOf(((com.google.protobuf.r) obj).p()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final void o(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof y0;
        Object obj = this.f2165d;
        if (z5) {
            y0 y0Var = (y0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        y0Var.h(((com.google.protobuf.r) obj).q());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    y0Var.h(((com.google.protobuf.r) obj).q());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Long.valueOf(((com.google.protobuf.r) obj).q()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Long.valueOf(((com.google.protobuf.r) obj).q()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final void p(List list) {
        int x5;
        int x6;
        boolean z5 = list instanceof k0;
        Object obj = this.f2165d;
        if (z5) {
            k0 k0Var = (k0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 2) {
                if (i5 == 5) {
                    do {
                        com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                        k0Var.h(rVar.r());
                        if (rVar.e()) {
                            return;
                        }
                        x6 = rVar.x();
                    } while (x6 == this.f2163a);
                    this.c = x6;
                    return;
                }
                throw q0.d();
            }
            com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
            int y5 = rVar2.y();
            A(y5);
            int d6 = rVar2.d() + y5;
            do {
                k0Var.h(rVar2.r());
            } while (rVar2.d() < d6);
            return;
        }
        int i6 = this.f2163a & 7;
        if (i6 != 2) {
            if (i6 == 5) {
                do {
                    com.google.protobuf.r rVar3 = (com.google.protobuf.r) obj;
                    list.add(Integer.valueOf(rVar3.r()));
                    if (rVar3.e()) {
                        return;
                    }
                    x5 = rVar3.x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
            throw q0.d();
        }
        com.google.protobuf.r rVar4 = (com.google.protobuf.r) obj;
        int y6 = rVar4.y();
        A(y6);
        int d7 = rVar4.d() + y6;
        do {
            list.add(Integer.valueOf(rVar4.r()));
        } while (rVar4.d() < d7);
    }

    public final void q(List list) {
        int x5;
        int x6;
        boolean z5 = list instanceof y0;
        Object obj = this.f2165d;
        if (z5) {
            y0 y0Var = (y0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 1) {
                if (i5 == 2) {
                    com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                    int y5 = rVar.y();
                    B(y5);
                    int d6 = rVar.d() + y5;
                    do {
                        y0Var.h(rVar.s());
                    } while (rVar.d() < d6);
                    return;
                }
                throw q0.d();
            }
            do {
                com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
                y0Var.h(rVar2.s());
                if (rVar2.e()) {
                    return;
                }
                x6 = rVar2.x();
            } while (x6 == this.f2163a);
            this.c = x6;
            return;
        }
        int i6 = this.f2163a & 7;
        if (i6 != 1) {
            if (i6 == 2) {
                com.google.protobuf.r rVar3 = (com.google.protobuf.r) obj;
                int y6 = rVar3.y();
                B(y6);
                int d7 = rVar3.d() + y6;
                do {
                    list.add(Long.valueOf(rVar3.s()));
                } while (rVar3.d() < d7);
                return;
            }
            throw q0.d();
        }
        do {
            com.google.protobuf.r rVar4 = (com.google.protobuf.r) obj;
            list.add(Long.valueOf(rVar4.s()));
            if (rVar4.e()) {
                return;
            }
            x5 = rVar4.x();
        } while (x5 == this.f2163a);
        this.c = x5;
    }

    public final void r(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof k0;
        Object obj = this.f2165d;
        if (z5) {
            k0 k0Var = (k0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        k0Var.h(((com.google.protobuf.r) obj).t());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    k0Var.h(((com.google.protobuf.r) obj).t());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Integer.valueOf(((com.google.protobuf.r) obj).t()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Integer.valueOf(((com.google.protobuf.r) obj).t()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final void s(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof y0;
        Object obj = this.f2165d;
        if (z5) {
            y0 y0Var = (y0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        y0Var.h(((com.google.protobuf.r) obj).u());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    y0Var.h(((com.google.protobuf.r) obj).u());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Long.valueOf(((com.google.protobuf.r) obj).u()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Long.valueOf(((com.google.protobuf.r) obj).u()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final void t(List list, boolean z5) {
        String v5;
        int x5;
        int x6;
        if ((this.f2163a & 7) == 2) {
            boolean z6 = list instanceof u0;
            Object obj = this.f2165d;
            if (z6 && !z5) {
                u0 u0Var = (u0) list;
                do {
                    u0Var.d(f());
                    com.google.protobuf.r rVar = (com.google.protobuf.r) obj;
                    if (rVar.e()) {
                        return;
                    }
                    x6 = rVar.x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
            do {
                if (z5) {
                    x(2);
                    v5 = ((com.google.protobuf.r) obj).w();
                } else {
                    x(2);
                    v5 = ((com.google.protobuf.r) obj).v();
                }
                list.add(v5);
                com.google.protobuf.r rVar2 = (com.google.protobuf.r) obj;
                if (rVar2.e()) {
                    return;
                }
                x5 = rVar2.x();
            } while (x5 == this.f2163a);
            this.c = x5;
            return;
        }
        throw q0.d();
    }

    public final void u(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof k0;
        Object obj = this.f2165d;
        if (z5) {
            k0 k0Var = (k0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        k0Var.h(((com.google.protobuf.r) obj).y());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    k0Var.h(((com.google.protobuf.r) obj).y());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Integer.valueOf(((com.google.protobuf.r) obj).y()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Integer.valueOf(((com.google.protobuf.r) obj).y()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final void v(List list) {
        int x5;
        int d6;
        int x6;
        boolean z5 = list instanceof y0;
        Object obj = this.f2165d;
        if (z5) {
            y0 y0Var = (y0) list;
            int i5 = this.f2163a & 7;
            if (i5 != 0) {
                if (i5 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        y0Var.h(((com.google.protobuf.r) obj).z());
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    y0Var.h(((com.google.protobuf.r) obj).z());
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x6 = ((com.google.protobuf.r) obj).x();
                } while (x6 == this.f2163a);
                this.c = x6;
                return;
            }
        } else {
            int i6 = this.f2163a & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    d6 = ((com.google.protobuf.r) obj).d() + ((com.google.protobuf.r) obj).y();
                    do {
                        list.add(Long.valueOf(((com.google.protobuf.r) obj).z()));
                    } while (((com.google.protobuf.r) obj).d() < d6);
                } else {
                    throw q0.d();
                }
            } else {
                do {
                    list.add(Long.valueOf(((com.google.protobuf.r) obj).z()));
                    if (((com.google.protobuf.r) obj).e()) {
                        return;
                    }
                    x5 = ((com.google.protobuf.r) obj).x();
                } while (x5 == this.f2163a);
                this.c = x5;
                return;
            }
        }
        w(d6);
    }

    public final void w(int i5) {
        if (((com.google.protobuf.r) this.f2165d).d() != i5) {
            throw q0.h();
        }
    }

    public final void x(int i5) {
        if ((this.f2163a & 7) == i5) {
            return;
        }
        throw q0.d();
    }

    public final void y(int i5, int i6) {
        int[] iArr = (int[]) this.f2165d;
        if (i5 >= iArr.length) {
            return;
        }
        int i7 = 1 << i5;
        this.f2163a |= i7;
        this.f2164b &= ~i7;
        this.c = (~i7) & this.c;
        iArr[i5] = i6;
    }

    public final boolean z() {
        int i5;
        Object obj = this.f2165d;
        if (((com.google.protobuf.r) obj).e() || (i5 = this.f2163a) == this.f2164b) {
            return false;
        }
        return ((com.google.protobuf.r) obj).A(i5);
    }

    public d(com.google.protobuf.r rVar) {
        this.c = 0;
        Charset charset = o0.f724a;
        if (rVar != null) {
            this.f2165d = rVar;
            rVar.f756d = this;
            return;
        }
        throw new NullPointerException("input");
    }
}
