package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements w.b {
    @Override // w.b
    public final List a() {
        return h4.o.c;
    }

    @Override // w.b
    public final Object b(Context context) {
        h4.i.g(context, "context");
        w.a c = w.a.c(context);
        h4.i.f(c, "getInstance(context)");
        if (c.f3340b.contains(ProcessLifecycleInitializer.class)) {
            if (!o.f282a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                h4.i.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new n());
            }
            b0 b0Var = b0.f253i;
            b0Var.getClass();
            b0Var.f257e = new Handler();
            b0Var.f258f.e(k.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            h4.i.e(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new z(b0Var));
            return b0Var;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
    }
}
