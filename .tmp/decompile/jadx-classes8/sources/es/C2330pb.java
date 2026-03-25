package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.pb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetChatRoomItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2330pb implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TdCheckBox c;
    public final RecyclingImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final ImageView n;
    public final ProfileView o;
    public final TdRadioButton p;
    public final FrameLayout q;
    public final Space r;
    public final TextView s;
    public final ImageView t;

    public C2330pb(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TdCheckBox tdCheckBox, RecyclingImageView recyclingImageView, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, TextView textView, TextView textView2, TextView textView3, ImageView imageView4, ProfileView profileView, TdRadioButton tdRadioButton, FrameLayout frameLayout, Space space, TextView textView4, ImageView imageView5) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = tdCheckBox;
        this.d = recyclingImageView;
        this.e = imageView;
        this.f = imageView2;
        this.g = imageView3;
        this.h = constraintLayout3;
        this.i = constraintLayout4;
        this.j = constraintLayout5;
        this.k = textView;
        this.l = textView2;
        this.m = textView3;
        this.n = imageView4;
        this.o = profileView;
        this.p = tdRadioButton;
        this.q = frameLayout;
        this.r = space;
        this.s = textView4;
        this.t = imageView5;
    }

    public static C2330pb a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131362686;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362686);
        if (tdCheckBox != null) {
            i = 2131363435;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131363435);
            if (recyclingImageViewA != null) {
                i = 2131364199;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364199);
                if (imageView != null) {
                    i = 2131364213;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131364213);
                    if (imageView2 != null) {
                        i = 2131364223;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131364223);
                        if (imageView3 != null) {
                            i = 2131364866;
                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364866);
                            if (constraintLayoutA != null) {
                                i = 2131364886;
                                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364886);
                                if (constraintLayoutA2 != null) {
                                    i = 2131364927;
                                    ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131364927);
                                    if (constraintLayoutA3 != null) {
                                        i = 2131365242;
                                        TextView textView = (TextView) H5.b.a(view, 2131365242);
                                        if (textView != null) {
                                            i = 2131365277;
                                            TextView textView2 = (TextView) H5.b.a(view, 2131365277);
                                            if (textView2 != null) {
                                                i = 2131365411;
                                                TextView textView3 = (TextView) H5.b.a(view, 2131365411);
                                                if (textView3 != null) {
                                                    i = 2131365571;
                                                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131365571);
                                                    if (imageView4 != null) {
                                                        i = 2131365925;
                                                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                                                        if (profileViewA != null) {
                                                            i = 2131366097;
                                                            TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366097);
                                                            if (tdRadioButton != null) {
                                                                i = 2131366241;
                                                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366241);
                                                                if (frameLayout != null) {
                                                                    i = 2131366646;
                                                                    Space space = (Space) H5.b.a(view, 2131366646);
                                                                    if (space != null) {
                                                                        i = 2131366803;
                                                                        TextView textView4 = (TextView) H5.b.a(view, 2131366803);
                                                                        if (textView4 != null) {
                                                                            i = 2131367600;
                                                                            ImageView imageView5 = (ImageView) H5.b.a(view, 2131367600);
                                                                            if (imageView5 != null) {
                                                                                return new C2330pb(constraintLayout, constraintLayout, tdCheckBox, recyclingImageViewA, imageView, imageView2, imageView3, constraintLayoutA, constraintLayoutA2, constraintLayoutA3, textView, textView2, textView3, imageView4, profileViewA, tdRadioButton, frameLayout, space, textView4, imageView5);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2330pb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560619, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
