package io.flutter.plugin.editing;

import a3.w;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.l0;
import i3.n;
import i3.p;
import io.flutter.plugin.platform.o;
import o.k;
import z1.q;
/* loaded from: classes.dex */
public final class j implements e {

    /* renamed from: a  reason: collision with root package name */
    public final View f1624a;

    /* renamed from: b  reason: collision with root package name */
    public final InputMethodManager f1625b;
    public final AutofillManager c;

    /* renamed from: d  reason: collision with root package name */
    public final l0 f1626d;

    /* renamed from: e  reason: collision with root package name */
    public q f1627e = new q(i.c, 0);

    /* renamed from: f  reason: collision with root package name */
    public n f1628f;

    /* renamed from: g  reason: collision with root package name */
    public SparseArray f1629g;

    /* renamed from: h  reason: collision with root package name */
    public f f1630h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1631i;

    /* renamed from: j  reason: collision with root package name */
    public InputConnection f1632j;

    /* renamed from: k  reason: collision with root package name */
    public final o f1633k;

    /* renamed from: l  reason: collision with root package name */
    public Rect f1634l;

    /* renamed from: m  reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f1635m;

    /* renamed from: n  reason: collision with root package name */
    public p f1636n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1637o;

    public j(w wVar, l0 l0Var, l0 l0Var2, o oVar) {
        Object systemService;
        this.f1624a = wVar;
        this.f1630h = new f(wVar, null);
        this.f1625b = (InputMethodManager) wVar.getContext().getSystemService("input_method");
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            systemService = wVar.getContext().getSystemService(a3.a.h());
            this.c = a3.a.d(systemService);
        } else {
            this.c = null;
        }
        if (i5 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(wVar);
            this.f1635m = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
        }
        this.f1626d = l0Var;
        l0Var.f281b = new k(19, this);
        ((q.w) l0Var.f280a).d("TextInputClient.requestExistingInputState", null, null);
        this.f1633k = oVar;
        oVar.f1674f = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
        if (r7 == r0.f1530e) goto L42;
     */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.j.a(boolean):void");
    }

    public final void b(int i5) {
        q qVar = this.f1627e;
        Object obj = qVar.c;
        if ((((i) obj) == i.f1621e || ((i) obj) == i.f1622f) && qVar.f4529b == i5) {
            this.f1627e = new q(i.c, 0);
            d();
            View view = this.f1624a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f1625b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f1631i = false;
        }
    }

    public final void c() {
        this.f1633k.f1674f = null;
        this.f1626d.f281b = null;
        d();
        this.f1630h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f1635m;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        n nVar;
        q.w wVar;
        if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.c) != null && (nVar = this.f1628f) != null && (wVar = nVar.f1522j) != null && this.f1629g != null) {
            autofillManager.notifyViewExited(this.f1624a, ((String) wVar.f2501a).hashCode());
        }
    }

    public final void e(n nVar) {
        q.w wVar;
        AutofillValue forText;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (nVar == null || (wVar = nVar.f1522j) == null) {
            this.f1629g = null;
            return;
        }
        SparseArray sparseArray = new SparseArray();
        this.f1629g = sparseArray;
        n[] nVarArr = nVar.f1524l;
        if (nVarArr == null) {
            sparseArray.put(((String) wVar.f2501a).hashCode(), nVar);
            return;
        }
        for (n nVar2 : nVarArr) {
            q.w wVar2 = nVar2.f1522j;
            if (wVar2 != null) {
                this.f1629g.put(((String) wVar2.f2501a).hashCode(), nVar2);
                int hashCode = ((String) wVar2.f2501a).hashCode();
                forText = AutofillValue.forText(((p) wVar2.c).f1527a);
                this.c.notifyValueChanged(this.f1624a, hashCode, forText);
            }
        }
    }
}
