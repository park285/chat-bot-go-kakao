package es;

import android.view.View;
import android.widget.LinearLayout;
import com.kakao.talk.activity.friend.feed.ContentsTextView;

/* JADX INFO: compiled from: ProfileFeedSubHorizontalBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Pe implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final ContentsTextView c;

    public Pe(LinearLayout linearLayout, LinearLayout linearLayout2, ContentsTextView contentsTextView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = contentsTextView;
    }

    public static Pe a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        ContentsTextView contentsTextViewA = H5.b.a(view, 2131365982);
        if (contentsTextViewA != null) {
            return new Pe(linearLayout, linearLayout, contentsTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365982)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
