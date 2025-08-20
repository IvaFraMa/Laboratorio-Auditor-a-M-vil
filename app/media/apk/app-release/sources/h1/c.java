package h1;

import java.util.Arrays;
/* loaded from: classes.dex */
public abstract class c extends v0.g {

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1378d;

    /* renamed from: e  reason: collision with root package name */
    public int f1379e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1380f;

    public final void t(int i5) {
        Object[] objArr = this.f1378d;
        if (objArr.length < i5) {
            this.f1378d = Arrays.copyOf(objArr, v0.g.c(objArr.length, i5));
        } else if (!this.f1380f) {
            return;
        } else {
            this.f1378d = (Object[]) objArr.clone();
        }
        this.f1380f = false;
    }
}
