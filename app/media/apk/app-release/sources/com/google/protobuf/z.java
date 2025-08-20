package com.google.protobuf;
/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a  reason: collision with root package name */
    public static final y f828a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final y f829b;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.y, java.lang.Object] */
    static {
        y yVar;
        try {
            yVar = (y) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            yVar = null;
        }
        f829b = yVar;
    }
}
