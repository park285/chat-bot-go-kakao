package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.plusfriend.view.PlusFriendSubInfoInputLayout;
import com.kakao.talk.plusfriend.view.PlusFriendSubInfoSelectLayout;

/* JADX INFO: renamed from: es.qc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentProfileCreateInputBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2349qc implements H5.a {
    public final FrameLayout a;
    public final LinearLayout b;
    public final ScrollView c;
    public final PlusFriendSubInfoSelectLayout d;
    public final PlusFriendSubInfoInputLayout e;
    public final PlusFriendSubInfoInputLayout f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public C2349qc(FrameLayout frameLayout, LinearLayout linearLayout, ScrollView scrollView, PlusFriendSubInfoSelectLayout plusFriendSubInfoSelectLayout, PlusFriendSubInfoInputLayout plusFriendSubInfoInputLayout, PlusFriendSubInfoInputLayout plusFriendSubInfoInputLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = frameLayout;
        this.b = linearLayout;
        this.c = scrollView;
        this.d = plusFriendSubInfoSelectLayout;
        this.e = plusFriendSubInfoInputLayout;
        this.f = plusFriendSubInfoInputLayout2;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
    }

    public static C2349qc a(View view) {
        int i = 2131365101;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365101);
        if (linearLayout != null) {
            i = 2131366343;
            ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366343);
            if (scrollView != null) {
                i = 2131366797;
                PlusFriendSubInfoSelectLayout plusFriendSubInfoSelectLayoutA = H5.b.a(view, 2131366797);
                if (plusFriendSubInfoSelectLayoutA != null) {
                    i = 2131366798;
                    PlusFriendSubInfoInputLayout plusFriendSubInfoInputLayoutA = H5.b.a(view, 2131366798);
                    if (plusFriendSubInfoInputLayoutA != null) {
                        i = 2131366799;
                        PlusFriendSubInfoInputLayout plusFriendSubInfoInputLayoutA2 = H5.b.a(view, 2131366799);
                        if (plusFriendSubInfoInputLayoutA2 != null) {
                            i = 2131367337;
                            TextView textView = (TextView) H5.b.a(view, 2131367337);
                            if (textView != null) {
                                i = 2131367338;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367338);
                                if (textView2 != null) {
                                    i = 2131367339;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367339);
                                    if (textView3 != null) {
                                        i = 2131367433;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131367433);
                                        if (textView4 != null) {
                                            return new C2349qc((FrameLayout) view, linearLayout, scrollView, plusFriendSubInfoSelectLayoutA, plusFriendSubInfoInputLayoutA, plusFriendSubInfoInputLayoutA2, textView, textView2, textView3, textView4);
                                        }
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

    public static C2349qc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560701, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
