package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.tv.player.widget.PlayPauseView;

/* JADX INFO: renamed from: es.bd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFullViewKtvPlayerControllerNormalLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2081bd implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final PlayPauseView d;
    public final Guideline e;
    public final View f;
    public final FrameLayout g;
    public final ConstraintLayout h;

    public C2081bd(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, PlayPauseView playPauseView, Guideline guideline, View view, FrameLayout frameLayout4, ConstraintLayout constraintLayout) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = frameLayout3;
        this.d = playPauseView;
        this.e = guideline;
        this.f = view;
        this.g = frameLayout4;
        this.h = constraintLayout;
    }

    public static C2081bd a(View view) {
        int i = 2131362221;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362221);
        if (frameLayout != null) {
            i = 2131362222;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362222);
            if (frameLayout2 != null) {
                i = 2131362456;
                PlayPauseView playPauseViewA = H5.b.a(view, 2131362456);
                if (playPauseViewA != null) {
                    i = 2131364085;
                    Guideline guidelineA = H5.b.a(view, 2131364085);
                    if (guidelineA != null) {
                        i = 2131364723;
                        View viewA = H5.b.a(view, 2131364723);
                        if (viewA != null) {
                            FrameLayout frameLayout3 = (FrameLayout) view;
                            i = 2131364727;
                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364727);
                            if (constraintLayoutA != null) {
                                return new C2081bd(frameLayout3, frameLayout, frameLayout2, playPauseViewA, guidelineA, viewA, frameLayout3, constraintLayoutA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
