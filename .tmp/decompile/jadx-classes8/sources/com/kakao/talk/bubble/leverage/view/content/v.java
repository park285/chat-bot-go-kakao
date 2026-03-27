package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.TalkMusicHeader;
import com.kakao.talk.bubble.leverage.model.component.TalkMusicItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.content.TalkMusicContent;
import com.kakao.talk.bubble.leverage.view.content.v;
import com.kakao.talk.widget.RoundedImageView;
import dN.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: TalkMusicViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002PQB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u001c\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020#*\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J!\u0010+\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010=\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u00108R\u0016\u0010A\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u00108R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u0004\u0018\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020I0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/v;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "X0", "(Landroid/view/ViewGroup;)V", "r", "V0", "e1", "Z0", "()V", "Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent;", "talkMusicContent", "g1", "(Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent;)V", "d1", "f1", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "playLink", "c1", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "", "Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicItem;", "musicList", "b1", "(Ljava/util/List;Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "", "a1", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)Z", "", "title", "Landroid/graphics/drawable/Drawable;", "icon", "", "Y0", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Ljava/lang/CharSequence;", "s", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "getLeverageAttachment", "()Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "t", "Landroid/view/ViewGroup;", "headerLayout", "u", "thumbnailLayout", "Landroid/view/View;", "v", "Landroid/view/View;", "thumbnailDimmed", "w", "contentLayout", "x", "contentSong", "y", "contentAlbum", "z", "contentList", "Landroid/widget/ImageView;", "A", "Landroid/widget/ImageView;", "saveButton", "B", "Landroid/graphics/drawable/Drawable;", "adultIcon", "", "C", "Ljava/util/List;", "thumbnailSequence", "D", "Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent;", "E", "b", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class v extends n {
    public static final int F = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public ImageView saveButton;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Drawable adultIcon;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final List<Integer> thumbnailSequence;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final TalkMusicContent talkMusicContent;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final LeverageAttachment leverageAttachment;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ViewGroup headerLayout;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ViewGroup thumbnailLayout;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public View thumbnailDimmed;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public View contentLayout;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View contentSong;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public View contentAlbum;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public View contentList;

    /* JADX INFO: compiled from: TalkMusicViewItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/v$a;", "Landroid/text/style/ImageSpan;", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Lcom/kakao/talk/bubble/leverage/view/content/v;Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "canvas", "", "text", "", "start", "end", "", "x", "top", "y", "bottom", "Landroid/graphics/Paint;", "paint", "", "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", "C", "I", "marginTopPixel", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends ImageSpan {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final int marginTopPixel;
        public final /* synthetic */ v D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v vVar, Drawable drawable) {
            super(drawable);
            Intrinsics.j(drawable, "drawable");
            this.D = vVar;
            this.marginTopPixel = vVar.getContext().getResources().getDimensionPixelSize(2131166968);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
            Intrinsics.j(canvas, "canvas");
            Intrinsics.j(text, "text");
            Intrinsics.j(paint, "paint");
            Drawable drawable = getDrawable();
            Intrinsics.i(drawable.getBounds(), "getBounds(...)");
            canvas.save();
            int i = paint.getFontMetricsInt().ascent;
            canvas.translate(x, (((bottom - r3.bottom) + this.marginTopPixel) - r4.descent) + ((i + r3.height()) / 2));
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: compiled from: TalkMusicViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TalkMusicContent.b.values().length];
            try {
                iArr[TalkMusicContent.b.SONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TalkMusicContent.b.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        this.leverageAttachment = leverageAttachment;
        Drawable drawable = D2.b.getDrawable(context, 2131231754);
        this.adultIcon = drawable;
        this.thumbnailSequence = CollectionsKt.listOf(new Integer[]{0, 2, 3, 1});
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.TalkMusicContent");
        this.talkMusicContent = (TalkMusicContent) content;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165962);
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        }
    }

    private final void X0(ViewGroup layout) {
        this.headerLayout = (ViewGroup) layout.findViewById(2131364121);
        this.thumbnailLayout = (ViewGroup) layout.findViewById(2131367139);
        this.thumbnailDimmed = layout.findViewById(2131367133);
        this.contentLayout = layout.findViewById(2131363000);
        this.contentSong = layout.findViewById(2131363004);
        this.contentAlbum = layout.findViewById(2131362994);
        this.contentList = layout.findViewById(2131363001);
        this.saveButton = (ImageView) layout.findViewById(2131362472);
    }

    public static final void h1(v vVar, View view) {
        JsonPrimitive jsonPrimitiveP;
        JsonPrimitive jsonPrimitiveP2;
        JsonElement mwk = vVar.leverageAttachment.getMwk();
        if (mwk instanceof JsonObject) {
            JsonElement jsonElement = (JsonElement) Ry0.k.o(mwk).get("mediaid");
            String strG = (jsonElement == null || (jsonPrimitiveP2 = Ry0.k.p(jsonElement)) == null) ? null : Ry0.k.g(jsonPrimitiveP2);
            JsonElement jsonElement2 = (JsonElement) Ry0.k.o(mwk).get("image_url");
            String strG2 = (jsonElement2 == null || (jsonPrimitiveP = Ry0.k.p(jsonElement2)) == null) ? null : Ry0.k.g(jsonPrimitiveP);
            if (strG != null) {
                e.a.a(yM.t.L().getMusicPickManager(), vVar.getContext(), strG, strG2, (Function0) null, (Function0) null, false, "cb", 56, (Object) null);
            }
        }
        vVar.p0(null, C1580b.a.Public.getValue());
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        X0(layout);
        Z0();
        int i = c.a[TalkMusicContent.b.INSTANCE.a(this.talkMusicContent.getMusicType()).ordinal()];
        if (i == 1) {
            TalkMusicHeader header = this.talkMusicContent.getHeader();
            if ((header != null ? header.getMusicCount() : 0) > 1) {
                f1(this.talkMusicContent);
            } else {
                g1(this.talkMusicContent);
            }
        } else if (i != 2) {
            f1(this.talkMusicContent);
        } else {
            d1(this.talkMusicContent);
        }
        View view = this.contentLayout;
        ViewGroup viewGroup = null;
        if (view == null) {
            Intrinsics.B("contentLayout");
            view = null;
        }
        E0(view, C1580b.a.TextItem.getValue());
        ViewGroup viewGroup2 = this.headerLayout;
        if (viewGroup2 == null) {
            Intrinsics.B("headerLayout");
        } else {
            viewGroup = viewGroup2;
        }
        E0(viewGroup, C1580b.a.Thumbnail.getValue());
        e1(layout);
    }

    public final CharSequence Y0(String title, Drawable icon) {
        try {
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(". ").append((CharSequence) (title == null ? "" : title));
            spannableStringBuilderAppend.setSpan(new a(this, icon), 0, 1, 33);
            return spannableStringBuilderAppend;
        } catch (Exception unused) {
            if (title == null) {
                title = "";
            }
            return new SpannableStringBuilder(title);
        }
    }

    public final void Z0() {
        View view = this.thumbnailDimmed;
        View view2 = null;
        if (view == null) {
            Intrinsics.B("thumbnailDimmed");
            view = null;
        }
        s50.h.e(view);
        ImageView imageView = this.saveButton;
        if (imageView == null) {
            Intrinsics.B("saveButton");
            imageView = null;
        }
        s50.h.e(imageView);
        View view3 = this.contentSong;
        if (view3 == null) {
            Intrinsics.B("contentSong");
            view3 = null;
        }
        s50.h.e(view3);
        View view4 = this.contentAlbum;
        if (view4 == null) {
            Intrinsics.B("contentAlbum");
            view4 = null;
        }
        s50.h.e(view4);
        View view5 = this.contentList;
        if (view5 == null) {
            Intrinsics.B("contentList");
        } else {
            view2 = view5;
        }
        s50.h.e(view2);
    }

    public final boolean a1(Thumbnail thumbnail) {
        if (thumbnail.isValid()) {
            if (thumbnail.getThumbnailUrl() != null ? !new Regex("\\w*(default|noimage)\\w*\\.\\w+").b(r3) : false) {
                return true;
            }
        }
        return false;
    }

    public final void b1(List<TalkMusicItem> musicList, Link playLink) {
        ViewGroup viewGroup;
        int i = 0;
        while (true) {
            ViewGroup viewGroup2 = null;
            if (i >= 4) {
                break;
            }
            ViewGroup viewGroup3 = this.thumbnailLayout;
            if (viewGroup3 == null) {
                Intrinsics.B("thumbnailLayout");
            } else {
                viewGroup2 = viewGroup3;
            }
            RoundedImageView childAt = viewGroup2.getChildAt(i);
            Intrinsics.h(childAt, "null cannot be cast to non-null type com.kakao.talk.widget.RoundedImageView");
            RoundedImageView roundedImageView = childAt;
            Thumbnail thumbnail = musicList.get(this.thumbnailSequence.get(i).intValue()).getThumbnail();
            if (thumbnail == null || !a1(thumbnail)) {
                roundedImageView.setImageResource(2131231637);
            } else {
                i0(roundedImageView, thumbnail, ImageView.ScaleType.CENTER_CROP);
            }
            if (i == 0) {
                roundedImageView.setRound(true, false, false, false);
            } else {
                s50.h.o(roundedImageView);
            }
            i++;
        }
        View view = this.thumbnailDimmed;
        if (view == null) {
            Intrinsics.B("thumbnailDimmed");
            view = null;
        }
        s50.h.o(view);
        ViewGroup viewGroup4 = this.headerLayout;
        if (viewGroup4 == null) {
            Intrinsics.B("headerLayout");
            viewGroup = null;
        } else {
            viewGroup = viewGroup4;
        }
        n.A0(this, viewGroup, playLink, false, 4, null);
    }

    public final void c1(Thumbnail thumbnail, Link playLink) {
        ViewGroup viewGroup;
        int i = 0;
        while (true) {
            View view = null;
            if (i >= 4) {
                break;
            }
            ViewGroup viewGroup2 = this.thumbnailLayout;
            if (viewGroup2 == null) {
                Intrinsics.B("thumbnailLayout");
                viewGroup2 = null;
            }
            RoundedImageView childAt = viewGroup2.getChildAt(i);
            Intrinsics.h(childAt, "null cannot be cast to non-null type com.kakao.talk.widget.RoundedImageView");
            RoundedImageView roundedImageView = childAt;
            if (i == 0) {
                roundedImageView.setRound(true, true, false, false);
                if (thumbnail == null || !a1(thumbnail)) {
                    roundedImageView.setImageResource(2131231637);
                } else {
                    i0(roundedImageView, thumbnail, ImageView.ScaleType.CENTER_CROP);
                    View view2 = this.thumbnailDimmed;
                    if (view2 == null) {
                        Intrinsics.B("thumbnailDimmed");
                    } else {
                        view = view2;
                    }
                    s50.h.o(view);
                }
            } else {
                s50.h.e(roundedImageView);
            }
            i++;
        }
        ViewGroup viewGroup3 = this.headerLayout;
        if (viewGroup3 == null) {
            Intrinsics.B("headerLayout");
            viewGroup = null;
        } else {
            viewGroup = viewGroup3;
        }
        n.A0(this, viewGroup, playLink, false, 4, null);
    }

    public final void d1(TalkMusicContent talkMusicContent) {
        View view;
        TalkMusicHeader header = talkMusicContent.getHeader();
        View view2 = this.contentAlbum;
        if (view2 == null) {
            Intrinsics.B("contentAlbum");
            view2 = null;
        }
        TextView textView = (TextView) view2.findViewById(2131364971);
        View view3 = this.contentAlbum;
        if (view3 == null) {
            Intrinsics.B("contentAlbum");
            view3 = null;
        }
        TextView textView2 = (TextView) view3.findViewById(2131364969);
        View view4 = this.contentAlbum;
        if (view4 == null) {
            Intrinsics.B("contentAlbum");
            view4 = null;
        }
        TextView textView3 = (TextView) view4.findViewById(2131364968);
        textView.setText(header != null ? header.f() : null);
        textView2.setText(header != null ? header.a() : null);
        x(textView);
        x(textView2);
        textView3.setText(getContext().getString(2132018605, Integer.valueOf(header != null ? header.getMusicCount() : 0)));
        View view5 = this.contentAlbum;
        if (view5 == null) {
            Intrinsics.B("contentAlbum");
            view5 = null;
        }
        s50.h.o(view5);
        View view6 = this.contentAlbum;
        if (view6 == null) {
            Intrinsics.B("contentAlbum");
            view6 = null;
        }
        CharSequence text = textView.getText();
        CharSequence text2 = textView2.getText();
        CharSequence text3 = textView3.getText();
        view6.setContentDescription(((Object) text) + ", " + ((Object) text2) + ", " + ((Object) text3) + ", " + getContext().getString(2132025699));
        P40.a aVar = P40.a.a;
        View view7 = this.contentAlbum;
        if (view7 == null) {
            Intrinsics.B("contentAlbum");
            view7 = null;
        }
        P40.a.p(aVar, view7, (String) null, 2, (Object) null);
        View view8 = this.contentLayout;
        if (view8 == null) {
            Intrinsics.B("contentLayout");
            view = null;
        } else {
            view = view8;
        }
        n.A0(this, view, header != null ? header.getDetailLink() : null, false, 4, null);
        c1(header != null ? header.getThumbnail() : null, header != null ? header.getPlayLink() : null);
    }

    public void e1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f1(com.kakao.talk.bubble.leverage.model.content.TalkMusicContent r12) {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.v.f1(com.kakao.talk.bubble.leverage.model.content.TalkMusicContent):void");
    }

    public final void g1(TalkMusicContent talkMusicContent) {
        View view;
        List<TalkMusicItem> listI = talkMusicContent.i();
        TalkMusicItem talkMusicItem = listI != null ? listI.get(0) : null;
        View view2 = this.contentSong;
        if (view2 == null) {
            Intrinsics.B("contentSong");
            view2 = null;
        }
        TextView textView = (TextView) view2.findViewById(2131364971);
        View view3 = this.contentSong;
        if (view3 == null) {
            Intrinsics.B("contentSong");
            view3 = null;
        }
        TextView textView2 = (TextView) view3.findViewById(2131364969);
        ImageView imageView = this.saveButton;
        if (imageView == null) {
            Intrinsics.B("saveButton");
            imageView = null;
        }
        s50.h.o(imageView);
        ImageView imageView2 = this.saveButton;
        if (imageView2 == null) {
            Intrinsics.B("saveButton");
            imageView2 = null;
        }
        imageView2.setContentDescription(getContext().getString(2132021639));
        ImageView imageView3 = this.saveButton;
        if (imageView3 == null) {
            Intrinsics.B("saveButton");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: Ym.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                v.h1(this.C, view4);
            }
        });
        textView.setText((talkMusicItem == null || !talkMusicItem.getIsAdult() || this.adultIcon == null) ? talkMusicItem != null ? talkMusicItem.f() : null : Y0(talkMusicItem.f(), this.adultIcon));
        textView2.setText(talkMusicItem != null ? talkMusicItem.a() : null);
        x(textView);
        x(textView2);
        View view4 = this.contentSong;
        if (view4 == null) {
            Intrinsics.B("contentSong");
            view4 = null;
        }
        s50.h.o(view4);
        View view5 = this.contentSong;
        if (view5 == null) {
            Intrinsics.B("contentSong");
            view5 = null;
        }
        CharSequence text = textView.getText();
        CharSequence text2 = textView2.getText();
        view5.setContentDescription(((Object) text) + ", " + ((Object) text2) + ", " + getContext().getString(2132025699));
        P40.a aVar = P40.a.a;
        View view6 = this.contentSong;
        if (view6 == null) {
            Intrinsics.B("contentSong");
            view6 = null;
        }
        P40.a.p(aVar, view6, (String) null, 2, (Object) null);
        View view7 = this.contentLayout;
        if (view7 == null) {
            Intrinsics.B("contentLayout");
            view = null;
        } else {
            view = view7;
        }
        n.A0(this, view, talkMusicItem != null ? talkMusicItem.getDetailLink() : null, false, 4, null);
        c1(talkMusicItem != null ? talkMusicItem.getThumbnail() : null, talkMusicItem != null ? talkMusicItem.getPlayLink() : null);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        getInflater().inflate(2131558897, layout, true);
    }
}
