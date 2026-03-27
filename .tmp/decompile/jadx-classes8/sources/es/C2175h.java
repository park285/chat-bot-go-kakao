package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.kakao.talk.core.ui.widget.TdTextField;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityChatRoomProfileEditBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2175h implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TdTextField c;
    public final ProfileView d;
    public final NestedScrollView e;
    public final TopShadow f;

    public C2175h(ConstraintLayout constraintLayout, ImageView imageView, TdTextField tdTextField, ProfileView profileView, NestedScrollView nestedScrollView, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = tdTextField;
        this.d = profileView;
        this.e = nestedScrollView;
        this.f = topShadow;
    }

    public static C2175h a(View view) {
        int i = 2131363380;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363380);
        if (imageView != null) {
            i = 2131363387;
            TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131363387);
            if (tdTextField != null) {
                i = 2131365996;
                ProfileView profileViewA = H5.b.a(view, 2131365996);
                if (profileViewA != null) {
                    i = 2131366343;
                    NestedScrollView nestedScrollViewA = H5.b.a(view, 2131366343);
                    if (nestedScrollViewA != null) {
                        i = 2131367240;
                        TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                        if (topShadow != null) {
                            return new C2175h((ConstraintLayout) view, imageView, tdTextField, profileViewA, nestedScrollViewA, topShadow);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2175h c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2175h d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558443, viewGroup, false);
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
