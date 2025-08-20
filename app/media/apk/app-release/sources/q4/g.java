package q4;
/* loaded from: classes.dex */
public abstract class g extends b implements f, u4.c {

    /* renamed from: i  reason: collision with root package name */
    public final int f2594i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2595j;

    public g() {
        super(a.c, z4.e.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", true);
        this.f2594i = 2;
        this.f2595j = 0;
    }

    @Override // q4.b
    public final u4.a b() {
        n.f2598a.getClass();
        return this;
    }

    @Override // q4.f
    public final int d() {
        return this.f2594i;
    }

    /* renamed from: e */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f2587f.equals(gVar.f2587f) && this.f2588g.equals(gVar.f2588g) && this.f2595j == gVar.f2595j && this.f2594i == gVar.f2594i && h4.i.b(this.f2585d, gVar.f2585d) && h4.i.b(c(), gVar.c())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof u4.c)) {
            return false;
        } else {
            u4.a aVar = this.c;
            if (aVar == null) {
                b();
                this.c = this;
                aVar = this;
            }
            return obj.equals(aVar);
        }
    }

    /* renamed from: f */
    public final int hashCode() {
        return this.f2588g.hashCode() + ((this.f2587f.hashCode() + (c() == null ? 0 : c().hashCode() * 31)) * 31);
    }

    /* renamed from: i */
    public final String toString() {
        u4.a aVar = this.c;
        if (aVar == null) {
            b();
            this.c = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f2587f;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return a2.l.n("function ", str, " (Kotlin reflection is not available)");
    }

    public g(int i5, Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, false);
        this.f2594i = i5;
        this.f2595j = 0;
    }
}
