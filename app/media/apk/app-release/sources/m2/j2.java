package m2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j2 {
    public static final j2 c;

    /* renamed from: d  reason: collision with root package name */
    public static final j2 f2006d;

    /* renamed from: e  reason: collision with root package name */
    public static final j2 f2007e;

    /* renamed from: f  reason: collision with root package name */
    public static final j2 f2008f;

    /* renamed from: g  reason: collision with root package name */
    public static final j2 f2009g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ j2[] f2010h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, m2.j2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, m2.j2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, m2.j2] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, m2.j2] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, m2.j2] */
    static {
        ?? r02 = new Enum("UPDATE", 0);
        c = r02;
        ?? r12 = new Enum("DELETE", 1);
        f2006d = r12;
        ?? r32 = new Enum("VERIFY", 2);
        f2007e = r32;
        ?? r5 = new Enum("TRANSFORM", 3);
        f2008f = r5;
        ?? r7 = new Enum("OPERATION_NOT_SET", 4);
        f2009g = r7;
        f2010h = new j2[]{r02, r12, r32, r5, r7};
    }

    public static j2 valueOf(String str) {
        return (j2) Enum.valueOf(j2.class, str);
    }

    public static j2[] values() {
        return (j2[]) f2010h.clone();
    }
}
