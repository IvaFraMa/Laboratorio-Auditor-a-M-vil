package io.flutter.plugin.platform;

import android.view.View;
/* loaded from: classes.dex */
public final class e implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f1648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f1649b;

    public e(f fVar, View view) {
        this.f1649b = fVar;
        this.f1648a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i5) {
        this.f1648a.post(new z1.o(i5, 1, this));
    }
}
