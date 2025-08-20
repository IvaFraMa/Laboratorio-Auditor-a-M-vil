package e2;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f1058b;

    public /* synthetic */ a(Runnable runnable, int i5) {
        this.f1057a = i5;
        this.f1058b = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i5 = this.f1057a;
        Runnable runnable = this.f1058b;
        switch (i5) {
            case 0:
                runnable.run();
                return null;
            default:
                runnable.run();
                return null;
        }
    }
}
