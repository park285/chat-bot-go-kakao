package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeEditText;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeRecyclerView;

/* JADX INFO: renamed from: es.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPlusFriendPlaceSearchBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2497z implements H5.a {
    public final LinearLayout a;
    public final ThemeEditText b;
    public final ThemeImageView c;
    public final LinearLayout d;
    public final ThemeImageView e;
    public final ThemeImageView f;
    public final ThemeRecyclerView g;
    public final LinearLayout h;
    public final TextView i;
    public final TextView j;

    public C2497z(LinearLayout linearLayout, ThemeEditText themeEditText, ThemeImageView themeImageView, LinearLayout linearLayout2, ThemeImageView themeImageView2, ThemeImageView themeImageView3, ThemeRecyclerView themeRecyclerView, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = themeEditText;
        this.c = themeImageView;
        this.d = linearLayout2;
        this.e = themeImageView2;
        this.f = themeImageView3;
        this.g = themeRecyclerView;
        this.h = linearLayout3;
        this.i = textView;
        this.j = textView2;
    }

    public static C2497z a(View view) {
        int i = 2131363398;
        ThemeEditText themeEditTextA = H5.b.a(view, 2131363398);
        if (themeEditTextA != null) {
            i = 2131363399;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131363399);
            if (themeImageViewA != null) {
                i = 2131363459;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363459);
                if (linearLayout != null) {
                    i = 2131364370;
                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364370);
                    if (themeImageViewA2 != null) {
                        i = 2131364371;
                        ThemeImageView themeImageViewA3 = H5.b.a(view, 2131364371);
                        if (themeImageViewA3 != null) {
                            i = 2131366152;
                            ThemeRecyclerView themeRecyclerViewA = H5.b.a(view, 2131366152);
                            if (themeRecyclerViewA != null) {
                                i = 2131366389;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366389);
                                if (linearLayout2 != null) {
                                    i = 2131367060;
                                    TextView textView = (TextView) H5.b.a(view, 2131367060);
                                    if (textView != null) {
                                        i = 2131367061;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131367061);
                                        if (textView2 != null) {
                                            return new C2497z((LinearLayout) view, themeEditTextA, themeImageViewA, linearLayout, themeImageViewA2, themeImageViewA3, themeRecyclerViewA, linearLayout2, textView, textView2);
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

    public static C2497z c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2497z d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558476, viewGroup, false);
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
