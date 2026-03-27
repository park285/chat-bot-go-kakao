package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: FolderChatEditorFolderCreateViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3 implements H5.a {
    public final FrameLayout a;
    public final TdSquareButton b;
    public final FrameLayout c;

    public C3(FrameLayout frameLayout, TdSquareButton tdSquareButton, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = tdSquareButton;
        this.c = frameLayout2;
    }

    public static C3 a(View view) {
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131361980);
        if (tdSquareButton == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131361980)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C3(frameLayout, tdSquareButton, frameLayout);
    }

    public static C3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559433, viewGroup, false);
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
