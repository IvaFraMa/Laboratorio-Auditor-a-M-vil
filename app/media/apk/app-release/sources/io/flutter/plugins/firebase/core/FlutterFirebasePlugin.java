package io.flutter.plugins.firebase.core;

import f1.h;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    h didReinitializeFirebaseCore();

    h getPluginConstantsForFirebaseApp(l1.h hVar);
}
