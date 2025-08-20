package d0;

import a3.w;
/* loaded from: classes.dex */
public final /* synthetic */ class m implements n.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f851a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f852b;

    public /* synthetic */ m(int i5, Object obj) {
        this.f851a = i5;
        this.f852b = obj;
    }

    @Override // n.a
    public final void accept(Object obj) {
        int i5 = this.f851a;
        Object obj2 = this.f852b;
        switch (i5) {
            case 0:
                ((z4.o) ((z4.p) obj2)).h((o) obj);
                return;
            default:
                ((w) obj2).setWindowInfoListenerDisplayFeatures((o) obj);
                return;
        }
    }
}
