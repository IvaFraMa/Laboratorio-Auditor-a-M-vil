package com.google.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public abstract class i1 {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f685a;

    static {
        char[] cArr = new char[80];
        f685a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i5, StringBuilder sb) {
        while (i5 > 0) {
            int i6 = 80;
            if (i5 <= 80) {
                i6 = i5;
            }
            sb.append(f685a, 0, i6);
            i5 -= i6;
        }
    }

    public static void b(StringBuilder sb, int i5, String str, Object obj) {
        String N;
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                b(sb, i5, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                b(sb, i5, str, entry);
            }
        } else {
            sb.append('\n');
            a(i5, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i6 = 1; i6 < str.length(); i6++) {
                    char charAt = str.charAt(i6);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                m mVar = n.f712d;
                N = a2.N(new m(((String) obj).getBytes(o0.f724a)));
            } else if (obj instanceof n) {
                sb.append(": \"");
                N = a2.N((n) obj);
            } else {
                if (obj instanceof g0) {
                    sb.append(" {");
                    c((g0) obj, sb, i5 + 2);
                } else if (obj instanceof Map.Entry) {
                    sb.append(" {");
                    Map.Entry entry2 = (Map.Entry) obj;
                    int i7 = i5 + 2;
                    b(sb, i7, "key", entry2.getKey());
                    b(sb, i7, "value", entry2.getValue());
                } else {
                    sb.append(": ");
                    sb.append(obj);
                    return;
                }
                sb.append("\n");
                a(i5, sb);
                sb.append("}");
                return;
            }
            sb.append(N);
            sb.append('\"');
        }
    }

    public static void c(b bVar, StringBuilder sb, int i5) {
        int i6;
        Object obj;
        boolean equals;
        Method method;
        String substring;
        Object l5;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = bVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i7 = 0;
        while (true) {
            i6 = 3;
            if (i7 >= length) {
                break;
            }
            Method method3 = declaredMethods[i7];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i7++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring2 = ((String) entry.getKey()).substring(i6);
            if (substring2.endsWith("List") && !substring2.endsWith("OrBuilderList") && !substring2.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                substring = substring2.substring(0, substring2.length() - 4);
                l5 = g0.l(bVar, method2, new Object[0]);
            } else if (substring2.endsWith("Map") && !substring2.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                substring = substring2.substring(0, substring2.length() - 3);
                l5 = g0.l(bVar, method, new Object[0]);
            } else {
                if (hashSet.contains("set".concat(substring2))) {
                    if (substring2.endsWith("Bytes")) {
                        if (treeMap.containsKey("get" + substring2.substring(0, substring2.length() - 5))) {
                        }
                    }
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object l6 = g0.l(bVar, method4, new Object[0]);
                        if (method5 == null) {
                            if (l6 instanceof Boolean) {
                                equals = !((Boolean) l6).booleanValue();
                            } else if (l6 instanceof Integer) {
                                if (((Integer) l6).intValue() == 0) {
                                }
                                b(sb, i5, substring2, l6);
                            } else if (l6 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) l6).floatValue()) == 0) {
                                }
                                b(sb, i5, substring2, l6);
                            } else if (l6 instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) l6).doubleValue()) == 0) {
                                }
                                b(sb, i5, substring2, l6);
                            } else {
                                if (l6 instanceof String) {
                                    obj = "";
                                } else if (l6 instanceof n) {
                                    obj = n.f712d;
                                } else if (l6 instanceof b) {
                                    if (l6 == ((g0) ((g0) ((b) l6)).j(6))) {
                                    }
                                    b(sb, i5, substring2, l6);
                                } else {
                                    if ((l6 instanceof Enum) && ((Enum) l6).ordinal() == 0) {
                                    }
                                    b(sb, i5, substring2, l6);
                                }
                                equals = l6.equals(obj);
                            }
                            if (equals) {
                            }
                            b(sb, i5, substring2, l6);
                        } else {
                            if (!((Boolean) g0.l(bVar, method5, new Object[0])).booleanValue()) {
                            }
                            b(sb, i5, substring2, l6);
                        }
                    }
                }
                i6 = 3;
            }
            b(sb, i5, substring, l5);
            i6 = 3;
        }
        h2 h2Var = ((g0) bVar).unknownFields;
        if (h2Var != null) {
            for (int i8 = 0; i8 < h2Var.f681a; i8++) {
                b(sb, i5, String.valueOf(h2Var.f682b[i8] >>> 3), h2Var.c[i8]);
            }
        }
    }
}
