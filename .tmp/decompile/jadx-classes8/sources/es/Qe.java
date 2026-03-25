package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.activity.friend.feed.ContentsTextView;

/* JADX INFO: compiled from: ProfileFeedSubVerticalBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Qe implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final ContentsTextView c;
    public final LinearLayout d;

    public Qe(LinearLayout linearLayout, TextView textView, ContentsTextView contentsTextView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = contentsTextView;
        this.d = linearLayout2;
    }

    public static Qe a(View view) {
        int i = 2131365958;
        TextView textView = (TextView) H5.b.a(view, 2131365958);
        if (textView != null) {
            i = 2131365982;
            ContentsTextView contentsTextViewA = H5.b.a(view, 2131365982);
            if (contentsTextViewA != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new Qe(linearLayout, textView, contentsTextViewA, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
