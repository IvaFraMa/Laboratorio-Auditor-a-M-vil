package q4;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p4.p;
import p4.q;
import p4.r;
import p4.s;
import p4.t;
import p4.u;
import p4.v;
/* loaded from: classes.dex */
public final class d implements u4.b, c {

    /* renamed from: b  reason: collision with root package name */
    public static final Map f2590b;
    public static final HashMap c;

    /* renamed from: d  reason: collision with root package name */
    public static final LinkedHashMap f2591d;

    /* renamed from: a  reason: collision with root package name */
    public final Class f2592a;

    static {
        List r5 = h4.i.r(p4.a.class, p4.l.class, p.class, z4.b.class, q.class, r.class, s.class, t.class, u.class, v.class, p4.b.class, p4.c.class, p4.d.class, p4.e.class, p4.f.class, p4.g.class, p4.h.class, p4.i.class, p4.j.class, p4.k.class, p4.m.class, p4.n.class, p4.o.class);
        ArrayList arrayList = new ArrayList(r5.size());
        int i5 = 0;
        for (Object obj : r5) {
            int i6 = i5 + 1;
            if (i5 >= 0) {
                arrayList.add(new g4.c((Class) obj, Integer.valueOf(i5)));
                i5 = i6;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        Map map = h4.p.c;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                map = new LinkedHashMap(z3.d.O(arrayList.size()));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    g4.c cVar = (g4.c) it.next();
                    map.put(cVar.c, cVar.f1353d);
                }
            } else {
                g4.c cVar2 = (g4.c) arrayList.get(0);
                h4.i.g(cVar2, "pair");
                map = Collections.singletonMap(cVar2.c, cVar2.f1353d);
                h4.i.f(map, "singletonMap(...)");
            }
        }
        f2590b = map;
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        h4.i.f(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            h4.i.d(str);
            sb.append(w4.d.N(str));
            sb.append("CompanionObject");
            hashMap3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f2590b.entrySet()) {
            int intValue = ((Number) entry.getValue()).intValue();
            String name = ((Class) entry.getKey()).getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        c = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z3.d.O(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), w4.d.N((String) entry2.getValue()));
        }
        f2591d = linkedHashMap;
    }

    public d(Class cls) {
        h4.i.g(cls, "jClass");
        this.f2592a = cls;
    }

    @Override // q4.c
    public final Class a() {
        return this.f2592a;
    }

    public final String b() {
        String str;
        Method enclosingMethod;
        Constructor<?> enclosingConstructor;
        String str2;
        Class cls = this.f2592a;
        h4.i.g(cls, "jClass");
        String str3 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            if (cls.getEnclosingMethod() != null) {
                str2 = enclosingMethod.getName() + '$';
            } else {
                if (cls.getEnclosingConstructor() != null) {
                    str2 = enclosingConstructor.getName() + '$';
                } else {
                    int indexOf = simpleName.indexOf(36, 0);
                    if (indexOf == -1) {
                        return simpleName;
                    }
                    String substring = simpleName.substring(indexOf + 1, simpleName.length());
                    h4.i.f(substring, "substring(...)");
                    return substring;
                }
            }
            return w4.d.M(simpleName, str2);
        }
        boolean isArray = cls.isArray();
        LinkedHashMap linkedHashMap = f2591d;
        if (isArray) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                str3 = str.concat("Array");
            }
            if (str3 == null) {
                return "Array";
            }
            return str3;
        }
        String str4 = (String) linkedHashMap.get(cls.getName());
        if (str4 == null) {
            return cls.getSimpleName();
        }
        return str4;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && h4.i.b(h4.i.m(this), h4.i.m((u4.b) obj));
    }

    public final int hashCode() {
        return h4.i.m(this).hashCode();
    }

    public final String toString() {
        return this.f2592a.toString() + " (Kotlin reflection is not available)";
    }
}
