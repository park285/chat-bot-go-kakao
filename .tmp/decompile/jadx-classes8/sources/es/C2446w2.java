package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.kakao.talk.widget.CommonCountButtonToolbar;

/* JADX INFO: renamed from: es.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomAndFriendPickerActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2446w2 implements H5.a {
    public final ProtectionLayout a;
    public final View b;
    public final ViewPager2 c;
    public final TabLayout d;
    public final CommonCountButtonToolbar e;

    public C2446w2(ProtectionLayout protectionLayout, View view, ViewPager2 viewPager2, TabLayout tabLayout, CommonCountButtonToolbar commonCountButtonToolbar) {
        this.a = protectionLayout;
        this.b = view;
        this.c = viewPager2;
        this.d = tabLayout;
        this.e = commonCountButtonToolbar;
    }

    public static C2446w2 a(View view) {
        int i = 2131362282;
        View viewA = H5.b.a(view, 2131362282);
        if (viewA != null) {
            i = 2131365670;
            ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
            if (viewPager2A != null) {
                i = 2131366879;
                TabLayout tabLayoutA = H5.b.a(view, 2131366879);
                if (tabLayoutA != null) {
                    i = 2131367184;
                    CommonCountButtonToolbar commonCountButtonToolbarA = H5.b.a(view, 2131367184);
                    if (commonCountButtonToolbarA != null) {
                        return new C2446w2((ProtectionLayout) view, viewA, viewPager2A, tabLayoutA, commonCountButtonToolbarA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2446w2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2446w2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559188, viewGroup, false);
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
