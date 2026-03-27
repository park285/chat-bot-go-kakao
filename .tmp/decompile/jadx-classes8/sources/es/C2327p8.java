package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.p8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KakaoAccountDeleteResultBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2327p8 implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final TdSquareButton c;
    public final TdSquareButton d;

    public C2327p8(ProtectionLayout protectionLayout, LinearLayout linearLayout, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = tdSquareButton;
        this.d = tdSquareButton2;
    }

    public static C2327p8 a(View view) {
        int i = 2131362986;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362986);
        if (linearLayout != null) {
            i = 2131366215;
            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366215);
            if (tdSquareButton != null) {
                i = 2131367624;
                TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131367624);
                if (tdSquareButton2 != null) {
                    return new C2327p8((ProtectionLayout) view, linearLayout, tdSquareButton, tdSquareButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2327p8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2327p8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560098, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
