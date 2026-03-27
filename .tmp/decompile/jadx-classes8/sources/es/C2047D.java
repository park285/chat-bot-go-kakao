package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.D, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPlusFriendUnpublishedPostManageListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2047D implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final ThemeView c;
    public final RecyclerView d;
    public final FrameLayout e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final ThemeTextView h;

    public C2047D(ProtectionLayout protectionLayout, LinearLayout linearLayout, ThemeView themeView, RecyclerView recyclerView, FrameLayout frameLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = themeView;
        this.d = recyclerView;
        this.e = frameLayout;
        this.f = themeTextView;
        this.g = themeTextView2;
        this.h = themeTextView3;
    }

    public static C2047D a(View view) {
        int i = 2131364858;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364858);
        if (linearLayout != null) {
            i = 2131365028;
            ThemeView themeViewA = H5.b.a(view, 2131365028);
            if (themeViewA != null) {
                i = 2131366152;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                if (recyclerViewA != null) {
                    i = 2131366153;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366153);
                    if (frameLayout != null) {
                        i = 2131367021;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367021);
                        if (themeTextViewA != null) {
                            i = 2131367026;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367026);
                            if (themeTextViewA2 != null) {
                                i = 2131367070;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367070);
                                if (themeTextViewA3 != null) {
                                    return new C2047D((ProtectionLayout) view, linearLayout, themeViewA, recyclerViewA, frameLayout, themeTextViewA, themeTextViewA2, themeTextViewA3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2047D c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2047D d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558480, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
