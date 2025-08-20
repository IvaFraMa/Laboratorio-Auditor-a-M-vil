package io.flutter.plugin.editing;

import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import androidx.lifecycle.l0;
import j3.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
/* loaded from: classes.dex */
public final class g implements SpellCheckerSession.SpellCheckerSessionListener {

    /* renamed from: a  reason: collision with root package name */
    public final l0 f1610a;

    /* renamed from: b  reason: collision with root package name */
    public final TextServicesManager f1611b;
    public SpellCheckerSession c;

    /* renamed from: d  reason: collision with root package name */
    public o f1612d;

    public g(TextServicesManager textServicesManager, l0 l0Var) {
        this.f1611b = textServicesManager;
        this.f1610a = l0Var;
        l0Var.f281b = this;
    }

    public final void a(String str, String str2, i3.j jVar) {
        if (this.f1612d != null) {
            jVar.a("error", "Previous spell check request still pending.", null);
            return;
        }
        this.f1612d = jVar;
        Locale a6 = k3.a.a(str);
        if (this.c == null) {
            this.c = this.f1611b.newSpellCheckerSession(null, a6, this, true);
        }
        this.c.getSentenceSuggestions(new TextInfo[]{new TextInfo(str2)}, 5);
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr) {
        ArrayList arrayList;
        o oVar;
        if (sentenceSuggestionsInfoArr.length == 0) {
            oVar = this.f1612d;
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            SentenceSuggestionsInfo sentenceSuggestionsInfo = sentenceSuggestionsInfoArr[0];
            if (sentenceSuggestionsInfo == null) {
                oVar = this.f1612d;
                arrayList = new ArrayList();
            } else {
                for (int i5 = 0; i5 < sentenceSuggestionsInfo.getSuggestionsCount(); i5++) {
                    SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i5);
                    int suggestionsCount = suggestionsInfoAt.getSuggestionsCount();
                    if (suggestionsCount > 0) {
                        HashMap hashMap = new HashMap();
                        int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i5);
                        int lengthAt = sentenceSuggestionsInfo.getLengthAt(i5) + offsetAt;
                        hashMap.put("startIndex", Integer.valueOf(offsetAt));
                        hashMap.put("endIndex", Integer.valueOf(lengthAt));
                        ArrayList arrayList2 = new ArrayList();
                        boolean z5 = false;
                        for (int i6 = 0; i6 < suggestionsCount; i6++) {
                            String suggestionAt = suggestionsInfoAt.getSuggestionAt(i6);
                            if (!suggestionAt.equals("")) {
                                arrayList2.add(suggestionAt);
                                z5 = true;
                            }
                        }
                        if (z5) {
                            hashMap.put("suggestions", arrayList2);
                            arrayList.add(hashMap);
                        }
                    }
                }
                oVar = this.f1612d;
            }
        }
        ((i3.j) oVar).c(arrayList);
        this.f1612d = null;
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] suggestionsInfoArr) {
    }
}
