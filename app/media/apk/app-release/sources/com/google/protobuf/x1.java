package com.google.protobuf;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class x1 extends AbstractMap {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f807i = 0;
    public final int c;

    /* renamed from: f  reason: collision with root package name */
    public boolean f810f;

    /* renamed from: g  reason: collision with root package name */
    public volatile d2 f811g;

    /* renamed from: d  reason: collision with root package name */
    public List f808d = Collections.emptyList();

    /* renamed from: e  reason: collision with root package name */
    public Map f809e = Collections.emptyMap();

    /* renamed from: h  reason: collision with root package name */
    public Map f812h = Collections.emptyMap();

    public x1(int i5) {
        this.c = i5;
    }

    public final int a(Comparable comparable) {
        int i5;
        int size = this.f808d.size();
        int i6 = size - 1;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo(((b2) this.f808d.get(i6)).c);
            if (compareTo > 0) {
                i5 = size + 1;
                return -i5;
            } else if (compareTo == 0) {
                return i6;
            }
        }
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) / 2;
            int compareTo2 = comparable.compareTo(((b2) this.f808d.get(i8)).c);
            if (compareTo2 < 0) {
                i6 = i8 - 1;
            } else if (compareTo2 > 0) {
                i7 = i8 + 1;
            } else {
                return i8;
            }
        }
        i5 = i7 + 1;
        return -i5;
    }

    public final void b() {
        if (!this.f810f) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: c */
    public final void clear() {
        b();
        if (!this.f808d.isEmpty()) {
            this.f808d.clear();
        }
        if (this.f809e.isEmpty()) {
            return;
        }
        this.f809e.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: d */
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f809e.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: e */
    public final Set entrySet() {
        if (this.f811g == null) {
            this.f811g = new d2(this);
        }
        return this.f811g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return super.equals(obj);
        }
        x1 x1Var = (x1) obj;
        int size = size();
        if (size != x1Var.size()) {
            return false;
        }
        int size2 = this.f808d.size();
        if (size2 != x1Var.f808d.size()) {
            return entrySet().equals(x1Var.entrySet());
        }
        for (int i5 = 0; i5 < size2; i5++) {
            if (!h(i5).equals(x1Var.h(i5))) {
                return false;
            }
        }
        if (size2 == size) {
            return true;
        }
        return this.f809e.equals(x1Var.f809e);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g */
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return ((b2) this.f808d.get(a6)).f660d;
        }
        return this.f809e.get(comparable);
    }

    public final Map.Entry h(int i5) {
        return (Map.Entry) this.f808d.get(i5);
    }

    public final Iterable i() {
        if (this.f809e.isEmpty()) {
            return a2.f653b;
        }
        return this.f809e.entrySet();
    }

    public final SortedMap j() {
        b();
        if (this.f809e.isEmpty() && !(this.f809e instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f809e = treeMap;
            this.f812h = treeMap.descendingMap();
        }
        return (SortedMap) this.f809e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: k */
    public final int hashCode() {
        int size = this.f808d.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += ((b2) this.f808d.get(i6)).hashCode();
        }
        if (this.f809e.size() > 0) {
            return i5 + this.f809e.hashCode();
        }
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: l */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a6 = a(comparable);
        if (a6 >= 0) {
            return ((b2) this.f808d.get(a6)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f808d.isEmpty();
        int i5 = this.c;
        if (isEmpty && !(this.f808d instanceof ArrayList)) {
            this.f808d = new ArrayList(i5);
        }
        int i6 = -(a6 + 1);
        if (i6 >= i5) {
            return j().put(comparable, obj);
        }
        if (this.f808d.size() == i5) {
            b2 b2Var = (b2) this.f808d.remove(i5 - 1);
            j().put(b2Var.c, b2Var.f660d);
        }
        this.f808d.add(i6, new b2(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: m */
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return n(a6);
        }
        if (this.f809e.isEmpty()) {
            return null;
        }
        return this.f809e.remove(comparable);
    }

    public final Object n(int i5) {
        b();
        Object obj = ((b2) this.f808d.remove(i5)).f660d;
        if (!this.f809e.isEmpty()) {
            Iterator it = j().entrySet().iterator();
            List list = this.f808d;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new b2(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: o */
    public final int size() {
        return this.f809e.size() + this.f808d.size();
    }
}
