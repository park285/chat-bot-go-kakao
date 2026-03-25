package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.z7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemRecommendedUserHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2505z7 implements H5.a {
    public final ThemeRelativeLayout a;
    public final FrameLayout b;
    public final ThemeTextView c;

    public C2505z7(ThemeRelativeLayout themeRelativeLayout, FrameLayout frameLayout, ThemeTextView themeTextView) {
        this.a = themeRelativeLayout;
        this.b = frameLayout;
        this.c = themeTextView;
    }

    public static C2505z7 a(View view) {
        int i = 2131364950;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364950);
        if (frameLayout != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                return new C2505z7((ThemeRelativeLayout) view, frameLayout, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2505z7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560025, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
