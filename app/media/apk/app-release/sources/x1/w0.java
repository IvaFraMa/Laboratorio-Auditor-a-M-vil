package x1;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class w0 {

    /* renamed from: a  reason: collision with root package name */
    public final i0 f3550a;

    /* renamed from: b  reason: collision with root package name */
    public final a2.k f3551b;
    public final a2.k c;

    /* renamed from: d  reason: collision with root package name */
    public final List f3552d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3553e;

    /* renamed from: f  reason: collision with root package name */
    public final r1.g f3554f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3555g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3556h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f3557i;

    public w0(i0 i0Var, a2.k kVar, a2.k kVar2, ArrayList arrayList, boolean z5, r1.g gVar, boolean z6, boolean z7, boolean z8) {
        this.f3550a = i0Var;
        this.f3551b = kVar;
        this.c = kVar2;
        this.f3552d = arrayList;
        this.f3553e = z5;
        this.f3554f = gVar;
        this.f3555g = z6;
        this.f3556h = z7;
        this.f3557i = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            if (this.f3553e == w0Var.f3553e && this.f3555g == w0Var.f3555g && this.f3556h == w0Var.f3556h && this.f3550a.equals(w0Var.f3550a) && this.f3554f.equals(w0Var.f3554f) && this.f3551b.equals(w0Var.f3551b) && this.c.equals(w0Var.c) && this.f3557i == w0Var.f3557i) {
                return this.f3552d.equals(w0Var.f3552d);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f3551b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.f3552d.hashCode();
        return ((((((((this.f3554f.c.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f3550a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + (this.f3553e ? 1 : 0)) * 31) + (this.f3555g ? 1 : 0)) * 31) + (this.f3556h ? 1 : 0)) * 31) + (this.f3557i ? 1 : 0);
    }

    public final String toString() {
        return "ViewSnapshot(" + this.f3550a + ", " + this.f3551b + ", " + this.c + ", " + this.f3552d + ", isFromCache=" + this.f3553e + ", mutatedKeys=" + this.f3554f.c.size() + ", didSyncStateChange=" + this.f3555g + ", excludesMetadataChanges=" + this.f3556h + ", hasCachedResults=" + this.f3557i + ")";
    }
}
