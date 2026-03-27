package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ChatRoomItemOthersTextToSelectAndCopyBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K1 implements H5.a {
    public final LinearLayout a;
    public final ThemeRelativeLayout b;
    public final I1 c;
    public final ThemeTextView d;

    public K1(LinearLayout linearLayout, ThemeRelativeLayout themeRelativeLayout, I1 i1, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = themeRelativeLayout;
        this.c = i1;
        this.d = themeTextView;
    }

    public static K1 a(View view) {
        int i = 2131362499;
        ThemeRelativeLayout themeRelativeLayoutA = H5.b.a(view, 2131362499);
        if (themeRelativeLayoutA != null) {
            i = 2131365294;
            View viewA = H5.b.a(view, 2131365294);
            if (viewA != null) {
                I1 i1A = I1.a(viewA);
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365561);
                if (themeTextViewA != null) {
                    return new K1((LinearLayout) view, themeRelativeLayoutA, i1A, themeTextViewA);
                }
                i = 2131365561;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static K1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static K1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559102, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
