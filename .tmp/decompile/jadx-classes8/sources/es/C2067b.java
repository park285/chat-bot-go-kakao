package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.widget.CountryPhoneNumberInputWidget;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: renamed from: es.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityAddFriendsByPhoneNumberBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2067b implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final ScrollView c;
    public final SettingInputWidget d;
    public final TextView e;
    public final CountryPhoneNumberInputWidget f;
    public final FragmentContainerView g;
    public final C2256l9 h;

    public C2067b(ScrollView scrollView, LinearLayout linearLayout, ScrollView scrollView2, SettingInputWidget settingInputWidget, TextView textView, CountryPhoneNumberInputWidget countryPhoneNumberInputWidget, FragmentContainerView fragmentContainerView, C2256l9 c2256l9) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = scrollView2;
        this.d = settingInputWidget;
        this.e = textView;
        this.f = countryPhoneNumberInputWidget;
        this.g = fragmentContainerView;
        this.h = c2256l9;
    }

    public static C2067b a(View view) {
        int i = 2131362986;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362986);
        if (linearLayout != null) {
            ScrollView scrollView = (ScrollView) view;
            i = 2131363978;
            SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131363978);
            if (settingInputWidgetA != null) {
                i = 2131365578;
                TextView textView = (TextView) H5.b.a(view, 2131365578);
                if (textView != null) {
                    i = 2131365766;
                    CountryPhoneNumberInputWidget countryPhoneNumberInputWidgetA = H5.b.a(view, 2131365766);
                    if (countryPhoneNumberInputWidgetA != null) {
                        i = 2131365991;
                        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365991);
                        if (fragmentContainerViewA != null) {
                            i = 2131367280;
                            View viewA = H5.b.a(view, 2131367280);
                            if (viewA != null) {
                                return new C2067b(scrollView, linearLayout, scrollView, settingInputWidgetA, textView, countryPhoneNumberInputWidgetA, fragmentContainerViewA, C2256l9.a(viewA));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2067b c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2067b d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558431, viewGroup, false);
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
