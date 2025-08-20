package com.google.protobuf;
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f667a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f668b;

    static {
        Class<?> cls;
        boolean z5;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f667a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        f668b = z5;
    }

    public static boolean a() {
        return (f667a == null || f668b) ? false : true;
    }
}
