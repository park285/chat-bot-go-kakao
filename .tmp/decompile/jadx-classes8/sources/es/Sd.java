package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: PlusfriendStoreItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Sd implements H5.a {
    public final RelativeLayout a;
    public final TextView b;
    public final ProfileView c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final TextView g;

    public Sd(RelativeLayout relativeLayout, TextView textView, ProfileView profileView, TextView textView2, FrameLayout frameLayout, TextView textView3, TextView textView4) {
        this.a = relativeLayout;
        this.b = textView;
        this.c = profileView;
        this.d = textView2;
        this.e = frameLayout;
        this.f = textView3;
        this.g = textView4;
    }

    public static Sd a(View view) {
        int i = 2131366755;
        TextView textView = (TextView) H5.b.a(view, 2131366755);
        if (textView != null) {
            i = 2131366756;
            ProfileView profileViewA = H5.b.a(view, 2131366756);
            if (profileViewA != null) {
                i = 2131366770;
                TextView textView2 = (TextView) H5.b.a(view, 2131366770);
                if (textView2 != null) {
                    i = 2131366771;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366771);
                    if (frameLayout != null) {
                        i = 2131366772;
                        TextView textView3 = (TextView) H5.b.a(view, 2131366772);
                        if (textView3 != null) {
                            i = 2131366775;
                            TextView textView4 = (TextView) H5.b.a(view, 2131366775);
                            if (textView4 != null) {
                                return new Sd((RelativeLayout) view, textView, profileViewA, textView2, frameLayout, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Sd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560807, viewGroup, false);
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
