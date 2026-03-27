package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: renamed from: es.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMarketingAgreementBottomsheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2502z4 implements H5.a {
    public final RelativeLayout a;
    public final EasyWebLayout b;

    public C2502z4(RelativeLayout relativeLayout, EasyWebLayout easyWebLayout) {
        this.a = relativeLayout;
        this.b = easyWebLayout;
    }

    public static C2502z4 a(View view) {
        EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131367809);
        if (easyWebLayoutA != null) {
            return new C2502z4((RelativeLayout) view, easyWebLayoutA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367809)));
    }

    public static C2502z4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2502z4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559490, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
