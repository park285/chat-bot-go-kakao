package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: renamed from: es.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityAddFriendByIdBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2048a implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final TdEmptyView c;
    public final mh d;
    public final FrameLayout e;
    public final FragmentContainerView f;
    public final SettingInputWidget g;

    public C2048a(ScrollView scrollView, LinearLayout linearLayout, TdEmptyView tdEmptyView, mh mhVar, FrameLayout frameLayout, FragmentContainerView fragmentContainerView, SettingInputWidget settingInputWidget) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = tdEmptyView;
        this.d = mhVar;
        this.e = frameLayout;
        this.f = fragmentContainerView;
        this.g = settingInputWidget;
    }

    public static C2048a a(View view) {
        int i = 2131362947;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362947);
        if (linearLayout != null) {
            i = 2131363467;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363467);
            if (tdEmptyView != null) {
                i = 2131364413;
                View viewA = H5.b.a(view, 2131364413);
                if (viewA != null) {
                    mh mhVarA = mh.a(viewA);
                    i = 2131364414;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364414);
                    if (frameLayout != null) {
                        i = 2131365991;
                        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365991);
                        if (fragmentContainerViewA != null) {
                            i = 2131366367;
                            SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131366367);
                            if (settingInputWidgetA != null) {
                                return new C2048a((ScrollView) view, linearLayout, tdEmptyView, mhVarA, frameLayout, fragmentContainerViewA, settingInputWidgetA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2048a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2048a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558430, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
