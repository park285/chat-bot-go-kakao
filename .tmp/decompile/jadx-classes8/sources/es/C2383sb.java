package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.sb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetSearchResultChatRoomItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2383sb implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final RecyclingImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final ImageView m;
    public final ProfileView n;
    public final Space o;
    public final TextView p;
    public final ImageView q;

    public C2383sb(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclingImageView recyclingImageView, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, TextView textView, TextView textView2, TextView textView3, ImageView imageView4, ProfileView profileView, Space space, TextView textView4, ImageView imageView5) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = recyclingImageView;
        this.d = imageView;
        this.e = imageView2;
        this.f = imageView3;
        this.g = constraintLayout3;
        this.h = constraintLayout4;
        this.i = constraintLayout5;
        this.j = textView;
        this.k = textView2;
        this.l = textView3;
        this.m = imageView4;
        this.n = profileView;
        this.o = space;
        this.p = textView4;
        this.q = imageView5;
    }

    public static C2383sb a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131363435;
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
                                                        i = 2131366646;
                                                        Space space = (Space) H5.b.a(view, 2131366646);
                                                        if (space != null) {
                                                            i = 2131366803;
                                                            TextView textView4 = (TextView) H5.b.a(view, 2131366803);
                                                            if (textView4 != null) {
                                                                i = 2131367600;
                                                                ImageView imageView5 = (ImageView) H5.b.a(view, 2131367600);
                                                                if (imageView5 != null) {
                                                                    return new C2383sb(constraintLayout, constraintLayout, recyclingImageViewA, imageView, imageView2, imageView3, constraintLayoutA, constraintLayoutA2, constraintLayoutA3, textView, textView2, textView3, imageView4, profileViewA, space, textView4, imageView5);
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

    public static C2383sb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560622, viewGroup, false);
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
