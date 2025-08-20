package u1;

import com.google.protobuf.k2;
import com.google.protobuf.u1;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class f1 implements Iterator {
    public final /* synthetic */ int c = 2;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3017d;

    /* renamed from: e  reason: collision with root package name */
    public Iterable f3018e;

    public f1(com.google.protobuf.n nVar) {
        com.google.protobuf.l lVar;
        if (nVar instanceof u1) {
            u1 u1Var = (u1) nVar;
            ArrayDeque arrayDeque = new ArrayDeque(u1Var.f799j);
            this.f3017d = arrayDeque;
            arrayDeque.push(u1Var);
            lVar = a(u1Var.f796g);
        } else {
            this.f3017d = null;
            lVar = (com.google.protobuf.l) nVar;
        }
        this.f3018e = lVar;
    }

    public final com.google.protobuf.l a(com.google.protobuf.n nVar) {
        while (nVar instanceof u1) {
            u1 u1Var = (u1) nVar;
            ((ArrayDeque) this.f3017d).push(u1Var);
            nVar = u1Var.f796g;
        }
        return (com.google.protobuf.l) nVar;
    }

    public final com.google.protobuf.l b() {
        com.google.protobuf.l lVar;
        Iterable iterable = this.f3018e;
        if (((com.google.protobuf.l) iterable) != null) {
            com.google.protobuf.l lVar2 = (com.google.protobuf.l) iterable;
            do {
                ArrayDeque arrayDeque = (ArrayDeque) this.f3017d;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    lVar = a(((u1) ((ArrayDeque) this.f3017d).pop()).f797h);
                } else {
                    lVar = null;
                    break;
                }
            } while (lVar.isEmpty());
            this.f3018e = lVar;
            return lVar2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.c) {
            case 0:
                return ((Iterator) this.f3017d).hasNext();
            case 1:
                if (((com.google.protobuf.l) this.f3018e) != null) {
                    return true;
                }
                return false;
            default:
                return ((Iterator) this.f3017d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.c) {
            case 0:
                g1 g1Var = (g1) this.f3018e;
                a2.g gVar = (a2.g) ((Iterator) this.f3017d).next();
                x1.w0 w0Var = g1Var.f3021d;
                a2.n nVar = (a2.n) gVar;
                return new q(g1Var.f3022e, nVar.f45b, gVar, w0Var.f3553e, w0Var.f3554f.c.f(nVar.f45b));
            case 1:
                return b();
            default:
                return (String) ((Iterator) this.f3017d).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.c) {
            case 0:
                throw new UnsupportedOperationException("QuerySnapshot does not support remove().");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ f1(com.google.protobuf.n nVar, int i5) {
        this(nVar);
    }

    public f1(k2 k2Var) {
        this.f3018e = k2Var;
        this.f3017d = k2Var.c.iterator();
    }

    public f1(g1 g1Var, r1.f fVar) {
        this.f3018e = g1Var;
        this.f3017d = fVar;
    }
}
