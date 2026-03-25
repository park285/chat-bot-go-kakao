package ry0;

import android.os.Bundle;
import kotlin.Metadata;

/* JADX INFO: renamed from: sr.D, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdDialogController.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/os/Bundle;", "", "a", "(Landroid/os/Bundle;)Z", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C3226D {
    public static final boolean a(Bundle bundle) {
        if (bundle != null) {
            return bundle.getBoolean("isChecked", false);
        }
        return false;
    }
}
