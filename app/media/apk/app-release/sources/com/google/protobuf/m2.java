package com.google.protobuf;

import sun.misc.Unsafe;
/* loaded from: classes.dex */
public final class m2 extends o2 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f711b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2(Unsafe unsafe, int i5) {
        super(unsafe);
        this.f711b = i5;
    }

    @Override // com.google.protobuf.o2
    public final void c(long j5, byte[] bArr, long j6, long j7) {
        switch (this.f711b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.o2
    public final boolean d(long j5, Object obj) {
        switch (this.f711b) {
            case 0:
                if (p2.f743h) {
                    if (p2.h(j5, obj) == 0) {
                        return false;
                    }
                } else if (p2.i(j5, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (p2.f743h) {
                    if (p2.h(j5, obj) == 0) {
                        return false;
                    }
                } else if (p2.i(j5, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // com.google.protobuf.o2
    public final byte e(long j5) {
        switch (this.f711b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.o2
    public final byte f(long j5, Object obj) {
        switch (this.f711b) {
            case 0:
                if (p2.f743h) {
                    return p2.h(j5, obj);
                }
                return p2.i(j5, obj);
            default:
                if (p2.f743h) {
                    return p2.h(j5, obj);
                }
                return p2.i(j5, obj);
        }
    }

    @Override // com.google.protobuf.o2
    public final double g(long j5, Object obj) {
        switch (this.f711b) {
            case 0:
                return Double.longBitsToDouble(j(j5, obj));
            default:
                return Double.longBitsToDouble(j(j5, obj));
        }
    }

    @Override // com.google.protobuf.o2
    public final float h(long j5, Object obj) {
        switch (this.f711b) {
            case 0:
                return Float.intBitsToFloat(i(j5, obj));
            default:
                return Float.intBitsToFloat(i(j5, obj));
        }
    }

    @Override // com.google.protobuf.o2
    public final void m(Object obj, long j5, boolean z5) {
        switch (this.f711b) {
            case 0:
                if (p2.f743h) {
                    p2.m(obj, j5, z5 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    p2.n(obj, j5, z5 ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (p2.f743h) {
                    p2.m(obj, j5, z5 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    p2.n(obj, j5, z5 ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override // com.google.protobuf.o2
    public final void n(Object obj, long j5, byte b6) {
        switch (this.f711b) {
            case 0:
                if (p2.f743h) {
                    p2.m(obj, j5, b6);
                    return;
                } else {
                    p2.n(obj, j5, b6);
                    return;
                }
            default:
                if (p2.f743h) {
                    p2.m(obj, j5, b6);
                    return;
                } else {
                    p2.n(obj, j5, b6);
                    return;
                }
        }
    }

    @Override // com.google.protobuf.o2
    public final void o(Object obj, long j5, double d6) {
        switch (this.f711b) {
            case 0:
                r(obj, j5, Double.doubleToLongBits(d6));
                return;
            default:
                r(obj, j5, Double.doubleToLongBits(d6));
                return;
        }
    }

    @Override // com.google.protobuf.o2
    public final void p(Object obj, long j5, float f6) {
        switch (this.f711b) {
            case 0:
                q(Float.floatToIntBits(f6), j5, obj);
                return;
            default:
                q(Float.floatToIntBits(f6), j5, obj);
                return;
        }
    }

    @Override // com.google.protobuf.o2
    public final boolean u() {
        return false;
    }
}
