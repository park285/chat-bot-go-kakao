package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.activity.chatroom.linkify.LinkifyBottomFloatingButton;

/* JADX INFO: renamed from: es.p9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyBottomFloatingButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2328p9 implements H5.a {
    public final LinkifyBottomFloatingButton a;
    public final TextView b;
    public final LinkifyBottomFloatingButton c;
    public final ImageView d;

    public C2328p9(LinkifyBottomFloatingButton linkifyBottomFloatingButton, TextView textView, LinkifyBottomFloatingButton linkifyBottomFloatingButton2, ImageView imageView) {
        this.a = linkifyBottomFloatingButton;
        this.b = textView;
        this.c = linkifyBottomFloatingButton2;
        this.d = imageView;
    }

    public static C2328p9 a(View view) {
        int i = 2131362546;
        TextView textView = (TextView) H5.b.a(view, 2131362546);
        if (textView != null) {
            LinkifyBottomFloatingButton linkifyBottomFloatingButton = (LinkifyBottomFloatingButton) view;
            ImageView imageView = (ImageView) H5.b.a(view, 2131365142);
            if (imageView != null) {
                return new C2328p9(linkifyBottomFloatingButton, textView, linkifyBottomFloatingButton, imageView);
            }
            i = 2131365142;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinkifyBottomFloatingButton getRoot() {
        return this.a;
    }
}
