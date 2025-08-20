package z1;
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4528a;

    /* renamed from: b  reason: collision with root package name */
    public int f4529b;
    public Object c;

    public q() {
        this.f4528a = 0;
    }

    public final String toString() {
        switch (this.f4528a) {
            case 1:
                return "ExistenceFilter{count=" + this.f4529b + ", unchangedNames=" + ((m2.k) this.c) + '}';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i5) {
        this();
        this.f4528a = 0;
    }

    public /* synthetic */ q(int i5, int i6, Object obj) {
        this.f4528a = i6;
        this.f4529b = i5;
        this.c = obj;
    }

    public q(io.flutter.plugin.editing.i iVar, int i5) {
        this.f4528a = 4;
        this.c = iVar;
        this.f4529b = i5;
    }
}
