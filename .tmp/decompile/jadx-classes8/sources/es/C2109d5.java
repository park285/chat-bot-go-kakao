package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipEmptyTimelineViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2109d5 implements H5.a {
    public final LinearLayout a;
    public final TdEmptyView b;
    public final Space c;

    public C2109d5(LinearLayout linearLayout, TdEmptyView tdEmptyView, Space space) {
        this.a = linearLayout;
        this.b = tdEmptyView;
        this.c = space;
    }

    public static C2109d5 a(View view) {
        int i = 2131363469;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            i = 2131367243;
            Space space = (Space) H5.b.a(view, 2131367243);
            if (space != null) {
                return new C2109d5((LinearLayout) view, tdEmptyView, space);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2109d5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559532, viewGroup, false);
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
