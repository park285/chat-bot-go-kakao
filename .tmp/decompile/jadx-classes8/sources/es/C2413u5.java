package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;

/* JADX INFO: renamed from: es.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSuggestSlotHeaderViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2413u5 implements H5.a {
    public final FriendTabConstraintWrapLinearLayout a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

    public C2413u5(FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2) {
        this.a = friendTabConstraintWrapLinearLayout;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = textView2;
    }

    public static C2413u5 a(View view) {
        int i = 2131362095;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362095);
        if (imageView != null) {
            i = 2131363024;
            TextView textView = (TextView) H5.b.a(view, 2131363024);
            if (textView != null) {
                i = 2131364182;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364182);
                if (imageView2 != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        return new C2413u5((FriendTabConstraintWrapLinearLayout) view, imageView, textView, imageView2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2413u5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559549, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendTabConstraintWrapLinearLayout getRoot() {
        return this.a;
    }
}
