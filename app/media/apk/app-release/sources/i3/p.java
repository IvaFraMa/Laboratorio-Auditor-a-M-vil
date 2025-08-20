package i3;

import org.json.JSONObject;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final String f1527a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1528b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1529d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1530e;

    public p(String str, int i5, int i6, int i7, int i8) {
        if (!(i5 == -1 && i6 == -1) && (i5 < 0 || i6 < 0)) {
            throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i5) + ", " + String.valueOf(i6) + ")");
        } else if (!(i7 == -1 && i8 == -1) && (i7 < 0 || i7 > i8)) {
            throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i7) + ", " + String.valueOf(i8) + ")");
        } else if (i8 > str.length()) {
            throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i7));
        } else if (i5 > str.length()) {
            throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i5));
        } else if (i6 > str.length()) {
            throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i6));
        } else {
            this.f1527a = str;
            this.f1528b = i5;
            this.c = i6;
            this.f1529d = i7;
            this.f1530e = i8;
        }
    }

    public static p a(JSONObject jSONObject) {
        return new p(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}
