package com.google.protobuf;

import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: b  reason: collision with root package name */
    public static final z0 f658b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final h1 f659a;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.h1, com.google.protobuf.a1, java.lang.Object] */
    public b1() {
        h1 h1Var;
        h1[] h1VarArr = new h1[2];
        h1VarArr[0] = d0.f669a;
        try {
            h1Var = (h1) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            h1Var = f658b;
        }
        h1VarArr[1] = h1Var;
        ?? obj = new Object();
        obj.f651a = h1VarArr;
        Charset charset = o0.f724a;
        this.f659a = obj;
    }
}
