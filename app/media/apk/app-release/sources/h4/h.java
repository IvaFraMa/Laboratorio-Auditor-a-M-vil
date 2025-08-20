package h4;
/* loaded from: classes.dex */
public abstract class h extends z3.d {
    public static void Z(int i5, int i6, int i7, byte[] bArr, byte[] bArr2) {
        i.g(bArr, "<this>");
        i.g(bArr2, "destination");
        System.arraycopy(bArr, i6, bArr2, i5, i7 - i6);
    }

    public static final void a0(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        i.g(objArr, "<this>");
        i.g(objArr2, "destination");
        System.arraycopy(objArr, i6, objArr2, i5, i7 - i6);
    }
}
