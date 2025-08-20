package x1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d0 {
    public static final d0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final d0 f3402d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ d0[] f3403e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [x1.d0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x1.d0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("ADDED", 0);
        c = r02;
        ?? r12 = new Enum("REMOVED", 1);
        f3402d = r12;
        f3403e = new d0[]{r02, r12};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f3403e.clone();
    }
}
