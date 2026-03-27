package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: CommonCountButtonToolbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D2 implements H5.a {
    public final View a;
    public final TextView b;
    public final TextView c;
    public final ProfileView d;
    public final TextView e;

    public D2(View view, TextView textView, TextView textView2, ProfileView profileView, TextView textView3) {
        this.a = view;
        this.b = textView;
        this.c = textView2;
        this.d = profileView;
        this.e = textView3;
    }

    public static D2 a(View view) {
        int i = 2131362514;
        TextView textView = (TextView) H5.b.a(view, 2131362514);
        if (textView != null) {
            i = 2131363024;
            TextView textView2 = (TextView) H5.b.a(view, 2131363024);
            if (textView2 != null) {
                i = 2131365925;
                ProfileView profileViewA = H5.b.a(view, 2131365925);
                if (profileViewA != null) {
                    i = 2131367154;
                    TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                    if (textView3 != null) {
                        return new D2(view, textView, textView2, profileViewA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static D2 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131559283, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
