package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: compiled from: FriendListChipUpdatedFriendEntryViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U5 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final AppCompatImageView c;
    public final FrameLayout d;

    public U5(LinearLayout linearLayout, TextView textView, AppCompatImageView appCompatImageView, FrameLayout frameLayout) {
        this.a = linearLayout;
        this.b = textView;
        this.c = appCompatImageView;
        this.d = frameLayout;
    }

    public static U5 a(View view) {
        int i = 2131363260;
        TextView textView = (TextView) H5.b.a(view, 2131363260);
        if (textView != null) {
            i = 2131364182;
            AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131364182);
            if (appCompatImageViewA != null) {
                i = 2131364201;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364201);
                if (frameLayout != null) {
                    return new U5((LinearLayout) view, textView, appCompatImageViewA, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static U5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559579, viewGroup, false);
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
