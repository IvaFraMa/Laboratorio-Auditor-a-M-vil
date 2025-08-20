package q;
/* loaded from: classes.dex */
public abstract /* synthetic */ class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f2464a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29};

    public static /* synthetic */ int a(int i5, int i6) {
        if (i5 == 0 || i6 == 0) {
            throw null;
        }
        return i5 - i6;
    }

    public static /* synthetic */ boolean b(int i5, int i6) {
        if (i5 != 0) {
            return i5 == i6;
        }
        throw null;
    }

    public static String c(String str, int i5) {
        return str + i5;
    }

    public static /* synthetic */ int d(int i5) {
        if (i5 != 0) {
            return i5 - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] e(int i5) {
        int[] iArr = new int[i5];
        System.arraycopy(f2464a, 0, iArr, 0, i5);
        return iArr;
    }
}
