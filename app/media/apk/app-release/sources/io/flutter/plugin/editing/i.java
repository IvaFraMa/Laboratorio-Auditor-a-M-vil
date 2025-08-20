package io.flutter.plugin.editing;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {
    public static final i c;

    /* renamed from: d  reason: collision with root package name */
    public static final i f1620d;

    /* renamed from: e  reason: collision with root package name */
    public static final i f1621e;

    /* renamed from: f  reason: collision with root package name */
    public static final i f1622f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ i[] f1623g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, io.flutter.plugin.editing.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, io.flutter.plugin.editing.i] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, io.flutter.plugin.editing.i] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, io.flutter.plugin.editing.i] */
    static {
        ?? r02 = new Enum("NO_TARGET", 0);
        c = r02;
        ?? r12 = new Enum("FRAMEWORK_CLIENT", 1);
        f1620d = r12;
        ?? r32 = new Enum("VIRTUAL_DISPLAY_PLATFORM_VIEW", 2);
        f1621e = r32;
        ?? r5 = new Enum("PHYSICAL_DISPLAY_PLATFORM_VIEW", 3);
        f1622f = r5;
        f1623g = new i[]{r02, r12, r32, r5};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f1623g.clone();
    }
}
