package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.kspanwidget.KSpanTextView;

/* JADX INFO: compiled from: LocalChatRoomListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A9 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final ThemeImageView c;
    public final ImageButton d;
    public final RecyclingImageView e;
    public final ThemeImageView f;
    public final KSpanTextView g;
    public final ConstraintLayout h;
    public final TdCheckBox i;
    public final FrameLayout j;
    public final ThemeImageView k;
    public final SquircleImageView l;
    public final ConstraintLayout m;
    public final ThemeTextView n;
    public final ThemeTextView o;
    public final ThemeTextView p;
    public final ConstraintLayout q;
    public final TextView r;

    public A9(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, ThemeImageView themeImageView, ImageButton imageButton, RecyclingImageView recyclingImageView, ThemeImageView themeImageView2, KSpanTextView kSpanTextView, ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, FrameLayout frameLayout, ThemeImageView themeImageView3, SquircleImageView squircleImageView, ConstraintLayout constraintLayout2, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ConstraintLayout constraintLayout3, TextView textView) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = themeImageView;
        this.d = imageButton;
        this.e = recyclingImageView;
        this.f = themeImageView2;
        this.g = kSpanTextView;
        this.h = constraintLayout;
        this.i = tdCheckBox;
        this.j = frameLayout;
        this.k = themeImageView3;
        this.l = squircleImageView;
        this.m = constraintLayout2;
        this.n = themeTextView;
        this.o = themeTextView2;
        this.p = themeTextView3;
        this.q = constraintLayout3;
        this.r = textView;
    }

    public static A9 a(View view) {
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        int i = 2131363181;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131363181);
        if (themeImageViewA != null) {
            i = 2131363317;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363317);
            if (imageButton != null) {
                i = 2131363423;
                RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131363423);
                if (recyclingImageViewA != null) {
                    i = 2131364213;
                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364213);
                    if (themeImageViewA2 != null) {
                        i = 2131364800;
                        KSpanTextView kSpanTextViewA = H5.b.a(view, 2131364800);
                        if (kSpanTextViewA != null) {
                            i = 2131364866;
                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364866);
                            if (constraintLayoutA != null) {
                                i = 2131364953;
                                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131364953);
                                if (tdCheckBox != null) {
                                    i = 2131364954;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364954);
                                    if (frameLayout != null) {
                                        i = 2131365571;
                                        ThemeImageView themeImageViewA3 = H5.b.a(view, 2131365571);
                                        if (themeImageViewA3 != null) {
                                            i = 2131365925;
                                            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365925);
                                            if (squircleImageView != null) {
                                                i = 2131366241;
                                                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131366241);
                                                if (constraintLayoutA2 != null) {
                                                    i = 2131367144;
                                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367144);
                                                    if (themeTextViewA != null) {
                                                        i = 2131367154;
                                                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                                                        if (themeTextViewA2 != null) {
                                                            i = 2131367620;
                                                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367620);
                                                            if (themeTextViewA3 != null) {
                                                                i = 2131367621;
                                                                ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131367621);
                                                                if (constraintLayoutA3 != null) {
                                                                    i = 2131367622;
                                                                    TextView textView = (TextView) H5.b.a(view, 2131367622);
                                                                    if (textView != null) {
                                                                        return new A9(themeConstraintLayout, themeConstraintLayout, themeImageViewA, imageButton, recyclingImageViewA, themeImageViewA2, kSpanTextViewA, constraintLayoutA, tdCheckBox, frameLayout, themeImageViewA3, squircleImageView, constraintLayoutA2, themeTextViewA, themeTextViewA2, themeTextViewA3, constraintLayoutA3, textView);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
