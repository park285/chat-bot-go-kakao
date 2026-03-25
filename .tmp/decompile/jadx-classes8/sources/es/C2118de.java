package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.widget.CommonVideoLayout;

/* JADX INFO: renamed from: es.de, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileBoardBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2118de implements H5.a {
    public final ConstraintLayout a;
    public final TdAppBar b;
    public final TextView c;
    public final View d;
    public final View e;
    public final SubsamplingScaleImageView f;
    public final CommonVideoLayout g;

    public C2118de(ConstraintLayout constraintLayout, TdAppBar tdAppBar, TextView textView, View view, View view2, SubsamplingScaleImageView subsamplingScaleImageView, CommonVideoLayout commonVideoLayout) {
        this.a = constraintLayout;
        this.b = tdAppBar;
        this.c = textView;
        this.d = view;
        this.e = view2;
        this.f = subsamplingScaleImageView;
        this.g = commonVideoLayout;
    }

    public static C2118de a(View view) {
        int i = 2131362079;
        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362079);
        if (tdAppBar != null) {
            i = 2131363141;
            TextView textView = (TextView) H5.b.a(view, 2131363141);
            if (textView != null) {
                i = 2131364044;
                View viewA = H5.b.a(view, 2131364044);
                if (viewA != null) {
                    i = 2131364045;
                    View viewA2 = H5.b.a(view, 2131364045);
                    if (viewA2 != null) {
                        i = 2131365996;
                        SubsamplingScaleImageView subsamplingScaleImageViewA = H5.b.a(view, 2131365996);
                        if (subsamplingScaleImageViewA != null) {
                            i = 2131366025;
                            CommonVideoLayout commonVideoLayoutA = H5.b.a(view, 2131366025);
                            if (commonVideoLayoutA != null) {
                                return new C2118de((ConstraintLayout) view, tdAppBar, textView, viewA, viewA2, subsamplingScaleImageViewA, commonVideoLayoutA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2118de c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2118de d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560838, viewGroup, false);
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
