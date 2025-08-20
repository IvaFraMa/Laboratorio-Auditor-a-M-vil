package e5;

import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final l f1212a = new l(new byte[0], 0, 0, false);

    /* renamed from: b  reason: collision with root package name */
    public static final int f1213b;
    public static final AtomicReference[] c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f1213b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i5 = 0; i5 < highestOneBit; i5++) {
            atomicReferenceArr[i5] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(l lVar) {
        int i5;
        if (lVar.f1210f == null && lVar.f1211g == null) {
            if (lVar.f1208d) {
                return;
            }
            AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (f1213b - 1))];
            l lVar2 = f1212a;
            l lVar3 = (l) atomicReference.getAndSet(lVar2);
            if (lVar3 == lVar2) {
                return;
            }
            if (lVar3 != null) {
                i5 = lVar3.c;
            } else {
                i5 = 0;
            }
            if (i5 >= 65536) {
                atomicReference.set(lVar3);
                return;
            }
            lVar.f1210f = lVar3;
            lVar.f1207b = 0;
            lVar.c = i5 + 8192;
            atomicReference.set(lVar);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final l b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (f1213b - 1))];
        l lVar = f1212a;
        l lVar2 = (l) atomicReference.getAndSet(lVar);
        if (lVar2 == lVar) {
            return new l();
        }
        if (lVar2 == null) {
            atomicReference.set(null);
            return new l();
        }
        atomicReference.set(lVar2.f1210f);
        lVar2.f1210f = null;
        lVar2.c = 0;
        return lVar2;
    }
}
