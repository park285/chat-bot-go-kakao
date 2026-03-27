package es;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: es.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotServiceDescBulletItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2248l1 implements H5.a {
    public final TextView a;
    public final TextView b;

    public C2248l1(TextView textView, TextView textView2) {
        this.a = textView;
        this.b = textView2;
    }

    public static C2248l1 a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new C2248l1(textView, textView);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextView getRoot() {
        return this.a;
    }
}
