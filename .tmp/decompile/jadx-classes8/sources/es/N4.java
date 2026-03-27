package es;

import android.view.View;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;

/* JADX INFO: compiled from: FragmentProfileSearchSettingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class N4 implements H5.a {
    public final ProtectionLayout a;
    public final TdAppBar b;
    public final ProtectionLayout c;
    public final C2407u d;

    public N4(ProtectionLayout protectionLayout, TdAppBar tdAppBar, ProtectionLayout protectionLayout2, C2407u c2407u) {
        this.a = protectionLayout;
        this.b = tdAppBar;
        this.c = protectionLayout2;
        this.d = c2407u;
    }

    public static N4 a(View view) {
        int i = 2131362079;
        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362079);
        if (tdAppBar != null) {
            ProtectionLayout protectionLayout = (ProtectionLayout) view;
            View viewA = H5.b.a(view, 2131366492);
            if (viewA != null) {
                return new N4(protectionLayout, tdAppBar, protectionLayout, C2407u.a(viewA));
            }
            i = 2131366492;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
