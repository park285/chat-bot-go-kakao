package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: MusicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("music")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002DCB;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fBG\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010-\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u00105\u0012\u0004\b9\u0010-\u001a\u0004\b6\u0010!\"\u0004\b7\u00108R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010:\u0012\u0004\b=\u0010-\u001a\u0004\b;\u0010<R$\u0010@\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b>\u0010:\u0012\u0004\b?\u0010-R\u0019\u0010B\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\bA\u0010<¨\u0006E"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MusicContent;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "", "buttonType", "", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;ILjava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;ILjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/bubble/leverage/model/content/MusicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "k", "()Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "getThumbnail$annotations", "()V", "c", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "j", "()Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "getTextItem$annotations", "I", "i", "setButtonType", "(I)V", "getButtonType$annotations", "Ljava/util/List;", "getButtonListParam", "()Ljava/util/List;", "getButtonListParam$annotations", "f", "getValidButtonList$annotations", "validButtonList", "h", "buttonList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MusicContent extends Content {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h = {null, null, null, new f<>(ButtonListItem.a.a)};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Thumbnail thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public TextItem textItem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public int buttonType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<ButtonListItem> validButtonList;

    /* JADX INFO: compiled from: MusicContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MusicContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/MusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<MusicContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MusicContent() {
        this((Thumbnail) null, (TextItem) null, 0, (List) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void l(MusicContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = h;
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, Thumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, TextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.buttonType != 0) {
            output.l(serialDesc, 2, self.buttonType);
        }
        if (!output.o(serialDesc, 3) && self.buttonListParam == null) {
            return;
        }
        output.z(serialDesc, 3, pVarArr[3], self.buttonListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public String d() {
        TextItem textItem = this.textItem;
        if (textItem == null || !textItem.isValid()) {
            return null;
        }
        String strD = textItem.d();
        String strD2 = (strD == null || StringsKt__StringsKt.z0(strD)) ? "" : textItem.d();
        String strA = textItem.a();
        if (strA == null || StringsKt__StringsKt.z0(strA)) {
            return strD2;
        }
        if (strD2 != null && !StringsKt__StringsKt.z0(strD2)) {
            strD2 = strD2 + "\n\n";
        }
        return strD2 + textItem.a();
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        TitleDesc titleDesc;
        TextItem textItem = this.textItem;
        boolean zF = (textItem == null || (titleDesc = textItem.getTitleDesc()) == null) ? false : titleDesc.f();
        Thumbnail thumbnail = this.thumbnail;
        boolean zIsValid = thumbnail != null ? thumbnail.isValid() : false;
        h();
        return zF && zIsValid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusicContent)) {
            return false;
        }
        MusicContent musicContent = (MusicContent) other;
        return Intrinsics.e(this.thumbnail, musicContent.thumbnail) && Intrinsics.e(this.textItem, musicContent.textItem) && this.buttonType == musicContent.buttonType && Intrinsics.e(this.buttonListParam, musicContent.buttonListParam);
    }

    public final List<ButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C1118q.y(this.buttonListParam);
        }
        return this.validButtonList;
    }

    public int hashCode() {
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode = (thumbnail == null ? 0 : thumbnail.hashCode()) * 31;
        TextItem textItem = this.textItem;
        int iHashCode2 = (((iHashCode + (textItem == null ? 0 : textItem.hashCode())) * 31) + Integer.hashCode(this.buttonType)) * 31;
        List<ButtonListItem> list = this.buttonListParam;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getButtonType() {
        return this.buttonType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    public String toString() {
        return "MusicContent(thumbnail=" + this.thumbnail + ", textItem=" + this.textItem + ", buttonType=" + this.buttonType + ", buttonListParam=" + this.buttonListParam + ")";
    }

    public /* synthetic */ MusicContent(int i, Thumbnail thumbnail, TextItem textItem, int i2, List list, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = thumbnail;
        }
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = textItem;
        }
        if ((i & 4) == 0) {
            this.buttonType = 0;
        } else {
            this.buttonType = i2;
        }
        if ((i & 8) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list;
        }
        this.validButtonList = null;
    }

    public /* synthetic */ MusicContent(Thumbnail thumbnail, TextItem textItem, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : thumbnail, (i2 & 2) != 0 ? null : textItem, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : list);
    }

    public MusicContent(Thumbnail thumbnail, TextItem textItem, int i, List<ButtonListItem> list) {
        this.thumbnail = thumbnail;
        this.textItem = textItem;
        this.buttonType = i;
        this.buttonListParam = list;
    }
}
