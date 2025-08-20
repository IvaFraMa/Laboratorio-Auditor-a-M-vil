package a3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import x4.p0;
import x4.s0;
/* loaded from: classes.dex */
public final class w extends FrameLayout implements l3.a, g0 {

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ int f130y = 0;

    /* renamed from: a  reason: collision with root package name */
    public final n f131a;

    /* renamed from: b  reason: collision with root package name */
    public final p f132b;
    public l c;

    /* renamed from: d  reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.n f133d;

    /* renamed from: e  reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.n f134e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f135f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f136g;

    /* renamed from: h  reason: collision with root package name */
    public b3.c f137h;

    /* renamed from: i  reason: collision with root package name */
    public final HashSet f138i;

    /* renamed from: j  reason: collision with root package name */
    public f.e f139j;

    /* renamed from: k  reason: collision with root package name */
    public io.flutter.plugin.editing.j f140k;

    /* renamed from: l  reason: collision with root package name */
    public io.flutter.plugin.editing.g f141l;

    /* renamed from: m  reason: collision with root package name */
    public k3.a f142m;

    /* renamed from: n  reason: collision with root package name */
    public androidx.lifecycle.l0 f143n;

    /* renamed from: o  reason: collision with root package name */
    public b f144o;
    public io.flutter.view.j p;

    /* renamed from: q  reason: collision with root package name */
    public TextServicesManager f145q;

    /* renamed from: r  reason: collision with root package name */
    public o.k f146r;

    /* renamed from: s  reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.k f147s;

    /* renamed from: t  reason: collision with root package name */
    public final l0.j f148t;

    /* renamed from: u  reason: collision with root package name */
    public final u f149u;

    /* renamed from: v  reason: collision with root package name */
    public final f f150v;

    /* renamed from: w  reason: collision with root package name */
    public d0.m f151w;

    /* renamed from: x  reason: collision with root package name */
    public y f152x;

    /* JADX WARN: Type inference failed for: r3v7, types: [a3.y, java.lang.Object] */
    public w(e eVar, n nVar) {
        super(eVar, null);
        this.f135f = new HashSet();
        this.f138i = new HashSet();
        this.f147s = new io.flutter.embedding.engine.renderer.k();
        this.f148t = new l0.j(14, this);
        this.f149u = new u(this, new Handler(Looper.getMainLooper()), 0);
        this.f150v = new f(2, this);
        this.f152x = new Object();
        this.f131a = nVar;
        this.f133d = nVar;
        b();
    }

    public final void a() {
        SparseArray sparseArray;
        Objects.toString(this.f137h);
        if (!c()) {
            return;
        }
        Iterator it = this.f138i.iterator();
        if (!it.hasNext()) {
            getContext().getContentResolver().unregisterContentObserver(this.f149u);
            io.flutter.plugin.platform.o oVar = this.f137h.f439r;
            int i5 = 0;
            while (true) {
                SparseArray sparseArray2 = oVar.f1682n;
                if (i5 >= sparseArray2.size()) {
                    break;
                }
                oVar.f1672d.removeView((io.flutter.plugin.platform.j) sparseArray2.valueAt(i5));
                i5++;
            }
            int i6 = 0;
            while (true) {
                SparseArray sparseArray3 = oVar.f1680l;
                if (i6 >= sparseArray3.size()) {
                    break;
                }
                oVar.f1672d.removeView((f3.b) sparseArray3.valueAt(i6));
                i6++;
            }
            oVar.e();
            if (oVar.f1672d == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                int i7 = 0;
                while (true) {
                    sparseArray = oVar.f1681m;
                    if (i7 >= sparseArray.size()) {
                        break;
                    }
                    oVar.f1672d.removeView((View) sparseArray.valueAt(i7));
                    i7++;
                }
                sparseArray.clear();
            }
            oVar.f1672d = null;
            oVar.p = false;
            int i8 = 0;
            while (true) {
                SparseArray sparseArray4 = oVar.f1679k;
                if (i8 >= sparseArray4.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i8)).getClass();
                i8++;
            }
            this.f137h.f439r.f1676h.f1638a = null;
            io.flutter.view.j jVar = this.p;
            jVar.f1796u = true;
            ((io.flutter.plugin.platform.o) jVar.f1781e).f1676h.f1638a = null;
            jVar.f1794s = null;
            AccessibilityManager accessibilityManager = jVar.c;
            accessibilityManager.removeAccessibilityStateChangeListener(jVar.f1798w);
            accessibilityManager.removeTouchExplorationStateChangeListener(jVar.f1799x);
            jVar.f1782f.unregisterContentObserver(jVar.f1800y);
            q.w wVar = jVar.f1779b;
            wVar.c = null;
            ((FlutterJNI) wVar.f2502b).setAccessibilityDelegate(null);
            this.p = null;
            this.f140k.f1625b.restartInput(this);
            this.f140k.c();
            int size = ((HashSet) this.f143n.f281b).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + String.valueOf(size) + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.g gVar = this.f141l;
            if (gVar != null) {
                gVar.f1610a.f281b = null;
                SpellCheckerSession spellCheckerSession = gVar.c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            f.e eVar = this.f139j;
            if (eVar != null) {
                ((androidx.lifecycle.l0) eVar.c).f281b = null;
            }
            io.flutter.embedding.engine.renderer.l lVar = this.f137h.f425b;
            this.f136g = false;
            lVar.f1570a.removeIsDisplayingFlutterUiListener(this.f150v);
            lVar.g();
            lVar.f1570a.setSemanticsEnabled(false);
            io.flutter.embedding.engine.renderer.n nVar = this.f134e;
            if (nVar != null && this.f133d == this.c) {
                this.f133d = nVar;
            }
            this.f133d.c();
            l lVar2 = this.c;
            if (lVar2 != null) {
                lVar2.f111a.close();
                removeView(this.c);
                this.c = null;
            }
            this.f134e = null;
            this.f137h = null;
            return;
        }
        a2.l.u(it.next());
        throw null;
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        q.w wVar;
        q.w wVar2;
        CharSequence textValue;
        io.flutter.plugin.editing.j jVar = this.f140k;
        if (Build.VERSION.SDK_INT < 26) {
            jVar.getClass();
            return;
        }
        i3.n nVar = jVar.f1628f;
        if (nVar != null && jVar.f1629g != null && (wVar = nVar.f1522j) != null) {
            HashMap hashMap = new HashMap();
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                i3.n nVar2 = (i3.n) jVar.f1629g.get(sparseArray.keyAt(i5));
                if (nVar2 != null && (wVar2 = nVar2.f1522j) != null) {
                    textValue = a.e(sparseArray.valueAt(i5)).getTextValue();
                    String charSequence = textValue.toString();
                    i3.p pVar = new i3.p(charSequence, charSequence.length(), charSequence.length(), -1, -1);
                    if (((String) wVar2.f2501a).equals((String) wVar.f2501a)) {
                        jVar.f1630h.f(pVar);
                    } else {
                        hashMap.put((String) wVar2.f2501a, pVar);
                    }
                }
            }
            int i6 = jVar.f1627e.f4529b;
            androidx.lifecycle.l0 l0Var = jVar.f1626d;
            l0Var.getClass();
            String.valueOf(hashMap.size());
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                i3.p pVar2 = (i3.p) entry.getValue();
                hashMap2.put((String) entry.getKey(), androidx.lifecycle.l0.G(pVar2.f1527a, pVar2.f1528b, pVar2.c, -1, -1));
            }
            ((q.w) l0Var.f280a).d("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i6), hashMap2), null);
        }
    }

    public final void b() {
        View view = this.f131a;
        if (view == null && (view = this.f132b) == null) {
            view = this.c;
        }
        addView(view);
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    public final boolean c() {
        b3.c cVar = this.f137h;
        if (cVar != null && cVar.f425b == this.f133d.getAttachedRenderer()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        b3.c cVar = this.f137h;
        if (cVar != null) {
            io.flutter.plugin.platform.o oVar = cVar.f439r;
            if (view == null) {
                oVar.getClass();
                return false;
            }
            HashMap hashMap = oVar.f1678j;
            if (!hashMap.containsKey(view.getContext())) {
                return false;
            }
            View view2 = (View) hashMap.get(view.getContext());
            if (view2 == view) {
                return true;
            }
            return view2.checkInputConnectionProxy(view);
        }
        return super.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        if (r1 != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
    /* JADX WARN: Type inference failed for: r4v7, types: [a3.t, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.w.d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (c() && this.f143n.O(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f6 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.k kVar = this.f147s;
        kVar.f1554a = f6;
        kVar.p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.l lVar = this.f137h.f425b;
        lVar.getClass();
        if (kVar.f1555b > 0 && kVar.c > 0 && kVar.f1554a > 0.0f) {
            ArrayList arrayList = kVar.f1568q;
            arrayList.size();
            ArrayList arrayList2 = kVar.f1569r;
            arrayList2.size();
            int size = arrayList2.size() + arrayList.size();
            int[] iArr = new int[size * 4];
            int[] iArr2 = new int[size];
            int[] iArr3 = new int[size];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                io.flutter.embedding.engine.renderer.c cVar = (io.flutter.embedding.engine.renderer.c) arrayList.get(i5);
                int i6 = i5 * 4;
                Rect rect = cVar.f1539a;
                iArr[i6] = rect.left;
                iArr[i6 + 1] = rect.top;
                iArr[i6 + 2] = rect.right;
                iArr[i6 + 3] = rect.bottom;
                iArr2[i5] = q.c0.d(cVar.f1540b);
                iArr3[i5] = q.c0.d(cVar.c);
            }
            int size2 = arrayList.size() * 4;
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                io.flutter.embedding.engine.renderer.c cVar2 = (io.flutter.embedding.engine.renderer.c) arrayList2.get(i7);
                int i8 = (i7 * 4) + size2;
                Rect rect2 = cVar2.f1539a;
                iArr[i8] = rect2.left;
                iArr[i8 + 1] = rect2.top;
                iArr[i8 + 2] = rect2.right;
                iArr[i8 + 3] = rect2.bottom;
                iArr2[arrayList.size() + i7] = q.c0.d(cVar2.f1540b);
                iArr3[arrayList.size() + i7] = q.c0.d(cVar2.c);
            }
            lVar.f1570a.setViewportMetrics(kVar.f1554a, kVar.f1555b, kVar.c, kVar.f1556d, kVar.f1557e, kVar.f1558f, kVar.f1559g, kVar.f1560h, kVar.f1561i, kVar.f1562j, kVar.f1563k, kVar.f1564l, kVar.f1565m, kVar.f1566n, kVar.f1567o, kVar.p, iArr, iArr2, iArr3);
        }
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.j jVar = this.p;
        if (jVar != null && jVar.c.isEnabled()) {
            return this.p;
        }
        return null;
    }

    public b3.c getAttachedFlutterEngine() {
        return this.f137h;
    }

    public j3.f getBinaryMessenger() {
        return this.f137h.c;
    }

    public l getCurrentImageSurface() {
        return this.c;
    }

    public io.flutter.embedding.engine.renderer.k getViewportMetrics() {
        return this.f147s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x01b6, code lost:
        r1 = r16.getDisplayCutout();
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r16) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.w.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        o.k kVar;
        Executor cVar;
        super.onAttachedToWindow();
        try {
            d0.k kVar2 = d0.l.f850a;
            Context context = getContext();
            kVar2.getClass();
            kVar = new o.k(12, new c0.a(d0.k.a(context)));
        } catch (NoClassDefFoundError unused) {
            kVar = null;
        }
        this.f146r = kVar;
        Activity y5 = t0.a.y(getContext());
        o.k kVar3 = this.f146r;
        if (kVar3 != null && y5 != null) {
            this.f151w = new d0.m(1, this);
            Context context2 = getContext();
            if (Build.VERSION.SDK_INT >= 28) {
                cVar = j.d.a(context2);
            } else {
                cVar = new m.c(new Handler(context2.getMainLooper()));
            }
            d0.m mVar = this.f151w;
            c0.a aVar = (c0.a) kVar3.f2173b;
            aVar.getClass();
            h4.i.g(cVar, "executor");
            h4.i.g(mVar, "consumer");
            f.e eVar = (f.e) aVar.f481d;
            a5.c a6 = ((c0.a) ((d0.l) aVar.c)).a(y5);
            eVar.getClass();
            h4.i.g(a6, "flow");
            ReentrantLock reentrantLock = (ReentrantLock) eVar.f1222b;
            reentrantLock.lock();
            try {
                if (((Map) eVar.c).get(mVar) == null) {
                    i4.j k0Var = new x4.k0(cVar);
                    if (k0Var.p(x4.t.f4215d) == null) {
                        k0Var = h4.i.s(k0Var, new s0(null));
                    }
                    Map map = (Map) eVar.c;
                    b0.b bVar = new b0.b(a6, mVar, null);
                    i4.j l5 = h4.i.l(k0Var, i4.k.c, true);
                    d5.d dVar = x4.c0.f4176a;
                    if (l5 != dVar && l5.p(i4.f.c) == null) {
                        l5 = l5.q(dVar);
                    }
                    x4.a aVar2 = new x4.a(l5, true);
                    aVar2.Q(1, aVar2, bVar);
                    map.put(mVar, aVar2);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f137h != null) {
            this.f142m.b(configuration);
            d();
            t0.a.e(getContext(), this.f137h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00be  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r11) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.w.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        d0.m mVar;
        o.k kVar = this.f146r;
        if (kVar != null && (mVar = this.f151w) != null) {
            c0.a aVar = (c0.a) kVar.f2173b;
            aVar.getClass();
            f.e eVar = (f.e) aVar.f481d;
            eVar.getClass();
            ReentrantLock reentrantLock = (ReentrantLock) eVar.f1222b;
            reentrantLock.lock();
            try {
                p0 p0Var = (p0) ((Map) eVar.c).get(mVar);
                if (p0Var != null) {
                    p0Var.a(null);
                }
                p0 p0Var2 = (p0) ((Map) eVar.c).remove(mVar);
            } finally {
                reentrantLock.unlock();
            }
        }
        this.f151w = null;
        this.f146r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z5;
        if (c()) {
            b bVar = this.f144o;
            Context context = getContext();
            bVar.getClass();
            boolean isFromSource = motionEvent.isFromSource(2);
            if (motionEvent.getActionMasked() != 7 && motionEvent.getActionMasked() != 8) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (isFromSource && z5) {
                int b6 = b.b(motionEvent.getActionMasked());
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                bVar.a(motionEvent, motionEvent.getActionIndex(), b6, 0, b.f73f, allocateDirect, context);
                if (allocateDirect.position() % 288 == 0) {
                    bVar.f74a.f1570a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
                    return true;
                }
                throw new AssertionError("Packet position is not on field boundary.");
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onHoverEvent(motionEvent);
        }
        return this.p.e(motionEvent, false);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i5) {
        ViewStructure viewStructure2;
        CharSequence charSequence;
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i5);
        io.flutter.plugin.editing.j jVar = this.f140k;
        if (Build.VERSION.SDK_INT >= 26) {
            if (jVar.f1629g != null) {
                String str = (String) jVar.f1628f.f1522j.f2501a;
                AutofillId autofillId = viewStructure.getAutofillId();
                for (int i6 = 0; i6 < jVar.f1629g.size(); i6++) {
                    int keyAt = jVar.f1629g.keyAt(i6);
                    q.w wVar = ((i3.n) jVar.f1629g.valueAt(i6)).f1522j;
                    if (wVar != null) {
                        viewStructure.addChildCount(1);
                        ViewStructure newChild = viewStructure.newChild(i6);
                        newChild.setAutofillId(autofillId, keyAt);
                        String[] strArr = (String[]) wVar.f2502b;
                        if (strArr.length > 0) {
                            newChild.setAutofillHints(strArr);
                        }
                        newChild.setAutofillType(1);
                        newChild.setVisibility(0);
                        String str2 = (String) wVar.f2503d;
                        if (str2 != null) {
                            newChild.setHint(str2);
                        }
                        if (str.hashCode() == keyAt && (rect = jVar.f1634l) != null) {
                            viewStructure2 = newChild;
                            newChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), jVar.f1634l.height());
                            charSequence = jVar.f1630h;
                        } else {
                            viewStructure2 = newChild;
                            viewStructure2.setDimens(0, 0, 0, 0, 1, 1);
                            charSequence = ((i3.p) wVar.c).f1527a;
                        }
                        viewStructure2.setAutofillValue(AutofillValue.forText(charSequence));
                    }
                }
                return;
            }
            return;
        }
        jVar.getClass();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        io.flutter.embedding.engine.renderer.k kVar = this.f147s;
        kVar.f1555b = i5;
        kVar.c = i6;
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f144o.d(motionEvent, b.f73f);
        return true;
    }

    public void setDelegate(y yVar) {
        this.f152x = yVar;
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        io.flutter.embedding.engine.renderer.n nVar = this.f133d;
        if (nVar instanceof n) {
            ((n) nVar).setVisibility(i5);
        }
    }

    public void setWindowInfoListenerDisplayFeatures(d0.o oVar) {
        io.flutter.embedding.engine.renderer.c cVar;
        d0.c cVar2;
        int i5;
        List<d0.a> list = oVar.f857a;
        ArrayList arrayList = new ArrayList();
        for (d0.a aVar : list) {
            d0.g gVar = (d0.g) aVar;
            gVar.f841a.c().toString();
            int i6 = 1;
            if (aVar instanceof d0.e) {
                d0.g gVar2 = (d0.g) ((d0.e) aVar);
                a0.b bVar = gVar2.f841a;
                int b6 = bVar.b();
                d0.c cVar3 = d0.c.c;
                if (b6 != 0 && bVar.a() != 0) {
                    cVar2 = cVar3;
                } else {
                    cVar2 = d0.c.f835b;
                }
                if (cVar2 == cVar3) {
                    i5 = 3;
                } else {
                    i5 = 2;
                }
                d0.d dVar = d0.d.f837b;
                d0.d dVar2 = gVar2.c;
                if (dVar2 == dVar) {
                    i6 = 2;
                } else if (dVar2 == d0.d.c) {
                    i6 = 3;
                }
                cVar = new io.flutter.embedding.engine.renderer.c(gVar.f841a.c(), i5, i6);
            } else {
                cVar = new io.flutter.embedding.engine.renderer.c(gVar.f841a.c(), 1, 1);
            }
            arrayList.add(cVar);
        }
        ArrayList arrayList2 = this.f147s.f1568q;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [a3.y, java.lang.Object] */
    public w(e eVar, p pVar) {
        super(eVar, null);
        this.f135f = new HashSet();
        this.f138i = new HashSet();
        this.f147s = new io.flutter.embedding.engine.renderer.k();
        this.f148t = new l0.j(14, this);
        this.f149u = new u(this, new Handler(Looper.getMainLooper()), 0);
        this.f150v = new f(2, this);
        this.f152x = new Object();
        this.f132b = pVar;
        this.f133d = pVar;
        b();
    }
}
