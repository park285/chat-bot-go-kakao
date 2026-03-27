package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: renamed from: es.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentLinkifyWebLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2448w4 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;
    public final RelativeLayout c;
    public final EasyWebLayout d;

    public C2448w4(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView, RelativeLayout relativeLayout, EasyWebLayout easyWebLayout) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
        this.c = relativeLayout;
        this.d = easyWebLayout;
    }

    public static C2448w4 a(View view) {
        int i = 2131363504;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363504);
        if (tdEmptyView != null) {
            i = 2131365075;
            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365075);
            if (relativeLayout != null) {
                i = 2131365076;
                EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131365076);
                if (easyWebLayoutA != null) {
                    return new C2448w4((ConstraintLayout) view, tdEmptyView, relativeLayout, easyWebLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2448w4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2448w4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559487, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
