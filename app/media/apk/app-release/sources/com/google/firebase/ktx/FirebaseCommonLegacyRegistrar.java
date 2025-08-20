package com.google.firebase.ktx;

import com.google.firebase.components.ComponentRegistrar;
import h4.i;
import java.util.List;
import p1.c;
import t0.a;
/* loaded from: classes.dex */
public final class FirebaseCommonLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        return i.q(a.q("fire-core-ktx", "21.0.0"));
    }
}
