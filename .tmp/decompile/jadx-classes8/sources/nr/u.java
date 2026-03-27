package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: TdDialogListGroupHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class u implements H5.a {
    public final RelativeLayout a;
    public final ThemeTextView b;

    public u(RelativeLayout relativeLayout, ThemeTextView themeTextView) {
        this.a = relativeLayout;
        this.b = themeTextView;
    }

    public static u a(View view) {
        int i = S2.m.Q0;
        ThemeTextView themeTextViewA = H5.b.a(view, i);
        if (themeTextViewA != null) {
            return new u((RelativeLayout) view, themeTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static u c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.w, viewGroup, false);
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
