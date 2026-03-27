package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.plusfriend.view.MaxHeightRecyclerView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.mc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentDialogCategorySelectBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2277mc implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final MaxHeightRecyclerView d;
    public final Space e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final View h;
    public final Zb i;

    public C2277mc(ProtectionLayout protectionLayout, LinearLayout linearLayout, LinearLayout linearLayout2, MaxHeightRecyclerView maxHeightRecyclerView, Space space, ThemeTextView themeTextView, ThemeTextView themeTextView2, View view, Zb zb) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = maxHeightRecyclerView;
        this.e = space;
        this.f = themeTextView;
        this.g = themeTextView2;
        this.h = view;
        this.i = zb;
    }

    public static C2277mc a(View view) {
        int i = 2131365090;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365090);
        if (linearLayout != null) {
            i = 2131365101;
            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365101);
            if (linearLayout2 != null) {
                i = 2131366121;
                MaxHeightRecyclerView maxHeightRecyclerViewA = H5.b.a(view, 2131366121);
                if (maxHeightRecyclerViewA != null) {
                    i = 2131366646;
                    Space space = (Space) H5.b.a(view, 2131366646);
                    if (space != null) {
                        i = 2131367310;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367310);
                        if (themeTextViewA != null) {
                            i = 2131367420;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367420);
                            if (themeTextViewA2 != null) {
                                i = 2131367664;
                                View viewA = H5.b.a(view, 2131367664);
                                if (viewA != null) {
                                    i = 2131367680;
                                    View viewA2 = H5.b.a(view, 2131367680);
                                    if (viewA2 != null) {
                                        return new C2277mc((ProtectionLayout) view, linearLayout, linearLayout2, maxHeightRecyclerViewA, space, themeTextViewA, themeTextViewA2, viewA, Zb.a(viewA2));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2277mc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560695, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
