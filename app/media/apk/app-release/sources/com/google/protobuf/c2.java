package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class c2 implements Iterator {
    public int c = -1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f664d;

    /* renamed from: e  reason: collision with root package name */
    public Iterator f665e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ x1 f666f;

    public c2(x1 x1Var) {
        this.f666f = x1Var;
    }

    public final Iterator a() {
        if (this.f665e == null) {
            this.f665e = this.f666f.f809e.entrySet().iterator();
        }
        return this.f665e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5 = this.c + 1;
        x1 x1Var = this.f666f;
        if (i5 < x1Var.f808d.size()) {
            return true;
        }
        if (!x1Var.f809e.isEmpty() && a().hasNext()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next;
        this.f664d = true;
        int i5 = this.c + 1;
        this.c = i5;
        x1 x1Var = this.f666f;
        if (i5 < x1Var.f808d.size()) {
            next = x1Var.f808d.get(this.c);
        } else {
            next = a().next();
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f664d) {
            this.f664d = false;
            int i5 = x1.f807i;
            x1 x1Var = this.f666f;
            x1Var.b();
            if (this.c < x1Var.f808d.size()) {
                int i6 = this.c;
                this.c = i6 - 1;
                x1Var.n(i6);
                return;
            }
            a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
