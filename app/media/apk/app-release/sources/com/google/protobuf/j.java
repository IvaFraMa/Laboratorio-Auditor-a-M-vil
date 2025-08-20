package com.google.protobuf;

import android.content.Context;
import android.view.KeyCharacterMap;
/* loaded from: classes.dex */
public final class j implements v0.c {

    /* renamed from: a  reason: collision with root package name */
    public int f686a;

    @Override // v0.c
    public int a(Context context, String str) {
        return this.f686a;
    }

    public Character b(int i5) {
        int i6;
        char c = (char) i5;
        if ((Integer.MIN_VALUE & i5) == 0) {
            int i7 = this.f686a;
            if (i7 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i7, i5);
                if (deadChar > 0) {
                    c = (char) deadChar;
                }
                i6 = 0;
            }
            return Character.valueOf(c);
        }
        i6 = i5 & Integer.MAX_VALUE;
        int i8 = this.f686a;
        if (i8 != 0) {
            i6 = KeyCharacterMap.getDeadChar(i8, i6);
        }
        this.f686a = i6;
        return Character.valueOf(c);
    }

    @Override // v0.c
    public int c(Context context, String str, boolean z5) {
        return 0;
    }

    public /* synthetic */ j(int i5) {
        this.f686a = i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i5, int i6) {
        this(0);
        this.f686a = i5;
        if (i5 != 1) {
        } else {
            this(1);
        }
    }
}
