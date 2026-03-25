package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: TranslationLanguageLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Wg implements H5.a {
    public final RelativeLayout a;
    public final ThemeImageView b;
    public final ConstraintLayout c;
    public final ProtectionLayout d;
    public final RecyclerView e;
    public final ThemeTextView f;

    public Wg(RelativeLayout relativeLayout, ThemeImageView themeImageView, ConstraintLayout constraintLayout, ProtectionLayout protectionLayout, RecyclerView recyclerView, ThemeTextView themeTextView) {
        this.a = relativeLayout;
        this.b = themeImageView;
        this.c = constraintLayout;
        this.d = protectionLayout;
        this.e = recyclerView;
        this.f = themeTextView;
    }

    public static Wg a(View view) {
        int i = 2131362142;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362142);
        if (themeImageViewA != null) {
            i = 2131364116;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364116);
            if (constraintLayoutA != null) {
                i = 2131366051;
                ProtectionLayout protectionLayoutA = H5.b.a(view, 2131366051);
                if (protectionLayoutA != null) {
                    i = 2131366292;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366292);
                    if (recyclerViewA != null) {
                        i = 2131367592;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367592);
                        if (themeTextViewA != null) {
                            return new Wg((RelativeLayout) view, themeImageViewA, constraintLayoutA, protectionLayoutA, recyclerViewA, themeTextViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Wg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561639, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
