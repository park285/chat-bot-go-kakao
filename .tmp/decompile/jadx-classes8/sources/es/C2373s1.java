package es;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatMemberProfileItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2373s1 implements H5.a {
    public final RelativeLayout a;
    public final ProfileView b;
    public final View c;
    public final TextView d;

    public C2373s1(RelativeLayout relativeLayout, ProfileView profileView, View view, TextView textView) {
        this.a = relativeLayout;
        this.b = profileView;
        this.c = view;
        this.d = textView;
    }

    public static C2373s1 a(View view) {
        int i = 2131365925;
        ProfileView profileViewA = H5.b.a(view, 2131365925);
        if (profileViewA != null) {
            i = 2131366780;
            View viewA = H5.b.a(view, 2131366780);
            if (viewA != null) {
                i = 2131367415;
                TextView textView = (TextView) H5.b.a(view, 2131367415);
                if (textView != null) {
                    return new C2373s1((RelativeLayout) view, profileViewA, viewA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
