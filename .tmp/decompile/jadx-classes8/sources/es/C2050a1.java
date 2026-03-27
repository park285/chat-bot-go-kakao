package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: renamed from: es.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangePhonenumberPasswordConfirmLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2050a1 implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final TdTextButton c;
    public final SettingInputWidget d;
    public final TdSquareButton e;

    public C2050a1(ScrollView scrollView, LinearLayout linearLayout, TdTextButton tdTextButton, SettingInputWidget settingInputWidget, TdSquareButton tdSquareButton) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = tdTextButton;
        this.d = settingInputWidget;
        this.e = tdSquareButton;
    }

    public static C2050a1 a(View view) {
        int i = 2131362986;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362986);
        if (linearLayout != null) {
            i = 2131363951;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131363951);
            if (tdTextButton != null) {
                i = 2131365702;
                SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131365702);
                if (settingInputWidgetA != null) {
                    i = 2131366819;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                    if (tdSquareButton != null) {
                        return new C2050a1((ScrollView) view, linearLayout, tdTextButton, settingInputWidgetA, tdSquareButton);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
