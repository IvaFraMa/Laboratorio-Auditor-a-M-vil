package u1;

import android.util.SparseArray;
/* loaded from: classes.dex */
public enum i0 {
    f3031d("OK"),
    f3032e("CANCELLED"),
    f3033f("UNKNOWN"),
    f3034g("INVALID_ARGUMENT"),
    f3035h("DEADLINE_EXCEEDED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF9("NOT_FOUND"),
    f3036i("ALREADY_EXISTS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF13("PERMISSION_DENIED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF15("RESOURCE_EXHAUSTED"),
    f3037j("FAILED_PRECONDITION"),
    f3038k("ABORTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("OUT_OF_RANGE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("UNIMPLEMENTED"),
    f3039l("INTERNAL"),
    f3040m("UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("DATA_LOSS"),
    f3041n("UNAUTHENTICATED");
    

    /* renamed from: o  reason: collision with root package name */
    public static final SparseArray f3042o;
    public final int c;

    static {
        i0[] values;
        SparseArray sparseArray = new SparseArray();
        for (i0 i0Var : values()) {
            i0 i0Var2 = (i0) sparseArray.get(i0Var.c);
            if (i0Var2 == null) {
                sparseArray.put(i0Var.c, i0Var);
            } else {
                throw new IllegalStateException("Code value duplication between " + i0Var2 + "&" + i0Var.name());
            }
        }
        f3042o = sparseArray;
    }

    i0(String str) {
        this.c = r2;
    }
}
