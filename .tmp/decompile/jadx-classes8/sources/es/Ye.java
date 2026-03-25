package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSwitch;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ProfileMeBadgeSettingCardItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ye implements H5.a {
    public final ConstraintLayout a;
    public final ImageButton b;
    public final ConstraintLayout c;
    public final TdSwitch d;
    public final ThemeTextView e;

    public Ye(ConstraintLayout constraintLayout, ImageButton imageButton, ConstraintLayout constraintLayout2, TdSwitch tdSwitch, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = imageButton;
        this.c = constraintLayout2;
        this.d = tdSwitch;
        this.e = themeTextView;
    }

    public static Ye a(View view) {
        int i = 2131363317;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363317);
        if (imageButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131366869;
            TdSwitch tdSwitch = (TdSwitch) H5.b.a(view, 2131366869);
            if (tdSwitch != null) {
                i = 2131367409;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367409);
                if (themeTextViewA != null) {
                    return new Ye(constraintLayout, imageButton, constraintLayout, tdSwitch, themeTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ye c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560891, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
