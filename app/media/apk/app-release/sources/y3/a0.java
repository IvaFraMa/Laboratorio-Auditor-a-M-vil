package y3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import x3.k6;
/* loaded from: classes.dex */
public abstract class a0 {
    static {
        Logger.getLogger(a0.class.getName());
    }

    public static byte[][] a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size];
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            a4.c cVar = (a4.c) it.next();
            int i6 = i5 + 1;
            bArr[i5] = cVar.f172a.j();
            i5 += 2;
            bArr[i6] = cVar.f173b.j();
        }
        Logger logger = k6.f3829a;
        int i7 = 0;
        while (i7 < size) {
            byte[] bArr2 = bArr[i7];
            int i8 = i7 + 1;
            byte[] bArr3 = bArr[i8];
            byte[] bArr4 = k6.f3830b;
            if (k6.a(bArr2, bArr4)) {
                for (byte b6 : bArr3) {
                    if (b6 == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i9 = 0; i9 < i7; i9++) {
                            arrayList2.add(bArr[i9]);
                        }
                        while (i7 < size) {
                            byte[] bArr5 = bArr[i7];
                            byte[] bArr6 = bArr[i7 + 1];
                            if (!k6.a(bArr5, bArr4)) {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            } else {
                                int i10 = 0;
                                for (int i11 = 0; i11 <= bArr6.length; i11++) {
                                    if (i11 == bArr6.length || bArr6[i11] == 44) {
                                        byte[] a6 = i1.e.c.a(new String(bArr6, i10, i11 - i10, g1.c.f1340a));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(a6);
                                        i10 = i11 + 1;
                                    }
                                }
                            }
                            i7 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0]);
                    }
                }
                bArr[i8] = i1.e.c.a(new String(bArr3, g1.c.f1340a));
            }
            i7 += 2;
        }
        return bArr;
    }
}
