package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: ViewWarehouseBackupStatusBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class oh implements H5.a {
    public final ThemeImageView a;

    public oh(ThemeImageView themeImageView) {
        this.a = themeImageView;
    }

    public static oh a(View view) {
        if (view != null) {
            return new oh((ThemeImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeImageView getRoot() {
        return this.a;
    }
}
