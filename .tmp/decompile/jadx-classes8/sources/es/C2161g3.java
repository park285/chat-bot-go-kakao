package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.drawer.ui.widget.DrawerFolderPathTextView;

/* JADX INFO: renamed from: es.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DriveGalleryFilePickBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2161g3 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final MaterialButton c;
    public final TextView d;
    public final ConstraintLayout e;
    public final ImageView f;
    public final DrawerFolderPathTextView g;

    public C2161g3(LinearLayout linearLayout, LinearLayout linearLayout2, MaterialButton materialButton, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, DrawerFolderPathTextView drawerFolderPathTextView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = materialButton;
        this.d = textView;
        this.e = constraintLayout;
        this.f = imageView;
        this.g = drawerFolderPathTextView;
    }

    public static C2161g3 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = 2131363319;
        MaterialButton materialButtonA = H5.b.a(view, 2131363319);
        if (materialButtonA != null) {
            i = 2131366313;
            TextView textView = (TextView) H5.b.a(view, 2131366313);
            if (textView != null) {
                i = 2131366314;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366314);
                if (constraintLayoutA != null) {
                    i = 2131366421;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131366421);
                    if (imageView != null) {
                        i = 2131367635;
                        DrawerFolderPathTextView drawerFolderPathTextView = (DrawerFolderPathTextView) H5.b.a(view, 2131367635);
                        if (drawerFolderPathTextView != null) {
                            return new C2161g3(linearLayout, linearLayout, materialButtonA, textView, constraintLayoutA, imageView, drawerFolderPathTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
