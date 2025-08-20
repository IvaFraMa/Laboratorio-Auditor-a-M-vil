package u1;
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public String f3050a = "firestore.googleapis.com";

    /* renamed from: b  reason: collision with root package name */
    public boolean f3051b = true;
    public v0 c;

    public final l0 a() {
        if (this.f3051b || !this.f3050a.equals("firestore.googleapis.com")) {
            return new l0(this);
        }
        throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
    }

    public final void b(v0 v0Var) {
        if (!(v0Var instanceof w0) && !(v0Var instanceof a1)) {
            throw new IllegalArgumentException("Only MemoryCacheSettings and PersistentCacheSettings are accepted");
        }
        this.c = v0Var;
    }
}
