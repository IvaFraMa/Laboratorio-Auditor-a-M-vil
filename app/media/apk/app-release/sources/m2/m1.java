package m2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m1 {
    public static final m1 c;

    /* renamed from: d  reason: collision with root package name */
    public static final m1 f2011d;

    /* renamed from: e  reason: collision with root package name */
    public static final m1 f2012e;

    /* renamed from: f  reason: collision with root package name */
    public static final m1 f2013f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ m1[] f2014g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, m2.m1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, m2.m1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, m2.m1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, m2.m1] */
    static {
        ?? r02 = new Enum("COMPOSITE_FILTER", 0);
        c = r02;
        ?? r12 = new Enum("FIELD_FILTER", 1);
        f2011d = r12;
        ?? r32 = new Enum("UNARY_FILTER", 2);
        f2012e = r32;
        ?? r5 = new Enum("FILTERTYPE_NOT_SET", 3);
        f2013f = r5;
        f2014g = new m1[]{r02, r12, r32, r5};
    }

    public static m1 valueOf(String str) {
        return (m1) Enum.valueOf(m1.class, str);
    }

    public static m1[] values() {
        return (m1[]) f2014g.clone();
    }
}
