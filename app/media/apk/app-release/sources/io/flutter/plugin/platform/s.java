package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
/* loaded from: classes.dex */
public final class s extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final a0 f1695a;

    /* renamed from: b  reason: collision with root package name */
    public a0 f1696b;
    public final Context c;

    public s(Context context, a0 a0Var, Context context2) {
        super(context);
        this.f1695a = a0Var;
        this.c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("window".equals(str)) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (int i5 = 0; i5 < stackTrace.length && i5 < 11; i5++) {
                if (stackTrace[i5].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i5].getMethodName().equals("<init>")) {
                    return this.c.getSystemService(str);
                }
            }
            if (this.f1696b == null) {
                this.f1696b = this.f1695a;
            }
            return this.f1696b;
        }
        return super.getSystemService(str);
    }
}
