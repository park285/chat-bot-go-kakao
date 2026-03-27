package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DuplicatedChatRoomFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2179h3 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ConstraintLayout c;
    public final TextView d;
    public final Button e;
    public final TextView f;
    public final ImageView g;
    public final Button h;
    public final ProfileView i;
    public final TextView j;
    public final ConstraintLayout k;

    public C2179h3(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, Button button, TextView textView3, ImageView imageView, Button button2, ProfileView profileView, TextView textView4, ConstraintLayout constraintLayout3) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = constraintLayout2;
        this.d = textView2;
        this.e = button;
        this.f = textView3;
        this.g = imageView;
        this.h = button2;
        this.i = profileView;
        this.j = textView4;
        this.k = constraintLayout3;
    }

    public static C2179h3 a(View view) {
        int i = 2131362631;
        TextView textView = (TextView) H5.b.a(view, 2131362631);
        if (textView != null) {
            i = 2131362632;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362632);
            if (constraintLayoutA != null) {
                i = 2131362633;
                TextView textView2 = (TextView) H5.b.a(view, 2131362633);
                if (textView2 != null) {
                    i = 2131363065;
                    Button button = (Button) H5.b.a(view, 2131363065);
                    if (button != null) {
                        i = 2131363190;
                        TextView textView3 = (TextView) H5.b.a(view, 2131363190);
                        if (textView3 != null) {
                            i = 2131363230;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131363230);
                            if (imageView != null) {
                                i = 2131364039;
                                Button button2 = (Button) H5.b.a(view, 2131364039);
                                if (button2 != null) {
                                    i = 2131365929;
                                    ProfileView profileViewA = H5.b.a(view, 2131365929);
                                    if (profileViewA != null) {
                                        i = 2131367154;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131367154);
                                        if (textView4 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            return new C2179h3(constraintLayout, textView, constraintLayoutA, textView2, button, textView3, imageView, button2, profileViewA, textView4, constraintLayout);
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

    public static C2179h3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2179h3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559387, viewGroup, false);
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
