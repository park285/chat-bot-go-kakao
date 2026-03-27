package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.content.MelonMusicContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MelonMusicViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/r;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "", "Y0", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "r", "(Landroid/view/ViewGroup;)V", "V0", "Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent;", "musicContent", "X0", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent;)V", "W0", "s", "Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final MelonMusicContent musicContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.MelonMusicContent");
        this.musicContent = (MelonMusicContent) content;
    }

    private final void Y0(ViewGroup layout, TextItem textItem) {
        TextView textView = (TextView) layout.findViewById(2131364990);
        TextView textView2 = (TextView) layout.findViewById(2131364989);
        textView.setText(textItem != null ? textItem.d() : null);
        textView2.setText(textItem != null ? textItem.a() : null);
        x(textView);
        x(textView2);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        X0(layout, this.musicContent);
        W0(layout, this.musicContent);
        Y0(layout, this.musicContent.getTextItem());
        E0(layout, C1580b.a.Public.getValue());
        n.A0(this, layout, this.musicContent.getLink(), false, 4, null);
    }

    public final void W0(ViewGroup layout, MelonMusicContent musicContent) {
        ImageView imageView = (ImageView) layout.findViewById(2131364200);
        ImageView imageView2 = (ImageView) layout.findViewById(2131362010);
        imageView.setImageResource(MelonMusicContent.b.INSTANCE.a(musicContent.getMusicType()).getIconResId());
        Intrinsics.g(imageView2);
        s50.h.p(imageView2, musicContent.getIsAdult());
    }

    public final void X0(ViewGroup layout, MelonMusicContent musicContent) {
        Thumbnail thumbnail = musicContent.getThumbnail();
        ImageView imageView = (ImageView) layout.findViewById(2131367124);
        if (thumbnail != null) {
            Intrinsics.g(imageView);
            i0(imageView, thumbnail, ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setImageDrawable(null);
        }
        imageView.setContentDescription(getContext().getString(2132018498));
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.addView(getInflater().inflate(2131558888, layout, false));
    }
}
