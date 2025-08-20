package io.flutter.plugin.editing;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
/* loaded from: classes.dex */
public final class d extends BaseInputConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Editable f1598a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, Editable editable) {
        super(view, true);
        this.f1598a = editable;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f1598a;
    }
}
