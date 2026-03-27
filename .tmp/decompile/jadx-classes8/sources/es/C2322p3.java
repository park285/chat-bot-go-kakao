package es;

import android.view.View;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: renamed from: es.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmptyChatItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2322p3 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final TdEmptyView c;

    public C2322p3(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, TdEmptyView tdEmptyView) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = tdEmptyView;
    }

    public static C2322p3 a(View view) {
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366838);
        if (tdEmptyView != null) {
            return new C2322p3(themeConstraintLayout, themeConstraintLayout, tdEmptyView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366838)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
