package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: MediaDailogLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G9 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final ThemeTextView e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final ThemeTextView h;
    public final ThemeTextView i;

    public G9(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, ThemeTextView themeTextView5, ThemeTextView themeTextView6, ThemeTextView themeTextView7, ThemeTextView themeTextView8) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
        this.d = themeTextView3;
        this.e = themeTextView4;
        this.f = themeTextView5;
        this.g = themeTextView6;
        this.h = themeTextView7;
        this.i = themeTextView8;
    }

    public static G9 a(View view) {
        int i = 2131363145;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363145);
        if (themeTextViewA != null) {
            i = 2131363146;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363146);
            if (themeTextViewA2 != null) {
                i = 2131363952;
                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131363952);
                if (themeTextViewA3 != null) {
                    i = 2131363953;
                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131363953);
                    if (themeTextViewA4 != null) {
                        i = 2131366211;
                        ThemeTextView themeTextViewA5 = H5.b.a(view, 2131366211);
                        if (themeTextViewA5 != null) {
                            i = 2131366213;
                            ThemeTextView themeTextViewA6 = H5.b.a(view, 2131366213);
                            if (themeTextViewA6 != null) {
                                i = 2131366584;
                                ThemeTextView themeTextViewA7 = H5.b.a(view, 2131366584);
                                if (themeTextViewA7 != null) {
                                    i = 2131366588;
                                    ThemeTextView themeTextViewA8 = H5.b.a(view, 2131366588);
                                    if (themeTextViewA8 != null) {
                                        return new G9((ConstraintLayout) view, themeTextViewA, themeTextViewA2, themeTextViewA3, themeTextViewA4, themeTextViewA5, themeTextViewA6, themeTextViewA7, themeTextViewA8);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static G9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static G9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560419, viewGroup, false);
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
