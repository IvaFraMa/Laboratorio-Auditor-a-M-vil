package x1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t0 {
    public static final t0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final t0 f3529d;

    /* renamed from: e  reason: collision with root package name */
    public static final t0 f3530e;

    /* renamed from: f  reason: collision with root package name */
    public static final t0 f3531f;

    /* renamed from: g  reason: collision with root package name */
    public static final t0 f3532g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ t0[] f3533h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [x1.t0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x1.t0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [x1.t0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [x1.t0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v1, types: [x1.t0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Set", 0);
        c = r02;
        ?? r12 = new Enum("MergeSet", 1);
        f3529d = r12;
        ?? r32 = new Enum("Update", 2);
        f3530e = r32;
        ?? r5 = new Enum("Argument", 3);
        f3531f = r5;
        ?? r7 = new Enum("ArrayArgument", 4);
        f3532g = r7;
        f3533h = new t0[]{r02, r12, r32, r5, r7};
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) f3533h.clone();
    }
}
