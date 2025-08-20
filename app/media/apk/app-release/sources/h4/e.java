package h4;

import java.util.AbstractList;
import java.util.List;
import v3.x0;
/* loaded from: classes.dex */
public abstract class e extends AbstractList implements List {
    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        g gVar = (g) this;
        x0.b(i5, gVar.f1427e);
        if (i5 == gVar.size() - 1) {
            return gVar.removeLast();
        }
        if (i5 == 0) {
            return gVar.removeFirst();
        }
        int i6 = gVar.i(gVar.c + i5);
        Object[] objArr = gVar.f1426d;
        Object obj = objArr[i6];
        if (i5 < (gVar.f1427e >> 1)) {
            int i7 = gVar.c;
            if (i6 >= i7) {
                h.a0(i7 + 1, i7, i6, objArr, objArr);
            } else {
                h.a0(1, 0, i6, objArr, objArr);
                Object[] objArr2 = gVar.f1426d;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i8 = gVar.c;
                h.a0(i8 + 1, i8, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = gVar.f1426d;
            int i9 = gVar.c;
            objArr3[i9] = null;
            gVar.c = gVar.h(i9);
        } else {
            int i10 = gVar.i((gVar.size() - 1) + gVar.c);
            Object[] objArr4 = gVar.f1426d;
            int i11 = i6 + 1;
            if (i6 <= i10) {
                h.a0(i6, i11, i10 + 1, objArr4, objArr4);
            } else {
                h.a0(i6, i11, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = gVar.f1426d;
                objArr5[objArr5.length - 1] = objArr5[0];
                h.a0(0, 1, i10 + 1, objArr5, objArr5);
            }
            gVar.f1426d[i10] = null;
        }
        gVar.f1427e--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((g) this).f1427e;
    }
}
