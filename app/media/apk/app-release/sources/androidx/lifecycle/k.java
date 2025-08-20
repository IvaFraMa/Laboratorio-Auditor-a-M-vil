package androidx.lifecycle;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {
    private static final /* synthetic */ k[] $VALUES;
    public static final i Companion;
    public static final k ON_ANY;
    public static final k ON_CREATE;
    public static final k ON_DESTROY;
    public static final k ON_PAUSE;
    public static final k ON_RESUME;
    public static final k ON_START;
    public static final k ON_STOP;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, androidx.lifecycle.k] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, androidx.lifecycle.i] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, androidx.lifecycle.k] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, androidx.lifecycle.k] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, androidx.lifecycle.k] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, androidx.lifecycle.k] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, androidx.lifecycle.k] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, androidx.lifecycle.k] */
    static {
        ?? r02 = new Enum("ON_CREATE", 0);
        ON_CREATE = r02;
        ?? r12 = new Enum("ON_START", 1);
        ON_START = r12;
        ?? r32 = new Enum("ON_RESUME", 2);
        ON_RESUME = r32;
        ?? r5 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r5;
        ?? r7 = new Enum("ON_STOP", 4);
        ON_STOP = r7;
        ?? r9 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r9;
        ?? r11 = new Enum("ON_ANY", 6);
        ON_ANY = r11;
        $VALUES = new k[]{r02, r12, r32, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }

    public final l a() {
        switch (j.f273a[ordinal()]) {
            case 1:
            case 2:
                return l.f276e;
            case 3:
            case 4:
                return l.f277f;
            case 5:
                return l.f278g;
            case 6:
                return l.c;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
