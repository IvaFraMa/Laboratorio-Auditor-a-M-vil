package g;
/* loaded from: classes.dex */
public final class a extends k {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1279d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1280e;

    public a(int i5, Object obj) {
        this.f1279d = i5;
        this.f1280e = obj;
    }

    @Override // g.k
    public final void b() {
        int i5 = this.f1279d;
        Object obj = this.f1280e;
        switch (i5) {
            case 0:
                ((b) obj).clear();
                return;
            default:
                ((c) obj).clear();
                return;
        }
    }

    @Override // g.k
    public final Object c(int i5, int i6) {
        int i7 = this.f1279d;
        Object obj = this.f1280e;
        switch (i7) {
            case 0:
                return ((b) obj).f1313d[(i5 << 1) + i6];
            default:
                return ((c) obj).f1288d[i5];
        }
    }

    @Override // g.k
    public final b d() {
        switch (this.f1279d) {
            case 0:
                return (b) this.f1280e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // g.k
    public final int e() {
        int i5 = this.f1279d;
        Object obj = this.f1280e;
        switch (i5) {
            case 0:
                return ((b) obj).f1314e;
            default:
                return ((c) obj).f1289e;
        }
    }

    @Override // g.k
    public final int f(Object obj) {
        int i5 = this.f1279d;
        Object obj2 = this.f1280e;
        switch (i5) {
            case 0:
                return ((b) obj2).d(obj);
            default:
                return ((c) obj2).indexOf(obj);
        }
    }

    @Override // g.k
    public final int i(Object obj) {
        int i5 = this.f1279d;
        Object obj2 = this.f1280e;
        switch (i5) {
            case 0:
                return ((b) obj2).f(obj);
            default:
                return ((c) obj2).indexOf(obj);
        }
    }

    @Override // g.k
    public final void j(Object obj, Object obj2) {
        int i5 = this.f1279d;
        Object obj3 = this.f1280e;
        switch (i5) {
            case 0:
                ((b) obj3).put(obj, obj2);
                return;
            default:
                ((c) obj3).add(obj);
                return;
        }
    }

    @Override // g.k
    public final void k(int i5) {
        int i6 = this.f1279d;
        Object obj = this.f1280e;
        switch (i6) {
            case 0:
                ((b) obj).g(i5);
                return;
            default:
                ((c) obj).j(i5);
                return;
        }
    }

    @Override // g.k
    public final Object l(int i5, Object obj) {
        switch (this.f1279d) {
            case 0:
                int i6 = (i5 << 1) + 1;
                Object[] objArr = ((b) this.f1280e).f1313d;
                Object obj2 = objArr[i6];
                objArr[i6] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
