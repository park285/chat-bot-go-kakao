package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusMelonMusicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002?>BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010&\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010&\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010.\u0012\u0004\b1\u0010&\u001a\u0004\b\u0007\u0010\u001c\"\u0004\b/\u00100R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u00102\u0012\u0004\b6\u0010&\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u00105R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b=\u0010&\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonMusicContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "", "isAdult", "", "musicType", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;ZLjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;ZLjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonMusicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()Z", "d", "()Ljava/lang/String;", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "getThumbnail$annotations", "()V", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "getTextItem", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "getTextItem$annotations", "Z", "setAdult", "(Z)V", "isAdult$annotations", "Ljava/lang/String;", "getMusicType", "setMusicType", "(Ljava/lang/String;)V", "getMusicType$annotations", "f", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "getLink", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusMelonMusicContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusTextItem textItem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isAdult;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String musicType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: compiled from: PlusMelonMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonMusicContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonMusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusMelonMusicContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusMelonMusicContent() {
        this((PlusThumbnail) null, (PlusTextItem) null, false, (String) null, (PlusLink) null, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void g(PlusMelonMusicContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, PlusTextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.isAdult) {
            output.m(serialDesc, 2, self.isAdult);
        }
        if (output.o(serialDesc, 3) || self.musicType != null) {
            output.z(serialDesc, 3, Y0.a, self.musicType);
        }
        if (!output.o(serialDesc, 4) && self.link == null) {
            return;
        }
        output.z(serialDesc, 4, PlusLink.a.a, self.link);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public String d() {
        String strA;
        PlusTextItem plusTextItem = this.textItem;
        if (plusTextItem == null) {
            return null;
        }
        String strD = plusTextItem.d();
        if ((strD == null || StringsKt__StringsKt.z0(strD)) && ((strA = plusTextItem.a()) == null || StringsKt__StringsKt.z0(strA))) {
            return null;
        }
        String strD2 = plusTextItem.d();
        String strD3 = (strD2 == null || StringsKt__StringsKt.z0(strD2)) ? "" : plusTextItem.d();
        String strA2 = plusTextItem.a();
        if (strA2 == null || StringsKt__StringsKt.z0(strA2)) {
            return strD3;
        }
        if (strD3 != null && !StringsKt__StringsKt.z0(strD3)) {
            strD3 = strD3 + "\n\n";
        }
        return strD3 + plusTextItem.a();
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        String strD;
        String strA;
        PlusTextItem plusTextItem = this.textItem;
        return (plusTextItem == null || (strD = plusTextItem.d()) == null || StringsKt__StringsKt.z0(strD) || (strA = plusTextItem.a()) == null || StringsKt__StringsKt.z0(strA)) ? false : true;
    }

    public /* synthetic */ PlusMelonMusicContent(int i, PlusThumbnail plusThumbnail, PlusTextItem plusTextItem, boolean z, String str, PlusLink plusLink, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = plusTextItem;
        }
        if ((i & 4) == 0) {
            this.isAdult = false;
        } else {
            this.isAdult = z;
        }
        if ((i & 8) == 0) {
            this.musicType = null;
        } else {
            this.musicType = str;
        }
        if ((i & 16) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
    }

    public /* synthetic */ PlusMelonMusicContent(PlusThumbnail plusThumbnail, PlusTextItem plusTextItem, boolean z, String str, PlusLink plusLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusThumbnail, (i & 2) != 0 ? null : plusTextItem, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : plusLink);
    }

    public PlusMelonMusicContent(PlusThumbnail plusThumbnail, PlusTextItem plusTextItem, boolean z, String str, PlusLink plusLink) {
        this.thumbnail = plusThumbnail;
        this.textItem = plusTextItem;
        this.isAdult = z;
        this.musicType = str;
        this.link = plusLink;
    }
}
