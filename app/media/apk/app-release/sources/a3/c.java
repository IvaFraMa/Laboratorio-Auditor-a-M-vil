package a3;

import android.hardware.SyncFence;
import android.media.Image;
import android.media.ImageReader;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
/* loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ SyncFence b(Image image) {
        return image.getFence();
    }

    public static /* synthetic */ ImageReader.Builder c(int i5, int i6) {
        return new ImageReader.Builder(i5, i6);
    }

    public static /* bridge */ /* synthetic */ ImageReader d(ImageReader.Builder builder) {
        return builder.build();
    }

    public static /* synthetic */ void g() {
    }

    public static /* bridge */ /* synthetic */ void i(SyncFence syncFence) {
        syncFence.awaitForever();
    }

    public static /* bridge */ /* synthetic */ void j(ImageReader.Builder builder) {
        builder.setMaxImages(5);
    }

    public static /* bridge */ /* synthetic */ void k(InputMethodManager inputMethodManager, View view) {
        inputMethodManager.startStylusHandwriting(view);
    }

    public static /* bridge */ /* synthetic */ void m(ImageReader.Builder builder) {
        builder.setImageFormat(34);
    }

    public static /* bridge */ /* synthetic */ void o(ImageReader.Builder builder) {
        builder.setUsage(256L);
    }
}
