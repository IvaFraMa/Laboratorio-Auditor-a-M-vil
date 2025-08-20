package com.google.protobuf;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF2 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public class x2 {

    /* renamed from: e  reason: collision with root package name */
    public static final t2 f813e;

    /* renamed from: f  reason: collision with root package name */
    public static final u2 f814f;

    /* renamed from: g  reason: collision with root package name */
    public static final v2 f815g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ x2[] f816h;
    public final y2 c;

    /* renamed from: d  reason: collision with root package name */
    public final int f817d;
    /* JADX INFO: Fake field, exist only in values array */
    x2 EF0;
    /* JADX INFO: Fake field, exist only in values array */
    x2 EF1;
    /* JADX INFO: Fake field, exist only in values array */
    x2 EF2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.protobuf.v2, com.google.protobuf.x2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.protobuf.x2, com.google.protobuf.t2] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.protobuf.x2, com.google.protobuf.u2] */
    static {
        x2 x2Var = new x2("DOUBLE", 0, y2.f821g, 1);
        x2 x2Var2 = new x2("FLOAT", 1, y2.f820f, 5);
        y2 y2Var = y2.f819e;
        x2 x2Var3 = new x2("INT64", 2, y2Var, 0);
        x2 x2Var4 = new x2("UINT64", 3, y2Var, 0);
        y2 y2Var2 = y2.f818d;
        x2 x2Var5 = new x2("INT32", 4, y2Var2, 0);
        x2 x2Var6 = new x2("FIXED64", 5, y2Var, 1);
        x2 x2Var7 = new x2("FIXED32", 6, y2Var2, 5);
        x2 x2Var8 = new x2("BOOL", 7, y2.f822h, 0);
        ?? x2Var9 = new x2("STRING", 8, y2.f823i, 2);
        f813e = x2Var9;
        y2 y2Var3 = y2.f826l;
        ?? x2Var10 = new x2("GROUP", 9, y2Var3, 3);
        f814f = x2Var10;
        ?? x2Var11 = new x2("MESSAGE", 10, y2Var3, 2);
        f815g = x2Var11;
        f816h = new x2[]{x2Var, x2Var2, x2Var3, x2Var4, x2Var5, x2Var6, x2Var7, x2Var8, x2Var9, x2Var10, x2Var11, new x2("BYTES", 11, y2.f824j, 2), new x2("UINT32", 12, y2Var2, 0), new x2("ENUM", 13, y2.f825k, 0), new x2("SFIXED32", 14, y2Var2, 5), new x2("SFIXED64", 15, y2Var, 1), new x2("SINT32", 16, y2Var2, 0), new x2("SINT64", 17, y2Var, 0)};
    }

    public x2(String str, int i5, y2 y2Var, int i6) {
        this.c = y2Var;
        this.f817d = i6;
    }

    public static x2 valueOf(String str) {
        return (x2) Enum.valueOf(x2.class, str);
    }

    public static x2[] values() {
        return (x2[]) f816h.clone();
    }
}
