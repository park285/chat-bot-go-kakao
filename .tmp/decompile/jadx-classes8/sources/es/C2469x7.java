package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: renamed from: es.x7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemPublicAnnouncementBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2469x7 implements H5.a {
    public final ThemeLinearLayout a;
    public final LinearLayout b;
    public final ThemeImageView c;
    public final TextView d;
    public final TextView e;

    public C2469x7(ThemeLinearLayout themeLinearLayout, LinearLayout linearLayout, ThemeImageView themeImageView, TextView textView, TextView textView2) {
        this.a = themeLinearLayout;
        this.b = linearLayout;
        this.c = themeImageView;
        this.d = textView;
        this.e = textView2;
    }

    public static C2469x7 a(View view) {
        int i = 2131362986;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362986);
        if (linearLayout != null) {
            i = 2131364500;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364500);
            if (themeImageViewA != null) {
                i = 2131367312;
                TextView textView = (TextView) H5.b.a(view, 2131367312);
                if (textView != null) {
                    i = 2131367504;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367504);
                    if (textView2 != null) {
                        return new C2469x7((ThemeLinearLayout) view, linearLayout, themeImageViewA, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2469x7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560021, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
