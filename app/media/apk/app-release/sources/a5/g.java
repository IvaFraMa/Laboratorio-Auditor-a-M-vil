package a5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class g extends b5.a implements c, d {

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f226e = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_state");
    private volatile Object _state;

    /* renamed from: d  reason: collision with root package name */
    public int f227d;

    public g(Object obj) {
        this._state = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e8, code lost:
        if (h4.i.b(r0, r4) != false) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0038, B:50:0x00cc, B:52:0x00d4, B:55:0x00db, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0053, B:24:0x005e, B:49:0x00bc), top: B:89:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0038, B:50:0x00cc, B:52:0x00d4, B:55:0x00db, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0053, B:24:0x005e, B:49:0x00bc), top: B:89:0x0026 }] */
    /* JADX WARN: Type inference failed for: r0v4, types: [b5.b[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0117 -> B:50:0x00cc). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x014d -> B:83:0x0150). Please submit an issue!!! */
    @Override // a5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(a5.d r17, i4.e r18) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.g.a(a5.d, i4.e):java.lang.Object");
    }

    @Override // a5.d
    public final Object b(Object obj, i4.e eVar) {
        d(obj);
        return g4.i.f1357a;
    }

    public final void d(Object obj) {
        int i5;
        b5.b[] bVarArr;
        g1.d dVar;
        if (obj == null) {
            obj = b5.f.f479a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f226e;
            if (!h4.i.b(atomicReferenceFieldUpdater.get(this), obj)) {
                atomicReferenceFieldUpdater.set(this, obj);
                int i6 = this.f227d;
                if ((i6 & 1) == 0) {
                    int i7 = i6 + 1;
                    this.f227d = i7;
                    b5.b[] bVarArr2 = this.f468a;
                    while (true) {
                        i[] iVarArr = (i[]) bVarArr2;
                        if (iVarArr != null) {
                            for (i iVar : iVarArr) {
                                if (iVar != null) {
                                    while (true) {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i.f230a;
                                        Object obj2 = atomicReferenceFieldUpdater2.get(iVar);
                                        if (obj2 != null && obj2 != (dVar = h.f229b)) {
                                            g1.d dVar2 = h.f228a;
                                            if (obj2 == dVar2) {
                                                while (!atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, dVar)) {
                                                    if (atomicReferenceFieldUpdater2.get(iVar) != obj2) {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                while (!atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, dVar2)) {
                                                    if (atomicReferenceFieldUpdater2.get(iVar) != obj2) {
                                                        break;
                                                    }
                                                }
                                                ((x4.e) obj2).j(g4.i.f1357a);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        synchronized (this) {
                            i5 = this.f227d;
                            if (i5 == i7) {
                                break;
                            }
                            bVarArr = this.f468a;
                        }
                        bVarArr2 = bVarArr;
                        i7 = i5;
                    }
                    this.f227d = i7 + 1;
                } else {
                    this.f227d = i6 + 2;
                }
            }
        }
    }
}
