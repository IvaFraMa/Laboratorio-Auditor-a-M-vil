package v3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i0 {
    public static final i0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final i0 f3202d;

    /* renamed from: e  reason: collision with root package name */
    public static final i0 f3203e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ i0[] f3204f;
    /* JADX INFO: Fake field, exist only in values array */
    i0 EF0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, v3.i0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, v3.i0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, v3.i0] */
    static {
        Enum r02 = new Enum("CT_UNKNOWN", 0);
        ?? r12 = new Enum("CT_INFO", 1);
        c = r12;
        ?? r32 = new Enum("CT_WARNING", 2);
        f3202d = r32;
        ?? r5 = new Enum("CT_ERROR", 3);
        f3203e = r5;
        f3204f = new i0[]{r02, r12, r32, r5};
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f3204f.clone();
    }
}
