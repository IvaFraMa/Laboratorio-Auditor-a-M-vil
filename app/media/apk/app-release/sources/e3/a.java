package e3;

import android.content.res.XmlResourceParser;
import org.json.JSONArray;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1099a = d.class.getName().concat(".aot-shared-library-name");

    /* renamed from: b  reason: collision with root package name */
    public static final String f1100b = d.class.getName().concat(".vm-snapshot-data");
    public static final String c = d.class.getName().concat(".isolate-snapshot-data");

    /* renamed from: d  reason: collision with root package name */
    public static final String f1101d = d.class.getName().concat(".flutter-assets-dir");

    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static x1.u0 a(android.content.Context r12) {
        /*
            android.content.pm.PackageManager r0 = r12.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La1
            java.lang.String r1 = r12.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La1
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La1
            x1.u0 r9 = new x1.u0
            android.os.Bundle r1 = r0.metaData
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r2
            goto L1e
        L17:
            java.lang.String r3 = e3.a.f1099a
            java.lang.String r1 = r1.getString(r3, r2)
            r3 = r1
        L1e:
            android.os.Bundle r1 = r0.metaData
            if (r1 != 0) goto L24
            r4 = r2
            goto L2b
        L24:
            java.lang.String r4 = e3.a.f1100b
            java.lang.String r1 = r1.getString(r4, r2)
            r4 = r1
        L2b:
            android.os.Bundle r1 = r0.metaData
            if (r1 != 0) goto L31
            r5 = r2
            goto L38
        L31:
            java.lang.String r5 = e3.a.c
            java.lang.String r1 = r1.getString(r5, r2)
            r5 = r1
        L38:
            android.os.Bundle r1 = r0.metaData
            if (r1 != 0) goto L3e
            r6 = r2
            goto L45
        L3e:
            java.lang.String r6 = e3.a.f1101d
            java.lang.String r1 = r1.getString(r6, r2)
            r6 = r1
        L45:
            android.os.Bundle r1 = r0.metaData
            r7 = 1
            if (r1 != 0) goto L4c
        L4a:
            r12 = r2
            goto L87
        L4c:
            java.lang.String r8 = "io.flutter.network-policy"
            r10 = 0
            int r1 = r1.getInt(r8, r10)
            if (r1 > 0) goto L56
            goto L4a
        L56:
            org.json.JSONArray r8 = new org.json.JSONArray
            r8.<init>()
            android.content.res.Resources r12 = r12.getResources()     // Catch: java.lang.Throwable -> L4a
            android.content.res.XmlResourceParser r12 = r12.getXml(r1)     // Catch: java.lang.Throwable -> L4a
            r12.next()     // Catch: java.lang.Throwable -> L4a
            int r1 = r12.getEventType()     // Catch: java.lang.Throwable -> L4a
        L6a:
            if (r1 == r7) goto L83
            r11 = 2
            if (r1 != r11) goto L7e
            java.lang.String r1 = r12.getName()     // Catch: java.lang.Throwable -> L4a
            java.lang.String r11 = "domain-config"
            boolean r1 = r1.equals(r11)     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L7e
            b(r12, r8, r10)     // Catch: java.lang.Throwable -> L4a
        L7e:
            int r1 = r12.next()     // Catch: java.lang.Throwable -> L4a
            goto L6a
        L83:
            java.lang.String r12 = r8.toString()
        L87:
            java.lang.String r8 = r0.nativeLibraryDir
            android.os.Bundle r0 = r0.metaData
            if (r0 != 0) goto L8f
            r0 = 1
            goto L95
        L8f:
            java.lang.String r1 = "io.flutter.automatically-register-plugins"
            boolean r0 = r0.getBoolean(r1, r7)
        L95:
            r1 = r9
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r12
            r7 = r8
            r8 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r9
        La1:
            r12 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.a.a(android.content.Context):x1.u0");
    }

    public static void b(XmlResourceParser xmlResourceParser, JSONArray jSONArray, boolean z5) {
        boolean attributeBooleanValue = xmlResourceParser.getAttributeBooleanValue(null, "cleartextTrafficPermitted", z5);
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                if (xmlResourceParser.getName().equals("domain")) {
                    boolean attributeBooleanValue2 = xmlResourceParser.getAttributeBooleanValue(null, "includeSubdomains", false);
                    xmlResourceParser.next();
                    if (xmlResourceParser.getEventType() == 4) {
                        String trim = xmlResourceParser.getText().trim();
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(trim);
                        jSONArray2.put(attributeBooleanValue2);
                        jSONArray2.put(attributeBooleanValue);
                        jSONArray.put(jSONArray2);
                        xmlResourceParser.next();
                        if (xmlResourceParser.getEventType() != 3) {
                            throw new IllegalStateException("Expected end of domain tag");
                        }
                    } else {
                        throw new IllegalStateException("Expected text");
                    }
                } else if (xmlResourceParser.getName().equals("domain-config")) {
                    b(xmlResourceParser, jSONArray, attributeBooleanValue);
                } else {
                    String name = xmlResourceParser.getName();
                    int eventType = xmlResourceParser.getEventType();
                    while (true) {
                        if (eventType != 3 || xmlResourceParser.getName() != name) {
                            eventType = xmlResourceParser.next();
                        }
                    }
                }
            } else if (next == 3) {
                return;
            }
        }
    }
}
