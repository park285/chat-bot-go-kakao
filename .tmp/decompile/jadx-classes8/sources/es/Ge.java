package es;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ProfileFeedHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ge implements H5.a {
    public final LinearLayout a;
    public final ProfileView b;
    public final LinearLayout c;
    public final ImageButton d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;

    public Ge(LinearLayout linearLayout, ProfileView profileView, LinearLayout linearLayout2, ImageButton imageButton, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = linearLayout;
        this.b = profileView;
        this.c = linearLayout2;
        this.d = imageButton;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
    }

    public static Ge a(View view) {
        int i = 2131365970;
        ProfileView profileViewA = H5.b.a(view, 2131365970);
        if (profileViewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = 2131365972;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365972);
            if (imageButton != null) {
                i = 2131365973;
                TextView textView = (TextView) H5.b.a(view, 2131365973);
                if (textView != null) {
                    i = 2131365974;
                    TextView textView2 = (TextView) H5.b.a(view, 2131365974);
                    if (textView2 != null) {
                        i = 2131365975;
                        TextView textView3 = (TextView) H5.b.a(view, 2131365975);
                        if (textView3 != null) {
                            i = 2131365976;
                            TextView textView4 = (TextView) H5.b.a(view, 2131365976);
                            if (textView4 != null) {
                                return new Ge(linearLayout, profileViewA, linearLayout, imageButton, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
