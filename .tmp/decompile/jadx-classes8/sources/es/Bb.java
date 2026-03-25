package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.ui.TchCircularViewPager;
import com.kakao.talk.plusfriend.view.MultiProgressBar;

/* JADX INFO: compiled from: PlusBrandTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Bb implements H5.a {
    public final ConstraintLayout a;
    public final MultiProgressBar b;
    public final TchCircularViewPager c;

    public Bb(ConstraintLayout constraintLayout, MultiProgressBar multiProgressBar, TchCircularViewPager tchCircularViewPager) {
        this.a = constraintLayout;
        this.b = multiProgressBar;
        this.c = tchCircularViewPager;
    }

    public static Bb a(View view) {
        int i = 2131366033;
        MultiProgressBar multiProgressBarA = H5.b.a(view, 2131366033);
        if (multiProgressBarA != null) {
            i = 2131367745;
            TchCircularViewPager tchCircularViewPagerA = H5.b.a(view, 2131367745);
            if (tchCircularViewPagerA != null) {
                return new Bb((ConstraintLayout) view, multiProgressBarA, tchCircularViewPagerA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Bb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560643, viewGroup, false);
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
