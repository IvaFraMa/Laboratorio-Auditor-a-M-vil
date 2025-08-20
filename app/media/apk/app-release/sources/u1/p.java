package u1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p {
    public static final p c;

    /* renamed from: d  reason: collision with root package name */
    public static final p f3078d;

    /* renamed from: e  reason: collision with root package name */
    public static final p f3079e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ p[] f3080f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u1.p] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u1.p] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, u1.p] */
    static {
        ?? r02 = new Enum("NONE", 0);
        c = r02;
        ?? r12 = new Enum("ESTIMATE", 1);
        f3078d = r12;
        ?? r32 = new Enum("PREVIOUS", 2);
        f3079e = r32;
        f3080f = new p[]{r02, r12, r32};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f3080f.clone();
    }
}
