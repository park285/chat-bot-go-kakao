package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;

/* JADX INFO: compiled from: ChatRoomItemMeTextToSelectAndCopyBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J1 implements H5.a {
    public final LinearLayout a;
    public final ThemeRelativeLayout b;
    public final I1 c;

    public J1(LinearLayout linearLayout, ThemeRelativeLayout themeRelativeLayout, I1 i1) {
        this.a = linearLayout;
        this.b = themeRelativeLayout;
        this.c = i1;
    }

    public static J1 a(View view) {
        int i = 2131362499;
        ThemeRelativeLayout themeRelativeLayoutA = H5.b.a(view, 2131362499);
        if (themeRelativeLayoutA != null) {
            i = 2131365294;
            View viewA = H5.b.a(view, 2131365294);
            if (viewA != null) {
                return new J1((LinearLayout) view, themeRelativeLayoutA, I1.a(viewA));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static J1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static J1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559045, viewGroup, false);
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
