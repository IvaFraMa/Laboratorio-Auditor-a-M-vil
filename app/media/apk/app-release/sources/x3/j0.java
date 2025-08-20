package x3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j0 {
    public static final j0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final j0 f3788d;

    /* renamed from: e  reason: collision with root package name */
    public static final j0 f3789e;

    /* renamed from: f  reason: collision with root package name */
    public static final j0 f3790f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ j0[] f3791g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.j0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x3.j0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, x3.j0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, x3.j0] */
    static {
        ?? r02 = new Enum("PROCESSED", 0);
        c = r02;
        ?? r12 = new Enum("REFUSED", 1);
        f3788d = r12;
        ?? r32 = new Enum("DROPPED", 2);
        f3789e = r32;
        ?? r5 = new Enum("MISCARRIED", 3);
        f3790f = r5;
        f3791g = new j0[]{r02, r12, r32, r5};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f3791g.clone();
    }
}
