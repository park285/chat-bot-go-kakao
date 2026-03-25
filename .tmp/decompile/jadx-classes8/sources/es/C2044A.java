package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.A, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPlusFriendPostWriteBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2044A implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final ThemeImageView c;
    public final ThemeImageView d;
    public final ThemeImageView e;
    public final FrameLayout f;
    public final RecyclerView g;
    public final ThemeTextView h;
    public final RelativeLayout i;

    public C2044A(ProtectionLayout protectionLayout, LinearLayout linearLayout, ThemeImageView themeImageView, ThemeImageView themeImageView2, ThemeImageView themeImageView3, FrameLayout frameLayout, RecyclerView recyclerView, ThemeTextView themeTextView, RelativeLayout relativeLayout) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = themeImageView;
        this.d = themeImageView2;
        this.e = themeImageView3;
        this.f = frameLayout;
        this.g = recyclerView;
        this.h = themeTextView;
        this.i = relativeLayout;
    }

    public static C2044A a(View view) {
        int i = 2131362947;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362947);
        if (linearLayout != null) {
            i = 2131364207;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364207);
            if (themeImageViewA != null) {
                i = 2131364212;
                ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364212);
                if (themeImageViewA2 != null) {
                    i = 2131364214;
                    ThemeImageView themeImageViewA3 = H5.b.a(view, 2131364214);
                    if (themeImageViewA3 != null) {
                        i = 2131364931;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364931);
                        if (frameLayout != null) {
                            i = 2131366152;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                            if (recyclerViewA != null) {
                                i = 2131367041;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131367041);
                                if (themeTextViewA != null) {
                                    i = 2131367183;
                                    RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131367183);
                                    if (relativeLayout != null) {
                                        return new C2044A((ProtectionLayout) view, linearLayout, themeImageViewA, themeImageViewA2, themeImageViewA3, frameLayout, recyclerViewA, themeTextViewA, relativeLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2044A c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2044A d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558477, viewGroup, false);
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
