package v0;

import java.util.Random;
/* loaded from: classes.dex */
public final class i extends ThreadLocal {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3132a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f3132a) {
            case 0:
                return 0L;
            default:
                return new Random();
        }
    }
}
