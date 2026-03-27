package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.ja, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionGlobalProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2221ja implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final ProfileView c;
    public final ThemeLinearLayout d;
    public final TextView e;
    public final ThemeTextView f;

    public C2221ja(LinearLayout linearLayout, ImageView imageView, ProfileView profileView, ThemeLinearLayout themeLinearLayout, TextView textView, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = profileView;
        this.d = themeLinearLayout;
        this.e = textView;
        this.f = themeTextView;
    }

    public static C2221ja a(View view) {
        int i = 2131363500;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363500);
        if (imageView != null) {
            i = 2131365925;
            ProfileView profileViewA = H5.b.a(view, 2131365925);
            if (profileViewA != null) {
                i = 2131366006;
                ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131366006);
                if (themeLinearLayoutA != null) {
                    i = 2131367646;
                    TextView textView = (TextView) H5.b.a(view, 2131367646);
                    if (textView != null) {
                        i = 2131367647;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367647);
                        if (themeTextViewA != null) {
                            return new C2221ja((LinearLayout) view, imageView, profileViewA, themeLinearLayoutA, textView, themeTextViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2221ja c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560454, viewGroup, false);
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
