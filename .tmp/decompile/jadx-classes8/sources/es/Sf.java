package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.media.widget.MediaTrimView;

/* JADX INFO: compiled from: SocialVideoEditorTrimLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Sf implements H5.a {
    public final LinearLayout a;
    public final MediaTrimView b;
    public final LinearLayout c;

    public Sf(LinearLayout linearLayout, MediaTrimView mediaTrimView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = mediaTrimView;
        this.c = linearLayout2;
    }

    public static Sf a(View view) {
        MediaTrimView mediaTrimViewA = H5.b.a(view, 2131365226);
        if (mediaTrimViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365226)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new Sf(linearLayout, mediaTrimViewA, linearLayout);
    }

    public static Sf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561553, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
