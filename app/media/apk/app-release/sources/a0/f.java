package a0;

import a2.l;
import android.util.Log;
import h4.o;
import java.util.ArrayList;
import q.c0;
/* loaded from: classes.dex */
public final class f extends h {

    /* renamed from: b  reason: collision with root package name */
    public final Object f9b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final String f10d;

    /* renamed from: e  reason: collision with root package name */
    public final g f11e;

    /* renamed from: f  reason: collision with root package name */
    public final int f12f;

    /* renamed from: g  reason: collision with root package name */
    public final k f13g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable, a0.k, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r7v1, types: [h4.o] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    public f(Object obj, String str, String str2, g gVar, int i5) {
        h4.i.g(obj, "value");
        h4.i.g(str, "tag");
        h4.i.g(gVar, "logger");
        l.r(i5, "verificationMode");
        this.f9b = obj;
        this.c = str;
        this.f10d = str2;
        this.f11e = gVar;
        this.f12f = i5;
        String b6 = h.b(obj, str2);
        h4.i.g(b6, "message");
        ?? exc = new Exception(b6);
        StackTraceElement[] stackTrace = exc.getStackTrace();
        h4.i.f(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length >= 0) {
            ?? r7 = o.c;
            if (length != 0) {
                int length2 = stackTrace.length;
                if (length >= length2) {
                    int length3 = stackTrace.length;
                    if (length3 != 0) {
                        r7 = length3 != 1 ? new ArrayList(new h4.f(stackTrace, false)) : h4.i.q(stackTrace[0]);
                    }
                } else if (length == 1) {
                    r7 = h4.i.q(stackTrace[length2 - 1]);
                } else {
                    r7 = new ArrayList(length);
                    for (int i6 = length2 - length; i6 < length2; i6++) {
                        r7.add(stackTrace[i6]);
                    }
                }
            }
            exc.setStackTrace((StackTraceElement[]) r7.toArray(new StackTraceElement[0]));
            this.f13g = exc;
            return;
        }
        throw new IllegalArgumentException(("Requested element count " + length + " is less than zero.").toString());
    }

    @Override // a0.h
    public final Object a() {
        int d6 = c0.d(this.f12f);
        if (d6 != 0) {
            if (d6 != 1) {
                if (d6 != 2) {
                    throw new RuntimeException();
                }
                return null;
            }
            String b6 = h.b(this.f9b, this.f10d);
            ((a) this.f11e).getClass();
            String str = this.c;
            h4.i.g(str, "tag");
            h4.i.g(b6, "message");
            Log.d(str, b6);
            return null;
        }
        throw this.f13g;
    }

    @Override // a0.h
    public final h c(String str, p4.l lVar) {
        return this;
    }
}
