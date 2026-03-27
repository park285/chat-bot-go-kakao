package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.ProfileWrapper;

/* JADX INFO: renamed from: es.rb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetOpenChatMemberItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2365rb implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final TextView e;
    public final ProfileView f;
    public final ProfileWrapper g;

    public C2365rb(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, ProfileView profileView, ProfileWrapper profileWrapper) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = constraintLayout2;
        this.d = imageView;
        this.e = textView;
        this.f = profileView;
        this.g = profileWrapper;
    }

    public static C2365rb a(View view) {
        int i = 2131362680;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362680);
        if (tdCheckBox != null) {
            i = 2131363139;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363139);
            if (constraintLayoutA != null) {
                i = 2131364236;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364236);
                if (imageView != null) {
                    i = 2131365411;
                    TextView textView = (TextView) H5.b.a(view, 2131365411);
                    if (textView != null) {
                        i = 2131365925;
                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                        if (profileViewA != null) {
                            i = 2131365930;
                            ProfileWrapper profileWrapperA = H5.b.a(view, 2131365930);
                            if (profileWrapperA != null) {
                                return new C2365rb((ConstraintLayout) view, tdCheckBox, constraintLayoutA, imageView, textView, profileViewA, profileWrapperA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2365rb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560621, viewGroup, false);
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
