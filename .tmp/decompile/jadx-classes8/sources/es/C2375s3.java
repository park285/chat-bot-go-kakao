package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FeedCommentInputWindowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2375s3 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeImageView b;
    public final ConstraintLayout c;
    public final View d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final EditText g;
    public final ConstraintLayout h;
    public final ProfileView i;
    public final ChatInputBoxActionButtonView j;
    public final ConstraintLayout k;
    public final Space l;

    public C2375s3(ConstraintLayout constraintLayout, ThemeImageView themeImageView, ConstraintLayout constraintLayout2, View view, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, EditText editText, ConstraintLayout constraintLayout5, ProfileView profileView, ChatInputBoxActionButtonView chatInputBoxActionButtonView, ConstraintLayout constraintLayout6, Space space) {
        this.a = constraintLayout;
        this.b = themeImageView;
        this.c = constraintLayout2;
        this.d = view;
        this.e = constraintLayout3;
        this.f = constraintLayout4;
        this.g = editText;
        this.h = constraintLayout5;
        this.i = profileView;
        this.j = chatInputBoxActionButtonView;
        this.k = constraintLayout6;
        this.l = space;
    }

    public static C2375s3 a(View view) {
        int i = 2131363426;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131363426);
        if (themeImageViewA != null) {
            i = 2131363428;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363428);
            if (constraintLayoutA != null) {
                i = 2131363429;
                View viewA = H5.b.a(view, 2131363429);
                if (viewA != null) {
                    i = 2131364873;
                    ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364873);
                    if (constraintLayoutA2 != null) {
                        i = 2131364887;
                        ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131364887);
                        if (constraintLayoutA3 != null) {
                            i = 2131365282;
                            EditText editText = (EditText) H5.b.a(view, 2131365282);
                            if (editText != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i = 2131365925;
                                ProfileView profileViewA = H5.b.a(view, 2131365925);
                                if (profileViewA != null) {
                                    i = 2131366449;
                                    ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131366449);
                                    if (chatInputBoxActionButtonViewA != null) {
                                        i = 2131366454;
                                        ConstraintLayout constraintLayoutA4 = H5.b.a(view, 2131366454);
                                        if (constraintLayoutA4 != null) {
                                            i = 2131366667;
                                            Space space = (Space) H5.b.a(view, 2131366667);
                                            if (space != null) {
                                                return new C2375s3(constraintLayout, themeImageViewA, constraintLayoutA, viewA, constraintLayoutA2, constraintLayoutA3, editText, constraintLayout, profileViewA, chatInputBoxActionButtonViewA, constraintLayoutA4, space);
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

    public static C2375s3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559416, viewGroup, false);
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
