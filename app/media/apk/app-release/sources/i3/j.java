package i3;

import android.util.Log;
/* loaded from: classes.dex */
public final class j implements j3.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1503a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1504b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, int i5, Object obj2) {
        this.f1503a = i5;
        this.c = obj;
        this.f1504b = obj2;
    }

    public final void a(String str, String str2, Object obj) {
        switch (this.f1503a) {
            case 0:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                return;
            default:
                ((j3.e) this.f1504b).a(((j3.p) ((b) this.c).f1467a.c).h(str, str2, obj));
                return;
        }
    }

    public final void b() {
        switch (this.f1503a) {
            case 0:
                return;
            default:
                ((j3.e) this.f1504b).a(null);
                return;
        }
    }

    public final void c(Object obj) {
        int i5 = this.f1503a;
        Object obj2 = this.c;
        Object obj3 = this.f1504b;
        switch (i5) {
            case 0:
                ((k) obj2).f1506b = (byte[]) obj3;
                return;
            default:
                ((j3.e) obj3).a(((j3.p) ((b) obj2).f1467a.c).d(obj));
                return;
        }
    }
}
