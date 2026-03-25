package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.profile.ui.view.PullDownDismissLayout;

/* JADX INFO: compiled from: OlkProfileActivityLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Za implements H5.a {
    public final PullDownDismissLayout a;
    public final AppCompatImageButton b;
    public final FragmentContainerView c;
    public final PullDownDismissLayout d;
    public final FrameLayout e;

    public Za(PullDownDismissLayout pullDownDismissLayout, AppCompatImageButton appCompatImageButton, FragmentContainerView fragmentContainerView, PullDownDismissLayout pullDownDismissLayout2, FrameLayout frameLayout) {
        this.a = pullDownDismissLayout;
        this.b = appCompatImageButton;
        this.c = fragmentContainerView;
        this.d = pullDownDismissLayout2;
        this.e = frameLayout;
    }

    public static Za a(View view) {
        int i = 2131362856;
        AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131362856);
        if (appCompatImageButtonA != null) {
            i = 2131363958;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
            if (fragmentContainerViewA != null) {
                PullDownDismissLayout pullDownDismissLayout = (PullDownDismissLayout) view;
                i = 2131365435;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365435);
                if (frameLayout != null) {
                    return new Za(pullDownDismissLayout, appCompatImageButtonA, fragmentContainerViewA, pullDownDismissLayout, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Za c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Za d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560560, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PullDownDismissLayout getRoot() {
        return this.a;
    }
}
