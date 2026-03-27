package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.plusfriend.view.ContentsView;

/* JADX INFO: compiled from: PlusPostDescriptionTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Cd implements H5.a {
    public final ContentsView a;
    public final ContentsView b;

    public Cd(ContentsView contentsView, ContentsView contentsView2) {
        this.a = contentsView;
        this.b = contentsView2;
    }

    public static Cd a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ContentsView contentsView = (ContentsView) view;
        return new Cd(contentsView, contentsView);
    }

    public static Cd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560788, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentsView getRoot() {
        return this.a;
    }
}
