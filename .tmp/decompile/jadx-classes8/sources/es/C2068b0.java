package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.main.sheet.SheetItemView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddChatFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2068b0 implements H5.a {
    public final RelativeLayout a;
    public final TdSquareButton b;
    public final View c;
    public final TdSquareButton d;
    public final ViewStub e;
    public final SheetItemView f;
    public final SheetItemView g;
    public final ThemeTextView h;
    public final ThemeImageView i;
    public final ConstraintLayout j;
    public final ThemeTextView k;
    public final ThemeLinearLayout l;
    public final SheetItemView m;
    public final SheetItemView n;

    public C2068b0(RelativeLayout relativeLayout, TdSquareButton tdSquareButton, View view, TdSquareButton tdSquareButton2, ViewStub viewStub, SheetItemView sheetItemView, SheetItemView sheetItemView2, ThemeTextView themeTextView, ThemeImageView themeImageView, ConstraintLayout constraintLayout, ThemeTextView themeTextView2, ThemeLinearLayout themeLinearLayout, SheetItemView sheetItemView3, SheetItemView sheetItemView4) {
        this.a = relativeLayout;
        this.b = tdSquareButton;
        this.c = view;
        this.d = tdSquareButton2;
        this.e = viewStub;
        this.f = sheetItemView;
        this.g = sheetItemView2;
        this.h = themeTextView;
        this.i = themeImageView;
        this.j = constraintLayout;
        this.k = themeTextView2;
        this.l = themeLinearLayout;
        this.m = sheetItemView3;
        this.n = sheetItemView4;
    }

    public static C2068b0 a(View view) {
        int i = 2131363076;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131363076);
        if (tdSquareButton != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131364582;
                TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131364582);
                if (tdSquareButton2 != null) {
                    i = 2131364848;
                    ViewStub viewStub = (ViewStub) H5.b.a(view, 2131364848);
                    if (viewStub != null) {
                        i = 2131365584;
                        SheetItemView sheetItemViewA = H5.b.a(view, 2131365584);
                        if (sheetItemViewA != null) {
                            i = 2131365621;
                            SheetItemView sheetItemViewA2 = H5.b.a(view, 2131365621);
                            if (sheetItemViewA2 != null) {
                                i = 2131366075;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131366075);
                                if (themeTextViewA != null) {
                                    i = 2131366077;
                                    ThemeImageView themeImageViewA = H5.b.a(view, 2131366077);
                                    if (themeImageViewA != null) {
                                        i = 2131366078;
                                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366078);
                                        if (constraintLayoutA != null) {
                                            i = 2131366083;
                                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366083);
                                            if (themeTextViewA2 != null) {
                                                i = 2131366140;
                                                ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131366140);
                                                if (themeLinearLayoutA != null) {
                                                    i = 2131366401;
                                                    SheetItemView sheetItemViewA3 = H5.b.a(view, 2131366401);
                                                    if (sheetItemViewA3 != null) {
                                                        i = 2131367780;
                                                        SheetItemView sheetItemViewA4 = H5.b.a(view, 2131367780);
                                                        if (sheetItemViewA4 != null) {
                                                            return new C2068b0((RelativeLayout) view, tdSquareButton, viewA, tdSquareButton2, viewStub, sheetItemViewA, sheetItemViewA2, themeTextViewA, themeImageViewA, constraintLayoutA, themeTextViewA2, themeLinearLayoutA, sheetItemViewA3, sheetItemViewA4);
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

    public static C2068b0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558509, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
