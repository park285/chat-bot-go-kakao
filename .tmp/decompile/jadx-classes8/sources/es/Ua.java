package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: NewChatOrFriendActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ua implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final FrameLayout c;
    public final ThemeTextView d;
    public final Toolbar e;

    public Ua(LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, ThemeTextView themeTextView, Toolbar toolbar) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = frameLayout;
        this.d = themeTextView;
        this.e = toolbar;
    }

    public static Ua a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = 2131362986;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362986);
        if (frameLayout != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                i = 2131367184;
                Toolbar toolbarA = H5.b.a(view, 2131367184);
                if (toolbarA != null) {
                    return new Ua(linearLayout, linearLayout, frameLayout, themeTextViewA, toolbarA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ua c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ua d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560535, viewGroup, false);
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
