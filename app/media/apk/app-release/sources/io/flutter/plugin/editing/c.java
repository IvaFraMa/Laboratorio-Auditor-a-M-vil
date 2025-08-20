package io.flutter.plugin.editing;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.l0;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import q.w;
/* loaded from: classes.dex */
public final class c extends BaseInputConnection implements e {

    /* renamed from: a  reason: collision with root package name */
    public final View f1585a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1586b;
    public final l0 c;

    /* renamed from: d  reason: collision with root package name */
    public final f f1587d;

    /* renamed from: e  reason: collision with root package name */
    public final EditorInfo f1588e;

    /* renamed from: f  reason: collision with root package name */
    public ExtractedTextRequest f1589f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1590g;

    /* renamed from: h  reason: collision with root package name */
    public CursorAnchorInfo.Builder f1591h;

    /* renamed from: i  reason: collision with root package name */
    public final ExtractedText f1592i;

    /* renamed from: j  reason: collision with root package name */
    public final InputMethodManager f1593j;

    /* renamed from: k  reason: collision with root package name */
    public final DynamicLayout f1594k;

    /* renamed from: l  reason: collision with root package name */
    public final l0.j f1595l;

    /* renamed from: m  reason: collision with root package name */
    public final l0 f1596m;

    /* renamed from: n  reason: collision with root package name */
    public int f1597n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, int i5, l0 l0Var, l0 l0Var2, f fVar, EditorInfo editorInfo) {
        super(view, true);
        FlutterJNI flutterJNI = new FlutterJNI();
        this.f1590g = false;
        this.f1592i = new ExtractedText();
        this.f1597n = 0;
        this.f1585a = view;
        this.f1586b = i5;
        this.c = l0Var;
        this.f1587d = fVar;
        fVar.a(this);
        this.f1588e = editorInfo;
        this.f1596m = l0Var2;
        this.f1595l = new l0.j(22, flutterJNI);
        this.f1594k = new DynamicLayout(fVar, new TextPaint(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f1593j = (InputMethodManager) view.getContext().getSystemService("input_method");
    }

    @Override // io.flutter.plugin.editing.e
    public final void a(boolean z5) {
        InputMethodManager inputMethodManager = this.f1593j;
        View view = this.f1585a;
        f fVar = this.f1587d;
        fVar.getClass();
        inputMethodManager.updateSelection(view, Selection.getSelectionStart(fVar), Selection.getSelectionEnd(fVar), BaseInputConnection.getComposingSpanStart(fVar), BaseInputConnection.getComposingSpanEnd(fVar));
        ExtractedTextRequest extractedTextRequest = this.f1589f;
        InputMethodManager inputMethodManager2 = this.f1593j;
        View view2 = this.f1585a;
        if (extractedTextRequest != null) {
            inputMethodManager2.updateExtractedText(view2, extractedTextRequest.token, c(extractedTextRequest));
        }
        if (this.f1590g) {
            inputMethodManager2.updateCursorAnchorInfo(view2, b());
        }
    }

    public final CursorAnchorInfo b() {
        CursorAnchorInfo.Builder builder = this.f1591h;
        if (builder == null) {
            this.f1591h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        CursorAnchorInfo.Builder builder2 = this.f1591h;
        f fVar = this.f1587d;
        fVar.getClass();
        int selectionStart = Selection.getSelectionStart(fVar);
        fVar.getClass();
        builder2.setSelectionRange(selectionStart, Selection.getSelectionEnd(fVar));
        fVar.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(fVar);
        fVar.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(fVar);
        if (composingSpanStart >= 0 && composingSpanEnd > composingSpanStart) {
            this.f1591h.setComposingText(composingSpanStart, fVar.toString().subSequence(composingSpanStart, composingSpanEnd));
        } else {
            this.f1591h.setComposingText(-1, "");
        }
        return this.f1591h.build();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f1587d.b();
        this.f1597n++;
        return super.beginBatchEdit();
    }

    public final ExtractedText c(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f1592i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        CharSequence charSequence = this.f1587d;
        charSequence.getClass();
        extractedText.selectionStart = Selection.getSelectionStart(charSequence);
        charSequence.getClass();
        extractedText.selectionEnd = Selection.getSelectionEnd(charSequence);
        if (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) {
            charSequence = charSequence.toString();
        }
        extractedText.text = charSequence;
        return extractedText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i5) {
        return super.clearMetaKeyStates(i5);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final void closeConnection() {
        super.closeConnection();
        this.f1587d.e(this);
        while (this.f1597n > 0) {
            endBatchEdit();
            this.f1597n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i5, Bundle bundle) {
        ClipDescription description;
        Uri contentUri;
        ClipDescription description2;
        int i6;
        if (Build.VERSION.SDK_INT >= 25 && (i5 & 1) != 0) {
            try {
                inputContentInfo.requestPermission();
                description = inputContentInfo.getDescription();
                if (description.getMimeTypeCount() > 0) {
                    inputContentInfo.requestPermission();
                    contentUri = inputContentInfo.getContentUri();
                    description2 = inputContentInfo.getDescription();
                    String mimeType = description2.getMimeType(0);
                    Context context = this.f1585a.getContext();
                    if (contentUri != null) {
                        try {
                            InputStream openInputStream = context.getContentResolver().openInputStream(contentUri);
                            if (openInputStream != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    try {
                                        i6 = openInputStream.read(bArr);
                                    } catch (IOException unused) {
                                        i6 = -1;
                                    }
                                    if (i6 == -1) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("mimeType", mimeType);
                                        hashMap.put("data", byteArray);
                                        hashMap.put("uri", contentUri.toString());
                                        ((w) this.c.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(this.f1586b), "TextInputAction.commitContent", hashMap), null);
                                        inputContentInfo.releasePermission();
                                        return true;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i6);
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            inputContentInfo.releasePermission();
                            return false;
                        }
                    }
                    inputContentInfo.releasePermission();
                }
            } catch (Exception unused3) {
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i5) {
        return super.commitText(charSequence, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0227, code lost:
        if (l0.j.D(r5) != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0229, code lost:
        r14 = r14 + (java.lang.Character.charCount(r5) + java.lang.Character.charCount(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0238, code lost:
        if (l0.j.D(r4) != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x023a, code lost:
        r14 = r14 + java.lang.Character.charCount(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0286, code lost:
        if (l0.j.D(r5) != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x028d, code lost:
        if (l0.j.D(r4) != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x029a, code lost:
        r14 = r14 + java.lang.Character.charCount(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x003f A[EDGE_INSN: B:191:0x003f->B:18:0x003f ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01bb A[EDGE_INSN: B:199:0x01bb->B:107:0x01bb ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.c.d(boolean, boolean):boolean");
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i5, int i6) {
        f fVar = this.f1587d;
        fVar.getClass();
        if (Selection.getSelectionStart(fVar) == -1) {
            return true;
        }
        return super.deleteSurroundingText(i5, i6);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i5, int i6) {
        return super.deleteSurroundingTextInCodePoints(i5, i6);
    }

    public final boolean e(boolean z5, boolean z6) {
        f fVar = this.f1587d;
        int selectionStart = Selection.getSelectionStart(fVar);
        int selectionEnd = Selection.getSelectionEnd(fVar);
        boolean z7 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z6) {
            z7 = true;
        }
        beginBatchEdit();
        DynamicLayout dynamicLayout = this.f1594k;
        if (z7) {
            if (z5) {
                Selection.moveUp(fVar, dynamicLayout);
            } else {
                Selection.moveDown(fVar, dynamicLayout);
            }
            int selectionStart2 = Selection.getSelectionStart(fVar);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z5) {
                Selection.extendUp(fVar, dynamicLayout);
            } else {
                Selection.extendDown(fVar, dynamicLayout);
            }
            setSelection(Selection.getSelectionStart(fVar), Selection.getSelectionEnd(fVar));
        }
        endBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        boolean endBatchEdit = super.endBatchEdit();
        this.f1597n--;
        this.f1587d.c();
        return endBatchEdit;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        return super.finishComposingText();
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f1587d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i5) {
        this.f1589f = (i5 & 1) != 0 ? extractedTextRequest : null;
        return c(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i5) {
        beginBatchEdit();
        boolean z5 = true;
        f fVar = this.f1587d;
        if (i5 == 16908319) {
            setSelection(0, fVar.length());
        } else {
            View view = this.f1585a;
            if (i5 == 16908320) {
                int selectionStart = Selection.getSelectionStart(fVar);
                int selectionEnd = Selection.getSelectionEnd(fVar);
                if (selectionStart != selectionEnd) {
                    int min = Math.min(selectionStart, selectionEnd);
                    int max = Math.max(selectionStart, selectionEnd);
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", fVar.subSequence(min, max)));
                    fVar.delete(min, max);
                    setSelection(min, min);
                }
            } else if (i5 == 16908321) {
                int selectionStart2 = Selection.getSelectionStart(fVar);
                int selectionEnd2 = Selection.getSelectionEnd(fVar);
                if (selectionStart2 != selectionEnd2) {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", fVar.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
                }
            } else if (i5 == 16908322) {
                ClipData primaryClip = ((ClipboardManager) view.getContext().getSystemService("clipboard")).getPrimaryClip();
                if (primaryClip != null) {
                    CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(view.getContext());
                    int max2 = Math.max(0, Selection.getSelectionStart(fVar));
                    int max3 = Math.max(0, Selection.getSelectionEnd(fVar));
                    int min2 = Math.min(max2, max3);
                    int max4 = Math.max(max2, max3);
                    if (min2 != max4) {
                        fVar.delete(min2, max4);
                    }
                    fVar.insert(min2, coerceToText);
                    int length = coerceToText.length() + min2;
                    setSelection(length, length);
                }
            } else {
                z5 = false;
            }
        }
        endBatchEdit();
        return z5;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i5) {
        int i6 = this.f1586b;
        l0 l0Var = this.c;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            if (i5 != 5) {
                                if (i5 != 7) {
                                    ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.done"), null);
                                } else {
                                    ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.previous"), null);
                                }
                            } else {
                                ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.next"), null);
                            }
                        } else {
                            ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.send"), null);
                        }
                    } else {
                        ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.search"), null);
                    }
                } else {
                    ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.go"), null);
                }
            } else {
                ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.newline"), null);
            }
        } else {
            ((w) l0Var.f280a).d("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i6), "TextInputAction.unspecified"), null);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        l0 l0Var = this.c;
        l0Var.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("action", str);
        if (bundle != null) {
            HashMap hashMap2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    hashMap2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    hashMap2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    hashMap2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    hashMap2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    hashMap2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    hashMap2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    hashMap2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    hashMap2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            hashMap.put("data", hashMap2);
        }
        ((w) l0Var.f280a).d("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(this.f1586b), hashMap), null);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i5) {
        if ((i5 & 1) != 0) {
            this.f1593j.updateCursorAnchorInfo(this.f1585a, b());
        }
        this.f1590g = (i5 & 2) != 0;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f1596m.O(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i5, int i6) {
        return super.setComposingRegion(i5, i6);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i5) {
        beginBatchEdit();
        boolean commitText = charSequence.length() == 0 ? super.commitText(charSequence, i5) : super.setComposingText(charSequence, i5);
        endBatchEdit();
        return commitText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setSelection(int i5, int i6) {
        beginBatchEdit();
        boolean selection = super.setSelection(i5, i6);
        endBatchEdit();
        return selection;
    }
}
