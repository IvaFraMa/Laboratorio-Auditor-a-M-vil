package io.flutter.plugin.platform;

import android.app.Presentation;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private q rootView;
    private boolean startFocused;
    private final t state;
    private int viewId;

    public SingleViewPresentation(Context context, Display display, a aVar, t tVar, View.OnFocusChangeListener onFocusChangeListener, boolean z5) {
        super(new r(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = aVar;
        this.state = tVar;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z5;
    }

    public t detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        q qVar = this.rootView;
        if (qVar != null) {
            qVar.removeAllViews();
        }
        return this.state;
    }

    public g getView() {
        return this.state.f1697a;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        t tVar = this.state;
        if (tVar.c == null) {
            tVar.c = new p(getContext());
        }
        if (this.state.f1698b == null) {
            t tVar2 = this.state;
            tVar2.f1698b = new a0((WindowManager) getContext().getSystemService("window"), tVar2.c);
        }
        this.container = new FrameLayout(getContext());
        s sVar = new s(getContext(), this.state.f1698b, this.outerContext);
        z0.n nVar = ((s3.i) this.state.f1697a).f2731e;
        if (nVar.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) nVar.getContext()).setBaseContext(sVar);
        } else {
            Log.w(TAG, "Unexpected platform view context for view ID " + this.viewId + "; some functionality may not work correctly. When constructing a platform view in the factory, ensure that the view returned from PlatformViewFactory#create returns the provided context from getContext(). If you are unable to associate the view with that context, consider using Hybrid Composition instead.");
        }
        this.container.addView(nVar);
        q qVar = new q(getContext(), this.accessibilityEventsDelegate, nVar);
        this.rootView = qVar;
        qVar.addView(this.container);
        this.rootView.addView(this.state.c);
        nVar.setOnFocusChangeListener(this.focusChangeListener);
        this.rootView.setFocusableInTouchMode(true);
        if (this.startFocused) {
            nVar.requestFocus();
        } else {
            this.rootView.requestFocus();
        }
        setContentView(this.rootView);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, io.flutter.plugin.platform.t] */
    public SingleViewPresentation(Context context, Display display, g gVar, a aVar, int i5, View.OnFocusChangeListener onFocusChangeListener) {
        super(new r(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = aVar;
        this.viewId = i5;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        ?? obj = new Object();
        this.state = obj;
        obj.f1697a = gVar;
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }
}
