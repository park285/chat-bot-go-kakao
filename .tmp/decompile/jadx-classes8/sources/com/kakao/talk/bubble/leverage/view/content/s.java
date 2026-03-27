package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.MusicContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MusicViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/s;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "", "X0", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "r", "(Landroid/view/ViewGroup;)V", "V0", "Y0", "Lcom/kakao/talk/bubble/leverage/model/content/MusicContent;", "musicContent", "W0", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/content/MusicContent;)V", "s", "Lcom/kakao/talk/bubble/leverage/model/content/MusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class s extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final MusicContent musicContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.MusicContent");
        this.musicContent = (MusicContent) content;
    }

    private final void X0(ViewGroup layout, TextItem textItem) {
        View viewFindViewById = layout.findViewById(2131364988);
        if (textItem == null || !textItem.isValid()) {
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
            return;
        }
        Intrinsics.g(viewFindViewById);
        E0(viewFindViewById, C1580b.a.TextItem.getValue());
        n.A0(this, viewFindViewById, textItem.getLink(), false, 4, null);
        TextView textView = (TextView) viewFindViewById.findViewById(2131364990);
        TextView textView2 = (TextView) viewFindViewById.findViewById(2131364989);
        textView.setMaxLines(2);
        textView2.setMaxLines(2);
        String strD = textItem.d();
        if (strD == null || StringsKt__StringsKt.z0(strD)) {
            textView.setText(textItem.a());
        } else {
            textView.setText(textItem.d());
        }
        TitleDesc titleDesc = textItem.getTitleDesc();
        if (titleDesc == null || !titleDesc.f()) {
            Intrinsics.g(textView2);
            s50.h.e(textView2);
        } else {
            textView2.setText(textItem.a());
        }
        x(textView);
        x(textView2);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        W0(layout, this.musicContent);
        X0(layout, this.musicContent.getTextItem());
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        S0((ViewGroup) viewFindViewById, this.musicContent.h(), this.musicContent.getButtonType());
        Y0(layout);
    }

    public final void W0(ViewGroup layout, MusicContent musicContent) {
        Thumbnail thumbnail = musicContent.getThumbnail();
        TextItem textItem = musicContent.getTextItem();
        if (thumbnail != null) {
            ImageView imageView = (ImageView) layout.findViewById(2131363052);
            Intrinsics.g(imageView);
            E0(imageView, C1580b.a.Thumbnail.getValue());
            n.A0(this, imageView, null, false, 4, null);
            i0(imageView, thumbnail, ImageView.ScaleType.CENTER_CROP);
            if (textItem != null) {
                String strD = textItem.d();
                String strA = textItem.a();
                TitleDesc titleDesc = textItem.getTitleDesc();
                if (titleDesc == null || !titleDesc.f()) {
                    return;
                }
                imageView.setContentDescription(strD + " " + strA);
                P40.a.p(P40.a.a, imageView, (String) null, 2, (Object) null);
            }
        }
    }

    public void Y0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setImportantForAccessibility(2);
        layout.addView(getInflater().inflate(2131558892, layout, false));
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        p((ViewGroup) viewFindViewById, this.musicContent.h(), this.musicContent.getButtonType());
    }
}
