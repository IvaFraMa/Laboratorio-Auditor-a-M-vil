package v3;
/* loaded from: classes.dex */
public enum v1 {
    f3282e("OK"),
    f3283f("CANCELLED"),
    f3284g("UNKNOWN"),
    f3285h("INVALID_ARGUMENT"),
    f3286i("DEADLINE_EXCEEDED"),
    f3287j("NOT_FOUND"),
    f3288k("ALREADY_EXISTS"),
    f3289l("PERMISSION_DENIED"),
    f3290m("RESOURCE_EXHAUSTED"),
    f3291n("FAILED_PRECONDITION"),
    f3292o("ABORTED"),
    p("OUT_OF_RANGE"),
    f3293q("UNIMPLEMENTED"),
    f3294r("INTERNAL"),
    f3295s("UNAVAILABLE"),
    f3296t("DATA_LOSS"),
    f3297u("UNAUTHENTICATED");
    
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f3299d;

    v1(String str) {
        this.c = r2;
        this.f3299d = Integer.toString(r2).getBytes(g1.c.f1340a);
    }

    public final y1 a() {
        return (y1) y1.f3314d.get(this.c);
    }
}
