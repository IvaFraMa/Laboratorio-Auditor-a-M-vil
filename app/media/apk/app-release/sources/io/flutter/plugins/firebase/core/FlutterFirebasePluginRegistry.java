package io.flutter.plugins.firebase.core;

import f1.h;
import f1.i;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import n3.d;
import n3.e;
import x4.x;
/* loaded from: classes.dex */
public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static h didReinitializeFirebaseCore() {
        i iVar = new i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new d(0, iVar));
        return iVar.f1234a;
    }

    public static h getPluginConstantsForFirebaseApp(l1.h hVar) {
        i iVar = new i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(hVar, 0, iVar));
        return iVar.f1234a;
    }

    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(i iVar) {
        try {
            for (Map.Entry<String, FlutterFirebasePlugin> entry : registeredPlugins.entrySet()) {
                x.a(entry.getValue().didReinitializeFirebaseCore());
            }
            iVar.b(null);
        } catch (Exception e6) {
            iVar.a(e6);
        }
    }

    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(l1.h hVar, i iVar) {
        try {
            Map<String, FlutterFirebasePlugin> map = registeredPlugins;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry<String, FlutterFirebasePlugin> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), x.a(entry.getValue().getPluginConstantsForFirebaseApp(hVar)));
            }
            iVar.b(hashMap);
        } catch (Exception e6) {
            iVar.a(e6);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        registeredPlugins.put(str, flutterFirebasePlugin);
    }
}
