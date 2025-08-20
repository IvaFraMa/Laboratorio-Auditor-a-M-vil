package u1;
/* loaded from: classes.dex */
public final class j0 extends l1.j {
    public final i0 c;

    public j0(String str, i0 i0Var) {
        super(str);
        if (str != null) {
            z3.d.x("A FirebaseFirestoreException should never be thrown for OK", i0Var != i0.f3031d, new Object[0]);
            this.c = i0Var;
            return;
        }
        throw new NullPointerException("Provided message must not be null.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(String str, i0 i0Var, Exception exc) {
        super(str, exc);
        t0.a.i("Detail message must not be empty", str);
        if (str == null) {
            throw new NullPointerException("Provided message must not be null.");
        }
        z3.d.x("A FirebaseFirestoreException should never be thrown for OK", i0Var != i0.f3031d, new Object[0]);
        if (i0Var == null) {
            throw new NullPointerException("Provided code must not be null.");
        }
        this.c = i0Var;
    }
}
