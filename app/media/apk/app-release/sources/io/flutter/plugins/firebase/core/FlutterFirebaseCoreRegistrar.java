package io.flutter.plugins.firebase.core;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import p1.c;
import t0.a;
/* loaded from: classes.dex */
public class FlutterFirebaseCoreRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        return Collections.singletonList(a.q("flutter-fire-core", "3.13.0"));
    }
}
