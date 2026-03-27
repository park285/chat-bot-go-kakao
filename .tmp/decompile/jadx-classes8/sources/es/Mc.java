package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.RoundConstraintLayout;

/* JADX INFO: compiled from: PlusFriendReportItemImageThumbViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Mc implements H5.a {
    public final RoundConstraintLayout a;
    public final ThemeImageView b;
    public final RecyclingImageView c;

    public Mc(RoundConstraintLayout roundConstraintLayout, ThemeImageView themeImageView, RecyclingImageView recyclingImageView) {
        this.a = roundConstraintLayout;
        this.b = themeImageView;
        this.c = recyclingImageView;
    }

    public static Mc a(View view) {
        int i = 2131363166;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131363166);
        if (themeImageViewA != null) {
            i = 2131367121;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131367121);
            if (recyclingImageViewA != null) {
                return new Mc((RoundConstraintLayout) view, themeImageViewA, recyclingImageViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Mc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560742, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundConstraintLayout getRoot() {
        return this.a;
    }
}
