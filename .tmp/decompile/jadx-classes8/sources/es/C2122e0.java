package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddFriendListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2122e0 implements H5.a {
    public final RelativeLayout a;
    public final ThemeTextView b;
    public final We c;
    public final ImageButton d;

    public C2122e0(RelativeLayout relativeLayout, ThemeTextView themeTextView, We we, ImageButton imageButton) {
        this.a = relativeLayout;
        this.b = themeTextView;
        this.c = we;
        this.d = imageButton;
    }

    public static C2122e0 a(View view) {
        int i = 2131365411;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
        if (themeTextViewA != null) {
            i = 2131365925;
            View viewA = H5.b.a(view, 2131365925);
            if (viewA != null) {
                We weA = We.a(viewA);
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366819);
                if (imageButton != null) {
                    return new C2122e0((RelativeLayout) view, themeTextViewA, weA, imageButton);
                }
                i = 2131366819;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2122e0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558512, viewGroup, false);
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
