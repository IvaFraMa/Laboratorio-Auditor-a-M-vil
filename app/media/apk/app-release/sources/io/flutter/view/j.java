package io.flutter.view;

import android.content.ContentResolver;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.HashMap;
import q.w;
/* loaded from: classes.dex */
public final class j extends AccessibilityNodeProvider {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f1777z = 0;

    /* renamed from: a  reason: collision with root package name */
    public final View f1778a;

    /* renamed from: b  reason: collision with root package name */
    public final w f1779b;
    public final AccessibilityManager c;

    /* renamed from: d  reason: collision with root package name */
    public final AccessibilityViewEmbedder f1780d;

    /* renamed from: e  reason: collision with root package name */
    public final io.flutter.plugin.platform.k f1781e;

    /* renamed from: f  reason: collision with root package name */
    public final ContentResolver f1782f;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f1783g;

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f1784h;

    /* renamed from: i  reason: collision with root package name */
    public g f1785i;

    /* renamed from: j  reason: collision with root package name */
    public Integer f1786j;

    /* renamed from: k  reason: collision with root package name */
    public Integer f1787k;

    /* renamed from: l  reason: collision with root package name */
    public int f1788l;

    /* renamed from: m  reason: collision with root package name */
    public g f1789m;

    /* renamed from: n  reason: collision with root package name */
    public g f1790n;

    /* renamed from: o  reason: collision with root package name */
    public g f1791o;
    public final ArrayList p;

    /* renamed from: q  reason: collision with root package name */
    public int f1792q;

    /* renamed from: r  reason: collision with root package name */
    public Integer f1793r;

    /* renamed from: s  reason: collision with root package name */
    public l0.j f1794s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1795t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f1796u;

    /* renamed from: v  reason: collision with root package name */
    public final o.k f1797v;

    /* renamed from: w  reason: collision with root package name */
    public final b f1798w;

    /* renamed from: x  reason: collision with root package name */
    public final c f1799x;

    /* renamed from: y  reason: collision with root package name */
    public final a3.u f1800y;

    public j(a3.w wVar, w wVar2, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.o oVar) {
        int i5;
        int i6;
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(wVar, 65536);
        this.f1783g = new HashMap();
        this.f1784h = new HashMap();
        this.f1788l = 0;
        this.p = new ArrayList();
        this.f1792q = 0;
        this.f1793r = 0;
        this.f1795t = false;
        this.f1796u = false;
        this.f1797v = new o.k(23, this);
        b bVar = new b(this);
        this.f1798w = bVar;
        a3.u uVar = new a3.u(this, new Handler(), 1);
        this.f1800y = uVar;
        this.f1778a = wVar;
        this.f1779b = wVar2;
        this.c = accessibilityManager;
        this.f1782f = contentResolver;
        this.f1780d = accessibilityViewEmbedder;
        this.f1781e = oVar;
        bVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(bVar);
        c cVar = new c(this, accessibilityManager);
        this.f1799x = cVar;
        cVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(cVar);
        uVar.onChange(false);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, uVar);
        if (Build.VERSION.SDK_INT >= 31 && wVar.getResources() != null) {
            i5 = wVar.getResources().getConfiguration().fontWeightAdjustment;
            if (i5 != Integer.MAX_VALUE && i5 >= 300) {
                i6 = this.f1788l | 8;
            } else {
                i6 = this.f1788l & (-9);
            }
            this.f1788l = i6;
            ((FlutterJNI) wVar2.f2502b).setAccessibilityFeatures(this.f1788l);
        }
        oVar.f1676h.f1638a = this;
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f1780d;
        if (accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) && (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) != null) {
            int eventType = accessibilityEvent.getEventType();
            if (eventType == 8) {
                this.f1787k = recordFlutterId;
                this.f1789m = null;
                return true;
            } else if (eventType == 128) {
                this.f1791o = null;
                return true;
            } else if (eventType == 32768) {
                this.f1786j = recordFlutterId;
                this.f1785i = null;
                return true;
            } else if (eventType != 65536) {
                return true;
            } else {
                this.f1787k = null;
                this.f1786j = null;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, io.flutter.view.e] */
    public final e b(int i5) {
        HashMap hashMap = this.f1784h;
        e eVar = (e) hashMap.get(Integer.valueOf(i5));
        if (eVar == null) {
            ?? obj = new Object();
            obj.c = -1;
            obj.f1747b = i5;
            obj.f1746a = 267386881 + i5;
            hashMap.put(Integer.valueOf(i5), obj);
            return obj;
        }
        return eVar;
    }

    public final g c(int i5) {
        HashMap hashMap = this.f1783g;
        g gVar = (g) hashMap.get(Integer.valueOf(i5));
        if (gVar == null) {
            g gVar2 = new g(this);
            gVar2.f1752b = i5;
            hashMap.put(Integer.valueOf(i5), gVar2);
            return gVar2;
        }
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0256, code lost:
        if (r5.h(24) != false) goto L281;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0458  */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.accessibility.AccessibilityNodeInfo createAccessibilityNodeInfo(int r19) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.j.createAccessibilityNodeInfo(int):android.view.accessibility.AccessibilityNodeInfo");
    }

    public final AccessibilityEvent d(int i5, int i6) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i6);
        View view = this.f1778a;
        obtain.setPackageName(view.getContext().getPackageName());
        obtain.setSource(view, i5);
        return obtain;
    }

    public final boolean e(MotionEvent motionEvent, boolean z5) {
        g i5;
        if (!this.c.isTouchExplorationEnabled()) {
            return false;
        }
        HashMap hashMap = this.f1783g;
        if (hashMap.isEmpty()) {
            return false;
        }
        g i6 = ((g) hashMap.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z5);
        if (i6 != null && i6.f1758i != -1) {
            if (z5) {
                return false;
            }
            return this.f1780d.onAccessibilityHoverEvent(i6.f1752b, motionEvent);
        }
        if (motionEvent.getAction() != 9 && motionEvent.getAction() != 7) {
            if (motionEvent.getAction() == 10) {
                g gVar = this.f1791o;
                if (gVar != null) {
                    g(gVar.f1752b, 256);
                    this.f1791o = null;
                }
            } else {
                motionEvent.toString();
                return false;
            }
        } else {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            if (!hashMap.isEmpty() && (i5 = ((g) hashMap.get(0)).i(new float[]{x5, y5, 0.0f, 1.0f}, z5)) != this.f1791o) {
                if (i5 != null) {
                    g(i5.f1752b, 128);
                }
                g gVar2 = this.f1791o;
                if (gVar2 != null) {
                    g(gVar2.f1752b, 256);
                }
                this.f1791o = i5;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
        if (r13.find() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
        r13 = r13.start(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
        if (r13.find() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0145, code lost:
        if (io.flutter.view.g.a(r17, r4) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0147, code lost:
        r5.b(r18, r4, java.lang.Boolean.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014e, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0157, code lost:
        if (io.flutter.view.g.a(r17, r4) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0162, code lost:
        if (io.flutter.view.g.a(r17, r4) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x016d, code lost:
        if (io.flutter.view.g.a(r17, r4) != false) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(io.flutter.view.g r17, int r18, android.os.Bundle r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.j.f(io.flutter.view.g, int, android.os.Bundle, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0014, code lost:
        if (r2 != null) goto L13;
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.accessibility.AccessibilityNodeInfo findFocus(int r2) {
        /*
            r1 = this;
            r0 = 1
            if (r2 == r0) goto L7
            r0 = 2
            if (r2 == r0) goto L1f
            goto L2f
        L7:
            io.flutter.view.g r2 = r1.f1789m
            if (r2 == 0) goto L12
            int r2 = r2.f1752b
            android.view.accessibility.AccessibilityNodeInfo r2 = r1.createAccessibilityNodeInfo(r2)
            return r2
        L12:
            java.lang.Integer r2 = r1.f1787k
            if (r2 == 0) goto L1f
        L16:
            int r2 = r2.intValue()
            android.view.accessibility.AccessibilityNodeInfo r2 = r1.createAccessibilityNodeInfo(r2)
            return r2
        L1f:
            io.flutter.view.g r2 = r1.f1785i
            if (r2 == 0) goto L2a
            int r2 = r2.f1752b
            android.view.accessibility.AccessibilityNodeInfo r2 = r1.createAccessibilityNodeInfo(r2)
            return r2
        L2a:
            java.lang.Integer r2 = r1.f1786j
            if (r2 == 0) goto L2f
            goto L16
        L2f:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.j.findFocus(int):android.view.accessibility.AccessibilityNodeInfo");
    }

    public final void g(int i5, int i6) {
        if (this.c.isEnabled()) {
            h(d(i5, i6));
        }
    }

    public final void h(AccessibilityEvent accessibilityEvent) {
        if (this.c.isEnabled()) {
            View view = this.f1778a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void i(boolean z5) {
        int i5;
        if (this.f1795t == z5) {
            return;
        }
        this.f1795t = z5;
        if (z5) {
            i5 = this.f1788l | 1;
        } else {
            i5 = this.f1788l & (-2);
        }
        this.f1788l = i5;
        ((FlutterJNI) this.f1779b.f2502b).setAccessibilityFeatures(this.f1788l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0011, code lost:
        if (r0 != null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(io.flutter.view.g r3) {
        /*
            r2 = this;
            int r0 = r3.f1759j
            if (r0 <= 0) goto L2a
            io.flutter.view.g r0 = r2.f1785i
            r1 = 0
            if (r0 == 0) goto L14
        L9:
            io.flutter.view.g r0 = r0.O
            if (r0 == 0) goto L10
            if (r0 != r3) goto L9
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L14
            goto L28
        L14:
            io.flutter.view.g r3 = r2.f1785i
            if (r3 == 0) goto L28
        L18:
            io.flutter.view.g r3 = r3.O
            if (r3 == 0) goto L25
            r0 = 19
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto L18
            r1 = r3
        L25:
            if (r1 == 0) goto L28
            goto L2a
        L28:
            r3 = 1
            goto L2b
        L2a:
            r3 = 0
        L2b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.j.j(io.flutter.view.g):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0211, code lost:
        r5 = r5.getWindow().getAttributes().layoutInDisplayCutoutMode;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0224, code lost:
        r5 = r14.getRootWindowInsets();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(java.nio.ByteBuffer r17, java.lang.String[] r18, java.nio.ByteBuffer[] r19) {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.j.k(java.nio.ByteBuffer, java.lang.String[], java.nio.ByteBuffer[]):void");
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i5, int i6, Bundle bundle) {
        int i7;
        String str;
        if (i5 >= 65536) {
            boolean performAction = this.f1780d.performAction(i5, i6, bundle);
            if (performAction && i6 == 128) {
                this.f1786j = null;
            }
            return performAction;
        }
        HashMap hashMap = this.f1783g;
        g gVar = (g) hashMap.get(Integer.valueOf(i5));
        if (gVar == null) {
            return false;
        }
        d dVar = d.f1730j;
        d dVar2 = d.f1731k;
        w wVar = this.f1779b;
        switch (i6) {
            case 16:
                wVar.a(i5, d.f1724d);
                return true;
            case 32:
                wVar.a(i5, d.f1725e);
                return true;
            case 64:
                if (this.f1785i == null) {
                    this.f1778a.invalidate();
                }
                this.f1785i = gVar;
                wVar.a(i5, d.f1738s);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("type", "didGainFocus");
                hashMap2.put("nodeId", Integer.valueOf(gVar.f1752b));
                ((w) wVar.f2501a).h(hashMap2, null);
                g(i5, 32768);
                if (g.a(gVar, dVar) || g.a(gVar, dVar2)) {
                    g(i5, 4);
                }
                return true;
            case 128:
                g gVar2 = this.f1785i;
                if (gVar2 != null && gVar2.f1752b == i5) {
                    this.f1785i = null;
                }
                Integer num = this.f1786j;
                if (num != null && num.intValue() == i5) {
                    this.f1786j = null;
                }
                wVar.a(i5, d.f1739t);
                g(i5, 65536);
                return true;
            case 256:
                return f(gVar, i5, bundle, true);
            case 512:
                return f(gVar, i5, bundle, false);
            case 4096:
                d dVar3 = d.f1728h;
                if (!g.a(gVar, dVar3)) {
                    dVar3 = d.f1726f;
                    if (!g.a(gVar, dVar3)) {
                        if (!g.a(gVar, dVar)) {
                            return false;
                        }
                        gVar.f1766r = gVar.f1768t;
                        gVar.f1767s = gVar.f1769u;
                        g(i5, 4);
                        wVar.a(i5, dVar);
                        return true;
                    }
                }
                wVar.a(i5, dVar3);
                return true;
            case 8192:
                d dVar4 = d.f1729i;
                if (!g.a(gVar, dVar4)) {
                    dVar4 = d.f1727g;
                    if (!g.a(gVar, dVar4)) {
                        if (!g.a(gVar, dVar2)) {
                            return false;
                        }
                        gVar.f1766r = gVar.f1770v;
                        gVar.f1767s = gVar.f1771w;
                        g(i5, 4);
                        wVar.a(i5, dVar2);
                        return true;
                    }
                }
                wVar.a(i5, dVar4);
                return true;
            case 16384:
                wVar.a(i5, d.p);
                return true;
            case 32768:
                wVar.a(i5, d.f1737r);
                return true;
            case 65536:
                wVar.a(i5, d.f1736q);
                return true;
            case 131072:
                HashMap hashMap3 = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    hashMap3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    i7 = bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT");
                } else {
                    hashMap3.put("base", Integer.valueOf(gVar.f1757h));
                    i7 = gVar.f1757h;
                }
                hashMap3.put("extent", Integer.valueOf(i7));
                wVar.b(i5, d.f1735o, hashMap3);
                g gVar3 = (g) hashMap.get(Integer.valueOf(i5));
                gVar3.f1756g = ((Integer) hashMap3.get("base")).intValue();
                gVar3.f1757h = ((Integer) hashMap3.get("extent")).intValue();
                return true;
            case 1048576:
                wVar.a(i5, d.f1741v);
                return true;
            case 2097152:
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) {
                    str = bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                } else {
                    str = "";
                }
                wVar.b(i5, d.f1744y, str);
                gVar.f1766r = str;
                gVar.f1767s = null;
                return true;
            case 16908342:
                wVar.a(i5, d.f1732l);
                return true;
            default:
                e eVar = (e) this.f1784h.get(Integer.valueOf(i6 - 267386881));
                if (eVar == null) {
                    return false;
                }
                wVar.b(i5, d.f1740u, Integer.valueOf(eVar.f1747b));
                return true;
        }
    }
}
