package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.b6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabBirthdayFriendsEmptyViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2074b6 implements H5.a {
    public final LinearLayout a;
    public final Space b;
    public final TdEmptyView c;
    public final Space d;

    public C2074b6(LinearLayout linearLayout, Space space, TdEmptyView tdEmptyView, Space space2) {
        this.a = linearLayout;
        this.b = space;
        this.c = tdEmptyView;
        this.d = space2;
    }

    public static C2074b6 a(View view) {
        int i = 2131362327;
        Space space = (Space) H5.b.a(view, 2131362327);
        if (space != null) {
            i = 2131363511;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363511);
            if (tdEmptyView != null) {
                i = 2131367243;
                Space space2 = (Space) H5.b.a(view, 2131367243);
                if (space2 != null) {
                    return new C2074b6((LinearLayout) view, space, tdEmptyView, space2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2074b6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559587, viewGroup, false);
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
