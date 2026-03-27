package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: renamed from: es.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSuggestStatusMessageExpandButtonViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2431v5 implements H5.a {
    public final FrameLayout a;
    public final MaterialButton b;

    public C2431v5(FrameLayout frameLayout, MaterialButton materialButton) {
        this.a = frameLayout;
        this.b = materialButton;
    }

    public static C2431v5 a(View view) {
        MaterialButton materialButtonA = H5.b.a(view, 2131362514);
        if (materialButtonA != null) {
            return new C2431v5((FrameLayout) view, materialButtonA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362514)));
    }

    public static C2431v5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559550, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
