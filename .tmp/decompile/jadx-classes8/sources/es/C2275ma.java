package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ma, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionKakaoNowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2275ma implements H5.a {
    public final LinearLayout a;
    public final RecyclerView b;
    public final Space c;
    public final ThemeTextView d;
    public final ThemeFrameLayout e;

    public C2275ma(LinearLayout linearLayout, RecyclerView recyclerView, Space space, ThemeTextView themeTextView, ThemeFrameLayout themeFrameLayout) {
        this.a = linearLayout;
        this.b = recyclerView;
        this.c = space;
        this.d = themeTextView;
        this.e = themeFrameLayout;
    }

    public static C2275ma a(View view) {
        int i = 2131366150;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366150);
        if (recyclerViewA != null) {
            i = 2131366646;
            Space space = (Space) H5.b.a(view, 2131366646);
            if (space != null) {
                i = 2131367154;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
                if (themeTextViewA != null) {
                    i = 2131367162;
                    ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131367162);
                    if (themeFrameLayoutA != null) {
                        return new C2275ma((LinearLayout) view, recyclerViewA, space, themeTextViewA, themeFrameLayoutA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2275ma c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560457, viewGroup, false);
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
