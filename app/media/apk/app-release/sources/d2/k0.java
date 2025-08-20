package d2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k0 {
    public static final k0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final k0 f936d;

    /* renamed from: e  reason: collision with root package name */
    public static final k0 f937e;

    /* renamed from: f  reason: collision with root package name */
    public static final k0 f938f;

    /* renamed from: g  reason: collision with root package name */
    public static final k0 f939g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ k0[] f940h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d2.k0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d2.k0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, d2.k0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, d2.k0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, d2.k0] */
    static {
        ?? r02 = new Enum("NoChange", 0);
        c = r02;
        ?? r12 = new Enum("Added", 1);
        f936d = r12;
        ?? r32 = new Enum("Removed", 2);
        f937e = r32;
        ?? r5 = new Enum("Current", 3);
        f938f = r5;
        ?? r7 = new Enum("Reset", 4);
        f939g = r7;
        f940h = new k0[]{r02, r12, r32, r5, r7};
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f940h.clone();
    }
}
