package es;

import android.view.View;
import android.widget.TextView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: renamed from: es.v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutBackToReplyBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2434v8 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final TextView b;

    public C2434v8(ConstraintLayoutWithShadow constraintLayoutWithShadow, TextView textView) {
        this.a = constraintLayoutWithShadow;
        this.b = textView;
    }

    public static C2434v8 a(View view) {
        TextView textView = (TextView) H5.b.a(view, 2131367311);
        if (textView != null) {
            return new C2434v8((ConstraintLayoutWithShadow) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367311)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
