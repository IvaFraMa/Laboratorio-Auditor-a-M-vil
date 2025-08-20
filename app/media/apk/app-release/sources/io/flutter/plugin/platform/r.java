package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.inputmethod.InputMethodManager;
/* loaded from: classes.dex */
public final class r extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final InputMethodManager f1694a;

    public r(Context context, InputMethodManager inputMethodManager) {
        super(context);
        this.f1694a = inputMethodManager == null ? (InputMethodManager) context.getSystemService("input_method") : inputMethodManager;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDisplayContext(Display display) {
        return new r(super.createDisplayContext(display), this.f1694a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return "input_method".equals(str) ? this.f1694a : super.getSystemService(str);
    }
}
