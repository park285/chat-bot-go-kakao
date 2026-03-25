package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: compiled from: FolderChatEditorDisableFolderViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A3 implements H5.a {
    public final FrameLayout a;
    public final View b;
    public final MaterialCardView c;
    public final TextView d;
    public final TdRoundButton e;
    public final FrameLayout f;

    public A3(FrameLayout frameLayout, View view, MaterialCardView materialCardView, TextView textView, TdRoundButton tdRoundButton, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = view;
        this.c = materialCardView;
        this.d = textView;
        this.e = tdRoundButton;
        this.f = frameLayout2;
    }

    public static A3 a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131363927;
            MaterialCardView materialCardViewA = H5.b.a(view, 2131363927);
            if (materialCardViewA != null) {
                i = 2131363928;
                TextView textView = (TextView) H5.b.a(view, 2131363928);
                if (textView != null) {
                    i = 2131363930;
                    TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131363930);
                    if (tdRoundButton != null) {
                        FrameLayout frameLayout = (FrameLayout) view;
                        return new A3(frameLayout, viewA, materialCardViewA, textView, tdRoundButton, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static A3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559431, viewGroup, false);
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
