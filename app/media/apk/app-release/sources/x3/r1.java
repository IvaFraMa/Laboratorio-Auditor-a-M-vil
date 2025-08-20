package x3;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class r1 implements v3.i1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3990a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1() {
        this(0);
        this.f3990a = 0;
    }

    @Override // v3.i1
    public final byte[] a(Serializable serializable) {
        switch (this.f3990a) {
            case 0:
                return (byte[]) serializable;
            default:
                Integer num = (Integer) serializable;
                throw new UnsupportedOperationException();
        }
    }

    @Override // v3.i1
    public final Object b(byte[] bArr) {
        switch (this.f3990a) {
            case 0:
                return bArr;
            default:
                if (bArr.length >= 3) {
                    int i5 = (bArr[1] - 48) * 10;
                    return Integer.valueOf((bArr[2] - 48) + i5 + ((bArr[0] - 48) * 100));
                }
                throw new NumberFormatException("Malformed status code ".concat(new String(bArr, v3.o0.f3241a)));
        }
    }

    public /* synthetic */ r1(int i5) {
        this.f3990a = i5;
    }
}
