package io.flutter.view;

import android.view.View;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final View f1806a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1807b;

    public m(View view, int i5) {
        this.f1806a = view;
        this.f1807b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return this.f1807b == mVar.f1807b && this.f1806a.equals(mVar.f1806a);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f1806a.hashCode() + 31) * 31) + this.f1807b;
    }
}
