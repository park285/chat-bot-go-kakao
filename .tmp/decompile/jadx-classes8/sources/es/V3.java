package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.kakao.talk.bizplugin.widget.BizPluginContainerLayout;

/* JADX INFO: compiled from: FragmentBizpluginBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V3 implements H5.a {
    public final BizPluginContainerLayout a;
    public final FrameLayout b;
    public final RelativeLayout c;
    public final View d;

    public V3(BizPluginContainerLayout bizPluginContainerLayout, FrameLayout frameLayout, RelativeLayout relativeLayout, View view) {
        this.a = bizPluginContainerLayout;
        this.b = frameLayout;
        this.c = relativeLayout;
        this.d = view;
    }

    public static V3 a(View view) {
        int i = 2131362241;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362241);
        if (frameLayout != null) {
            i = 2131362246;
            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362246);
            if (relativeLayout != null) {
                i = 2131367656;
                View viewA = H5.b.a(view, 2131367656);
                if (viewA != null) {
                    return new V3((BizPluginContainerLayout) view, frameLayout, relativeLayout, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static V3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559457, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BizPluginContainerLayout getRoot() {
        return this.a;
    }
}
