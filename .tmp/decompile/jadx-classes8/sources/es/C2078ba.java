package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.moretab.ui.MoreTabAdjustableThemeTextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: renamed from: es.ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabGamePlayItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2078ba implements H5.a {
    public final ConstraintLayout a;
    public final TdRoundButton b;
    public final RoundedImageView c;
    public final MoreTabAdjustableThemeTextView d;
    public final MoreTabAdjustableThemeTextView e;
    public final TextView f;
    public final MoreTabAdjustableThemeTextView g;

    public C2078ba(ConstraintLayout constraintLayout, TdRoundButton tdRoundButton, RoundedImageView roundedImageView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView2, TextView textView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView3) {
        this.a = constraintLayout;
        this.b = tdRoundButton;
        this.c = roundedImageView;
        this.d = moreTabAdjustableThemeTextView;
        this.e = moreTabAdjustableThemeTextView2;
        this.f = textView;
        this.g = moreTabAdjustableThemeTextView3;
    }

    public static C2078ba a(View view) {
        int i = 2131362361;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362361);
        if (tdRoundButton != null) {
            i = 2131364571;
            RoundedImageView roundedImageViewA = H5.b.a(view, 2131364571);
            if (roundedImageViewA != null) {
                i = 2131367354;
                MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA = H5.b.a(view, 2131367354);
                if (moreTabAdjustableThemeTextViewA != null) {
                    i = 2131367389;
                    MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA2 = H5.b.a(view, 2131367389);
                    if (moreTabAdjustableThemeTextViewA2 != null) {
                        i = 2131367491;
                        TextView textView = (TextView) H5.b.a(view, 2131367491);
                        if (textView != null) {
                            i = 2131367504;
                            MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA3 = H5.b.a(view, 2131367504);
                            if (moreTabAdjustableThemeTextViewA3 != null) {
                                return new C2078ba((ConstraintLayout) view, tdRoundButton, roundedImageViewA, moreTabAdjustableThemeTextViewA, moreTabAdjustableThemeTextViewA2, textView, moreTabAdjustableThemeTextViewA3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2078ba c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560446, viewGroup, false);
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
