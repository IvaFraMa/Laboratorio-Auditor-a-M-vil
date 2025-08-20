package h1;

import java.util.Objects;
import m2.d0;
/* loaded from: classes.dex */
public final class m extends h {

    /* renamed from: g  reason: collision with root package name */
    public static final m f1393g = new m(0, new Object[0]);

    /* renamed from: e  reason: collision with root package name */
    public final transient Object[] f1394e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int f1395f;

    public m(int i5, Object[] objArr) {
        this.f1394e = objArr;
        this.f1395f = i5;
    }

    @Override // h1.h, h1.d
    public final int g(int i5, Object[] objArr) {
        Object[] objArr2 = this.f1394e;
        int i6 = this.f1395f;
        System.arraycopy(objArr2, 0, objArr, i5, i6);
        return i5 + i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        d0.h(i5, this.f1395f);
        Object obj = this.f1394e[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // h1.d
    public final Object[] h() {
        return this.f1394e;
    }

    @Override // h1.d
    public final int i() {
        return this.f1395f;
    }

    @Override // h1.d
    public final int j() {
        return 0;
    }

    @Override // h1.d
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1395f;
    }
}
