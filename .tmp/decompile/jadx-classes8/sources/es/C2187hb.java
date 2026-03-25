package es;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;

/* JADX INFO: renamed from: es.hb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PcsettingNoAccountBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2187hb implements H5.a {
    public final ScrollView a;
    public final Button b;
    public final ScrollView c;

    public C2187hb(ScrollView scrollView, Button button, ScrollView scrollView2) {
        this.a = scrollView;
        this.b = button;
        this.c = scrollView2;
    }

    public static C2187hb a(View view) {
        Button button = (Button) H5.b.a(view, 2131363066);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363066)));
        }
        ScrollView scrollView = (ScrollView) view;
        return new C2187hb(scrollView, button, scrollView);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
