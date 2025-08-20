package c2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {
    public static final f c;

    /* renamed from: d  reason: collision with root package name */
    public static final f f485d;

    /* renamed from: e  reason: collision with root package name */
    public static final f f486e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ f[] f487f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, c2.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, c2.f] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, c2.f] */
    static {
        ?? r02 = new Enum("QUERY", 0);
        c = r02;
        ?? r12 = new Enum("DOCUMENTS", 1);
        f485d = r12;
        ?? r32 = new Enum("TARGETTYPE_NOT_SET", 2);
        f486e = r32;
        f487f = new f[]{r02, r12, r32};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f487f.clone();
    }
}
