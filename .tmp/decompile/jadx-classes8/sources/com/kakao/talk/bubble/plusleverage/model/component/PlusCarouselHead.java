package com.kakao.talk.bubble.plusleverage.model.component;

import My0.n;
import My0.o;
import Py0.d;
import Qy0.T0;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusCarouselHead.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("PlusCarouselHead")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u0000 42\u00020\u0001:\u000254B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010\u001c\u0012\u0004\b&\u0010\"\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010 R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010\"\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010.\u0012\u0004\b3\u0010\"\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "background", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "j", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "getThumbnail$annotations", "()V", "c", "g", "setBackground", "getBackground$annotations", "d", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "i", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "getTitleDesc$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "h", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusCarouselHead extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusThumbnail background;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusTitleDesc titleDesc;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: compiled from: PlusCarouselHead.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusCarouselHead> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusCarouselHead() {
        this((PlusThumbnail) null, (PlusThumbnail) null, (PlusTitleDesc) null, (PlusLink) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void j(PlusCarouselHead self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.background != null) {
            output.z(serialDesc, 1, PlusThumbnail.a.a, self.background);
        }
        if (output.o(serialDesc, 2) || self.titleDesc != null) {
            output.z(serialDesc, 2, PlusTitleDesc.a.a, self.titleDesc);
        }
        if (!output.o(serialDesc, 3) && self.link == null) {
            return;
        }
        output.z(serialDesc, 3, PlusLink.a.a, self.link);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        return plusTitleDesc != null && plusTitleDesc.isValid();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PlusThumbnail getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final PlusTitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    public /* synthetic */ PlusCarouselHead(int i, PlusThumbnail plusThumbnail, PlusThumbnail plusThumbnail2, PlusTitleDesc plusTitleDesc, PlusLink plusLink, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i & 2) == 0) {
            this.background = null;
        } else {
            this.background = plusThumbnail2;
        }
        if ((i & 4) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = plusTitleDesc;
        }
        if ((i & 8) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
    }

    public /* synthetic */ PlusCarouselHead(PlusThumbnail plusThumbnail, PlusThumbnail plusThumbnail2, PlusTitleDesc plusTitleDesc, PlusLink plusLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusThumbnail, (i & 2) != 0 ? null : plusThumbnail2, (i & 4) != 0 ? null : plusTitleDesc, (i & 8) != 0 ? null : plusLink);
    }

    public PlusCarouselHead(PlusThumbnail plusThumbnail, PlusThumbnail plusThumbnail2, PlusTitleDesc plusTitleDesc, PlusLink plusLink) {
        this.thumbnail = plusThumbnail;
        this.background = plusThumbnail2;
        this.titleDesc = plusTitleDesc;
        this.link = plusLink;
    }
}
