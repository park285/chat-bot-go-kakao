package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.ec, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponEmptyFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2134ec implements H5.a {
    public final CardView a;
    public final Button b;
    public final TextView c;
    public final ProfileView d;
    public final TextView e;

    public C2134ec(CardView cardView, Button button, TextView textView, ProfileView profileView, TextView textView2) {
        this.a = cardView;
        this.b = button;
        this.c = textView;
        this.d = profileView;
        this.e = textView2;
    }

    public static C2134ec a(View view) {
        int i = 2131363046;
        Button button = (Button) H5.b.a(view, 2131363046);
        if (button != null) {
            i = 2131363047;
            TextView textView = (TextView) H5.b.a(view, 2131363047);
            if (textView != null) {
                i = 2131363048;
                ProfileView profileViewA = H5.b.a(view, 2131363048);
                if (profileViewA != null) {
                    i = 2131363049;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363049);
                    if (textView2 != null) {
                        return new C2134ec((CardView) view, button, textView, profileViewA, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2134ec c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2134ec d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560684, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
