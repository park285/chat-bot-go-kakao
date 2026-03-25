package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.ka, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionGlobalRecommendAppGroupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2239ka implements H5.a {
    public final LinearLayout a;
    public final ThemeView b;
    public final RecyclerView c;
    public final ThemeTextView d;

    public C2239ka(LinearLayout linearLayout, ThemeView themeView, RecyclerView recyclerView, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = themeView;
        this.c = recyclerView;
        this.d = themeTextView;
    }

    public static C2239ka a(View view) {
        int i = 2131363264;
        ThemeView themeViewA = H5.b.a(view, 2131363264);
        if (themeViewA != null) {
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                i = 2131367752;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367752);
                if (themeTextViewA != null) {
                    return new C2239ka((LinearLayout) view, themeViewA, recyclerViewA, themeTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2239ka c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560455, viewGroup, false);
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
