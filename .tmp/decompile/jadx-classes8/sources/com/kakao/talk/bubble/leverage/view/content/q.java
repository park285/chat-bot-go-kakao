package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.Button;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.MelonMusicListItem;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.MelonListContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MelonListViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u000eR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/q;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "", "resouceId", "Landroid/view/ViewGroup;", "layout", "", "Y0", "(ILandroid/view/ViewGroup;)V", "W0", "a1", "(Landroid/view/ViewGroup;)V", "b1", "d1", "Landroid/widget/TextView;", "textView", "", "text", "Z0", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "r", "V0", "c1", "X0", "Lcom/kakao/talk/bubble/leverage/model/content/MelonListContent;", "s", "Lcom/kakao/talk/bubble/leverage/model/content/MelonListContent;", "listContent", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class q extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final MelonListContent listContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.MelonListContent");
        this.listContent = (MelonListContent) content;
    }

    private final void W0(int resouceId, ViewGroup layout) {
        getInflater().inflate(resouceId, layout, true);
    }

    private final void Y0(int resouceId, ViewGroup layout) {
        List<MelonMusicListItem> listL = this.listContent.l();
        if (listL == null || listL.isEmpty()) {
            return;
        }
        int size = listL.size() <= 5 ? listL.size() : 5;
        for (int i = 0; i < size; i++) {
            getInflater().inflate(resouceId, layout, true);
        }
    }

    private final void Z0(TextView textView, CharSequence text) {
        if (text != null) {
            com.kakao.talk.util.h.g(com.kakao.talk.util.h.a, textView, text, false, 0.8f, C(), getChatLog(), (TextAttribute) null, false, 192, (Object) null);
        }
    }

    private final void a1(ViewGroup layout) {
        Button button;
        Button button2;
        ButtonListItem buttonListItemI = this.listContent.i();
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.g(viewFindViewById);
        E0(viewFindViewById, C1580b.a.ButtonListItem.value(1));
        n.A0(this, viewFindViewById, buttonListItemI != null ? buttonListItemI.getLink() : null, false, 4, null);
        TextView textView = (TextView) layout.findViewById(2131362547);
        textView.setText((buttonListItemI == null || (button2 = buttonListItemI.getButton()) == null) ? null : button2.f());
        textView.setContentDescription((buttonListItemI == null || (button = buttonListItemI.getButton()) == null) ? null : button.f());
        P40.a aVar = P40.a.a;
        Intrinsics.g(textView);
        P40.a.p(aVar, textView, (String) null, 2, (Object) null);
    }

    private final void b1(ViewGroup layout) {
        Header header = this.listContent.getHeader();
        View viewFindViewById = layout.findViewById(2131364967);
        TextView textView = (TextView) layout.findViewById(2131364971);
        TextView textView2 = (TextView) layout.findViewById(2131364968);
        textView.setText(header != null ? header.c() : null);
        textView2.setText(getContext().getString(2132018605, Integer.valueOf(this.listContent.getMusicCount())));
        x(textView);
        x(textView2);
        Intrinsics.g(viewFindViewById);
        E0(viewFindViewById, C1580b.a.Header.getValue());
        n.A0(this, viewFindViewById, header != null ? header.getLink() : null, false, 4, null);
    }

    private final void d1(ViewGroup layout) {
        List<MelonMusicListItem> listL = this.listContent.l();
        if (listL != null) {
            int size = listL.size() <= 5 ? listL.size() : 5;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                View childAt = layout.getChildAt(i2);
                MelonMusicListItem melonMusicListItem = listL.get(i);
                Intrinsics.g(childAt);
                this.E0(childAt, C1580b.a.ListItem.value(i2));
                q qVar = this;
                n.A0(qVar, childAt, melonMusicListItem.getLink(), false, 4, null);
                TextView textView = (TextView) childAt.findViewById(2131364977);
                TextView textView2 = (TextView) childAt.findViewById(2131364976);
                TitleDesc titleDesc = melonMusicListItem.getTitleDesc();
                if (titleDesc != null) {
                    Intrinsics.g(textView);
                    qVar.Z0(textView, titleDesc.d());
                    Intrinsics.g(textView2);
                    qVar.Z0(textView2, titleDesc.c());
                }
                qVar.x(textView);
                qVar.x(textView2);
                ImageView imageView = (ImageView) childAt.findViewById(2131365086);
                if (imageView != null) {
                    imageView.setVisibility(melonMusicListItem.getIsAdult() ? 0 : 8);
                }
                ImageView imageView2 = (ImageView) childAt.findViewById(2131365087);
                Thumbnail thumbnail = melonMusicListItem.getThumbnail();
                if (thumbnail != null) {
                    Intrinsics.g(imageView2);
                    qVar.i0(imageView2, thumbnail, ImageView.ScaleType.CENTER_CROP);
                } else {
                    imageView2.setImageDrawable(null);
                }
                i = i2;
                this = qVar;
            }
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        b1(layout);
        d1(layout);
        a1(layout);
        c1(layout);
    }

    public final void X0(int resouceId, ViewGroup layout) {
        getInflater().inflate(resouceId, layout, true);
    }

    public void c1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        X0(2131558890, layout);
        Y0(2131558891, layout);
        W0(2131558889, layout);
    }
}
