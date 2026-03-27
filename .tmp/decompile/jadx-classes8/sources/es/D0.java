package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;

/* JADX INFO: compiled from: AuthenticatorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D0 implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final TdCircleProgressIndicator c;
    public final ViewStub d;

    public D0(FrameLayout frameLayout, FrameLayout frameLayout2, TdCircleProgressIndicator tdCircleProgressIndicator, ViewStub viewStub) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = tdCircleProgressIndicator;
        this.d = viewStub;
    }

    public static D0 a(View view) {
        int i = 2131362986;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362986);
        if (frameLayout != null) {
            i = 2131366033;
            TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366033);
            if (tdCircleProgressIndicator != null) {
                i = 2131367748;
                ViewStub viewStub = (ViewStub) H5.b.a(view, 2131367748);
                if (viewStub != null) {
                    return new D0((FrameLayout) view, frameLayout, tdCircleProgressIndicator, viewStub);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static D0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static D0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558555, viewGroup, false);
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
