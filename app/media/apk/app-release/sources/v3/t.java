package v3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t {
    public static final t c;

    /* renamed from: d  reason: collision with root package name */
    public static final t f3270d;

    /* renamed from: e  reason: collision with root package name */
    public static final t f3271e;

    /* renamed from: f  reason: collision with root package name */
    public static final t f3272f;

    /* renamed from: g  reason: collision with root package name */
    public static final t f3273g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ t[] f3274h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, v3.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, v3.t] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, v3.t] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, v3.t] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, v3.t] */
    static {
        ?? r02 = new Enum("CONNECTING", 0);
        c = r02;
        ?? r12 = new Enum("READY", 1);
        f3270d = r12;
        ?? r32 = new Enum("TRANSIENT_FAILURE", 2);
        f3271e = r32;
        ?? r5 = new Enum("IDLE", 3);
        f3272f = r5;
        ?? r7 = new Enum("SHUTDOWN", 4);
        f3273g = r7;
        f3274h = new t[]{r02, r12, r32, r5, r7};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f3274h.clone();
    }
}
