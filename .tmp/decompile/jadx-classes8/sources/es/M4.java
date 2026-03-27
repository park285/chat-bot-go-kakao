package es;

import android.view.View;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdAppBar;

/* JADX INFO: compiled from: FragmentProfileSearchKeywordSettingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M4 implements H5.a {
    public final ProtectionLayout a;
    public final TdAppBar b;
    public final RecyclerView c;
    public final ProtectionLayout d;

    public M4(ProtectionLayout protectionLayout, TdAppBar tdAppBar, RecyclerView recyclerView, ProtectionLayout protectionLayout2) {
        this.a = protectionLayout;
        this.b = tdAppBar;
        this.c = recyclerView;
        this.d = protectionLayout2;
    }

    public static M4 a(View view) {
        int i = 2131362079;
        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362079);
        if (tdAppBar != null) {
            i = 2131364674;
            RecyclerView recyclerViewA = H5.b.a(view, 2131364674);
            if (recyclerViewA != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                return new M4(protectionLayout, tdAppBar, recyclerViewA, protectionLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
