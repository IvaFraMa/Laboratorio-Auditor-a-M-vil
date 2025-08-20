package com.google.protobuf;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class t1 extends i {
    public final u1.f1 c;

    /* renamed from: d  reason: collision with root package name */
    public i f791d = b();

    public t1(u1 u1Var) {
        this.c = new u1.f1(u1Var, 0);
    }

    @Override // com.google.protobuf.i
    public final byte a() {
        i iVar = this.f791d;
        if (iVar != null) {
            byte a6 = iVar.a();
            if (!this.f791d.hasNext()) {
                this.f791d = b();
            }
            return a6;
        }
        throw new NoSuchElementException();
    }

    public final h b() {
        u1.f1 f1Var = this.c;
        if (f1Var.hasNext()) {
            l b6 = f1Var.b();
            b6.getClass();
            return new h(b6);
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f791d != null;
    }
}
