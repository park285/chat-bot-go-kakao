package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ya, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiProfileAddDesignationItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2490ya implements H5.a {
    public final ThemeLinearLayout a;
    public final ThemeTextView b;
    public final SquircleImageView c;

    public C2490ya(ThemeLinearLayout themeLinearLayout, ThemeTextView themeTextView, SquircleImageView squircleImageView) {
        this.a = themeLinearLayout;
        this.b = themeTextView;
        this.c = squircleImageView;
    }

    public static C2490ya a(View view) {
        int i = 2131365416;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365416);
        if (themeTextViewA != null) {
            i = 2131366028;
            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131366028);
            if (squircleImageView != null) {
                return new C2490ya((ThemeLinearLayout) view, themeTextViewA, squircleImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2490ya c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560501, viewGroup, false);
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
