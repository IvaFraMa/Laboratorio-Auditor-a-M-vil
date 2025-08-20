package y1;

import com.google.protobuf.n;
import java.math.RoundingMode;
import m2.d0;
/* loaded from: classes.dex */
public final class b extends d0 {

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f4259j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ c f4260k;

    public /* synthetic */ b(c cVar, int i5) {
        this.f4259j = i5;
        this.f4260k = cVar;
    }

    public final void F(n nVar) {
        int i5 = this.f4259j;
        c cVar = this.f4260k;
        switch (i5) {
            case 0:
                e eVar = cVar.f4261a;
                eVar.getClass();
                for (int i6 = 0; i6 < nVar.size(); i6++) {
                    eVar.b(nVar.h(i6));
                }
                eVar.d((byte) 0);
                eVar.d((byte) 1);
                return;
            default:
                e eVar2 = cVar.f4261a;
                eVar2.getClass();
                for (int i7 = 0; i7 < nVar.size(); i7++) {
                    eVar2.c(nVar.h(i7));
                }
                eVar2.e((byte) 0);
                eVar2.e((byte) 1);
                return;
        }
    }

    public final void G(double d6) {
        int i5 = this.f4259j;
        long j5 = Long.MIN_VALUE;
        c cVar = this.f4260k;
        switch (i5) {
            case 0:
                e eVar = cVar.f4261a;
                eVar.getClass();
                long doubleToLongBits = Double.doubleToLongBits(d6);
                if (doubleToLongBits < 0) {
                    j5 = -1;
                }
                long j6 = doubleToLongBits ^ j5;
                int o5 = z3.d.o(64 - Long.numberOfLeadingZeros(j6), 8, RoundingMode.UP);
                eVar.a(o5 + 1);
                byte[] bArr = eVar.f4264a;
                int i6 = eVar.f4265b;
                int i7 = i6 + 1;
                eVar.f4265b = i7;
                bArr[i6] = (byte) o5;
                int i8 = i7 + o5;
                while (true) {
                    i8--;
                    int i9 = eVar.f4265b;
                    if (i8 >= i9) {
                        eVar.f4264a[i8] = (byte) (j6 & 255);
                        j6 >>>= 8;
                    } else {
                        eVar.f4265b = i9 + o5;
                        return;
                    }
                }
            default:
                e eVar2 = cVar.f4261a;
                eVar2.getClass();
                long doubleToLongBits2 = Double.doubleToLongBits(d6);
                if (doubleToLongBits2 < 0) {
                    j5 = -1;
                }
                long j7 = doubleToLongBits2 ^ j5;
                int o6 = z3.d.o(64 - Long.numberOfLeadingZeros(j7), 8, RoundingMode.UP);
                eVar2.a(o6 + 1);
                byte[] bArr2 = eVar2.f4264a;
                int i10 = eVar2.f4265b;
                int i11 = i10 + 1;
                eVar2.f4265b = i11;
                bArr2[i10] = (byte) (~o6);
                int i12 = i11 + o6;
                while (true) {
                    i12--;
                    int i13 = eVar2.f4265b;
                    if (i12 >= i13) {
                        eVar2.f4264a[i12] = (byte) (~(j7 & 255));
                        j7 >>>= 8;
                    } else {
                        eVar2.f4265b = i13 + o6;
                        return;
                    }
                }
        }
    }

    public final void H() {
        int i5 = this.f4259j;
        c cVar = this.f4260k;
        switch (i5) {
            case 0:
                e eVar = cVar.f4261a;
                eVar.d((byte) -1);
                eVar.d((byte) -1);
                return;
            default:
                e eVar2 = cVar.f4261a;
                eVar2.e((byte) -1);
                eVar2.e((byte) -1);
                return;
        }
    }

    public final void I(long j5) {
        int i5 = this.f4259j;
        c cVar = this.f4260k;
        switch (i5) {
            case 0:
                cVar.f4261a.f(j5);
                return;
            default:
                cVar.f4261a.f(~j5);
                return;
        }
    }

    public final void J(String str) {
        int i5;
        int i6;
        int i7 = this.f4259j;
        c cVar = this.f4260k;
        switch (i7) {
            case 0:
                e eVar = cVar.f4261a;
                eVar.getClass();
                int length = str.length();
                int i8 = 0;
                while (i8 < length) {
                    int charAt = str.charAt(i8);
                    if (charAt >= 128) {
                        if (charAt < 2048) {
                            i5 = (charAt >>> 6) | 960;
                        } else if (charAt >= 55296 && 57343 >= charAt) {
                            charAt = Character.codePointAt(str, i8);
                            i8++;
                            eVar.b((byte) ((charAt >>> 18) | 240));
                            eVar.b((byte) (((charAt >>> 12) & 63) | 128));
                            eVar.b((byte) (((charAt >>> 6) & 63) | 128));
                            charAt = (charAt & 63) | 128;
                        } else {
                            eVar.b((byte) ((charAt >>> 12) | 480));
                            i5 = ((charAt >>> 6) & 63) | 128;
                        }
                        eVar.b((byte) i5);
                        charAt = (charAt & 63) | 128;
                    }
                    eVar.b((byte) charAt);
                    i8++;
                }
                eVar.d((byte) 0);
                eVar.d((byte) 1);
                return;
            default:
                e eVar2 = cVar.f4261a;
                eVar2.getClass();
                int length2 = str.length();
                int i9 = 0;
                while (i9 < length2) {
                    int charAt2 = str.charAt(i9);
                    if (charAt2 >= 128) {
                        if (charAt2 < 2048) {
                            i6 = (charAt2 >>> 6) | 960;
                        } else if (charAt2 >= 55296 && 57343 >= charAt2) {
                            charAt2 = Character.codePointAt(str, i9);
                            i9++;
                            eVar2.c((byte) ((charAt2 >>> 18) | 240));
                            eVar2.c((byte) (((charAt2 >>> 12) & 63) | 128));
                            eVar2.c((byte) (((charAt2 >>> 6) & 63) | 128));
                            charAt2 = (charAt2 & 63) | 128;
                        } else {
                            eVar2.c((byte) ((charAt2 >>> 12) | 480));
                            i6 = ((charAt2 >>> 6) & 63) | 128;
                        }
                        eVar2.c((byte) i6);
                        charAt2 = (charAt2 & 63) | 128;
                    }
                    eVar2.c((byte) charAt2);
                    i9++;
                }
                eVar2.e((byte) 0);
                eVar2.e((byte) 1);
                return;
        }
    }
}
