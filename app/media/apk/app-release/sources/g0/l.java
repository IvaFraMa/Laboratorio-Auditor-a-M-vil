package g0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import d0.o;
import g0.h;
import g0.j;
import g0.k;
import g0.l;
import h4.i;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
/* loaded from: classes.dex */
public final class l implements b {

    /* renamed from: a  reason: collision with root package name */
    public final SidecarInterface f1327a;

    /* renamed from: b  reason: collision with root package name */
    public final h f1328b;
    public final LinkedHashMap c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f1329d;

    /* renamed from: e  reason: collision with root package name */
    public k f1330e;

    public l(Context context) {
        h4.i.g(context, "context");
        SidecarInterface b6 = j.b(context);
        h hVar = new h();
        this.f1327a = b6;
        this.f1328b = hVar;
        this.c = new LinkedHashMap();
        this.f1329d = new LinkedHashMap();
    }

    public final SidecarInterface d() {
        return this.f1327a;
    }

    public final d0.o e(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        IBinder a6 = j.a(activity);
        if (a6 == null) {
            return new d0.o(h4.o.c);
        }
        SidecarInterface sidecarInterface = this.f1327a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(a6) : null;
        if (sidecarInterface == null || (sidecarDeviceState = sidecarInterface.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f1328b.e(windowLayoutInfo, sidecarDeviceState);
    }

    public final void f(Activity activity) {
        boolean z5;
        h4.i.g(activity, "activity");
        IBinder a6 = j.a(activity);
        if (a6 == null) {
            return;
        }
        SidecarInterface sidecarInterface = this.f1327a;
        if (sidecarInterface != null) {
            sidecarInterface.onWindowLayoutChangeListenerRemoved(a6);
        }
        LinkedHashMap linkedHashMap = this.f1329d;
        if (((n.a) linkedHashMap.get(activity)) != null) {
            linkedHashMap.remove(activity);
        }
        k kVar = this.f1330e;
        if (kVar != null) {
            kVar.b(activity);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        if (linkedHashMap2.size() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        linkedHashMap2.remove(a6);
        if (z5 && sidecarInterface != null) {
            sidecarInterface.onDeviceStateListenersChanged(true);
        }
    }

    public final void g(IBinder iBinder, Activity activity) {
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface = this.f1327a;
        if (sidecarInterface != null) {
            sidecarInterface.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && sidecarInterface != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        k kVar = this.f1330e;
        if (kVar != null) {
            kVar.a(activity, e(activity));
        }
        this.f1329d.get(activity);
    }

    public final void h(m mVar) {
        this.f1330e = new k(mVar);
        SidecarInterface sidecarInterface = this.f1327a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f1328b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
                    LinkedHashMap linkedHashMap;
                    k kVar;
                    h hVar;
                    SidecarInterface d6;
                    i.g(sidecarDeviceState, "newDeviceState");
                    linkedHashMap = l.this.c;
                    Collection<Activity> values = linkedHashMap.values();
                    l lVar = l.this;
                    for (Activity activity : values) {
                        IBinder a6 = j.a(activity);
                        SidecarWindowLayoutInfo sidecarWindowLayoutInfo = null;
                        if (a6 != null && (d6 = lVar.d()) != null) {
                            sidecarWindowLayoutInfo = d6.getWindowLayoutInfo(a6);
                        }
                        kVar = lVar.f1330e;
                        if (kVar != null) {
                            hVar = lVar.f1328b;
                            kVar.a(activity, hVar.e(sidecarWindowLayoutInfo, sidecarDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
                    LinkedHashMap linkedHashMap;
                    h hVar;
                    SidecarDeviceState sidecarDeviceState;
                    k kVar;
                    i.g(iBinder, "windowToken");
                    i.g(sidecarWindowLayoutInfo, "newLayout");
                    linkedHashMap = l.this.c;
                    Activity activity = (Activity) linkedHashMap.get(iBinder);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    hVar = l.this.f1328b;
                    SidecarInterface d6 = l.this.d();
                    if (d6 == null || (sidecarDeviceState = d6.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    o e6 = hVar.e(sidecarWindowLayoutInfo, sidecarDeviceState);
                    kVar = l.this.f1330e;
                    if (kVar != null) {
                        kVar.a(activity, e6);
                    }
                }
            }));
        }
    }

    public final boolean i() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f1327a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!h4.i.b(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f1327a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f1327a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f1327a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!h4.i.b(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f1327a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!h4.i.b(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f1327a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!h4.i.b(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object invoke = SidecarDeviceState.class.getMethod("getPosture", new Class[0]).invoke(sidecarDeviceState, new Object[0]);
                h4.i.e(invoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) invoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            h4.i.f(rect, "displayFeature.rect");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object invoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", new Class[0]).invoke(sidecarWindowLayoutInfo, new Object[0]);
                h4.i.e(invoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (!h4.i.b(arrayList, (List) invoke2)) {
                    throw new Exception("Invalid display feature getter/setter");
                }
            }
            return true;
        } catch (Throwable unused3) {
            return false;
        }
    }
}
