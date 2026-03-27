package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.friendv2.screen.maintab.widget.SectionExpandableButton;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: compiled from: FriendListChipBirthdayExpandButtonViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K5 implements H5.a {
    public final ThemeLinearLayout a;
    public final SectionExpandableButton b;

    public K5(ThemeLinearLayout themeLinearLayout, SectionExpandableButton sectionExpandableButton) {
        this.a = themeLinearLayout;
        this.b = sectionExpandableButton;
    }

    public static K5 a(View view) {
        SectionExpandableButton sectionExpandableButtonA = H5.b.a(view, 2131362514);
        if (sectionExpandableButtonA != null) {
            return new K5((ThemeLinearLayout) view, sectionExpandableButtonA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362514)));
    }

    public static K5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559569, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
