package l0;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class o extends n {
    public final byte[] c;

    public o(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override // l0.n
    public final byte[] c() {
        return this.c;
    }
}
