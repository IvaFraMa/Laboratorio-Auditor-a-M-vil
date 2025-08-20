package io.flutter.plugin.editing;

import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import i3.p;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class f extends SpannableStringBuilder {
    public int c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f1599d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f1600e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f1601f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f1602g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public String f1603h;

    /* renamed from: i  reason: collision with root package name */
    public String f1604i;

    /* renamed from: j  reason: collision with root package name */
    public int f1605j;

    /* renamed from: k  reason: collision with root package name */
    public int f1606k;

    /* renamed from: l  reason: collision with root package name */
    public int f1607l;

    /* renamed from: m  reason: collision with root package name */
    public int f1608m;

    /* renamed from: n  reason: collision with root package name */
    public final d f1609n;

    public f(View view, p pVar) {
        this.f1609n = new d(view, this);
        if (pVar != null) {
            f(pVar);
        }
    }

    public final void a(e eVar) {
        ArrayList arrayList;
        if (this.f1599d > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.c > 0) {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            arrayList = this.f1601f;
        } else {
            arrayList = this.f1600e;
        }
        arrayList.add(eVar);
    }

    public final void b() {
        this.c++;
        if (this.f1599d > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.c == 1 && !this.f1600e.isEmpty()) {
            this.f1604i = toString();
            this.f1605j = Selection.getSelectionStart(this);
            this.f1606k = Selection.getSelectionEnd(this);
            this.f1607l = BaseInputConnection.getComposingSpanStart(this);
            this.f1608m = BaseInputConnection.getComposingSpanEnd(this);
        }
    }

    public final void c() {
        boolean z5;
        int i5 = this.c;
        if (i5 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f1600e;
        ArrayList arrayList2 = this.f1601f;
        if (i5 == 1) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.f1599d++;
                ((e) it.next()).a(true);
                this.f1599d--;
            }
            if (!arrayList.isEmpty()) {
                String.valueOf(arrayList.size());
                boolean z6 = !toString().equals(this.f1604i);
                boolean z7 = false;
                if (this.f1605j == Selection.getSelectionStart(this) && this.f1606k == Selection.getSelectionEnd(this)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                d(z6, z5, (this.f1607l == BaseInputConnection.getComposingSpanStart(this) && this.f1608m == BaseInputConnection.getComposingSpanEnd(this)) ? true : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.c--;
    }

    public final void d(boolean z5, boolean z6, boolean z7) {
        if (z5 || z6 || z7) {
            Iterator it = this.f1600e.iterator();
            while (it.hasNext()) {
                this.f1599d++;
                ((e) it.next()).a(z5);
                this.f1599d--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.f1599d > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f1600e.remove(eVar);
        if (this.c > 0) {
            this.f1601f.remove(eVar);
        }
    }

    public final void f(p pVar) {
        int i5;
        b();
        replace(0, length(), (CharSequence) pVar.f1527a);
        int i6 = pVar.f1528b;
        if (i6 >= 0) {
            Selection.setSelection(this, i6, pVar.c);
        } else {
            Selection.removeSelection(this);
        }
        int i7 = pVar.f1529d;
        if (i7 >= 0 && i7 < (i5 = pVar.f1530e)) {
            this.f1609n.setComposingRegion(i7, i5);
        } else {
            BaseInputConnection.removeComposingSpans(this);
        }
        this.f1602g.clear();
        c();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [io.flutter.plugin.editing.h, java.lang.Object] */
    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i5, int i6, int i7) {
        super.setSpan(obj, i5, i6, i7);
        ArrayList arrayList = this.f1602g;
        String fVar = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        ?? obj2 = new Object();
        obj2.f1616e = selectionStart;
        obj2.f1617f = selectionEnd;
        obj2.f1618g = composingSpanStart;
        obj2.f1619h = composingSpanEnd;
        obj2.f1613a = fVar;
        obj2.f1614b = "";
        obj2.c = -1;
        obj2.f1615d = -1;
        arrayList.add(obj2);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f1603h;
        if (str != null) {
            return str;
        }
        String spannableStringBuilder = super.toString();
        this.f1603h = spannableStringBuilder;
        return spannableStringBuilder;
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [io.flutter.plugin.editing.h, java.lang.Object] */
    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i5, int i6, CharSequence charSequence, int i7, int i8) {
        if (this.f1599d > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String fVar = toString();
        int i9 = i6 - i5;
        boolean z5 = i9 != i8 - i7;
        for (int i10 = 0; i10 < i9 && !z5; i10++) {
            z5 |= charAt(i5 + i10) != charSequence.charAt(i7 + i10);
        }
        if (z5) {
            this.f1603h = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder replace = super.replace(i5, i6, charSequence, i7, i8);
        ArrayList arrayList = this.f1602g;
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        ?? obj = new Object();
        obj.f1616e = selectionStart2;
        obj.f1617f = selectionEnd2;
        obj.f1618g = composingSpanStart2;
        obj.f1619h = composingSpanEnd2;
        String charSequence2 = charSequence.toString();
        obj.f1613a = fVar;
        obj.f1614b = charSequence2;
        obj.c = i5;
        obj.f1615d = i6;
        arrayList.add(obj);
        if (this.c > 0) {
            return replace;
        }
        d(z5, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return replace;
    }
}
