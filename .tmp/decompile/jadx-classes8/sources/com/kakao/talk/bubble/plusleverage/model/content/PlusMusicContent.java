package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusMusicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002A@B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b/\u0010(\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u00100\u0012\u0004\b5\u0010(\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u00106\u0012\u0004\b9\u0010(\u001a\u0004\b7\u00108R0\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u00106\u0012\u0004\b>\u0010(\u001a\u0004\b;\u00108\"\u0004\b<\u0010=R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00106¨\u0006B"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMusicContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "", "buttonType", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;ILjava/util/List;)V", "seen0", "buttonList", "validButtonList", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;ILjava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMusicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "getThumbnail$annotations", "()V", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "getTextItem", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "getTextItem$annotations", "I", "getButtonType", "()I", "setButtonType", "(I)V", "getButtonType$annotations", "Ljava/util/List;", "getButtonListParam", "()Ljava/util/List;", "getButtonListParam$annotations", "f", "h", "setButtonList", "(Ljava/util/List;)V", "getButtonList$annotations", "g", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusMusicContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    @JvmField
    public static final KSerializer<Object>[] i;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusTextItem textItem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int buttonType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: compiled from: PlusMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMusicContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusMusicContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        PlusButtonListItem.a aVar = PlusButtonListItem.a.a;
        i = new KSerializer[]{null, null, null, new f<>(aVar), new f<>(aVar)};
    }

    public PlusMusicContent() {
        this(null, null, 0, null, 15, null);
    }

    @JvmStatic
    public static final /* synthetic */ void i(PlusMusicContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = i;
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, PlusTextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.buttonType != 0) {
            output.l(serialDesc, 2, self.buttonType);
        }
        if (output.o(serialDesc, 3) || !Intrinsics.e(self.h(), self.buttonListParam)) {
            output.z(serialDesc, 3, pVarArr[3], self.h());
        }
        if (!output.o(serialDesc, 4) && self.validButtonList == null) {
            return;
        }
        output.z(serialDesc, 4, pVarArr[4], self.validButtonList);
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
        boolean z = (plusTextItem == null || (strD = plusTextItem.d()) == null || StringsKt__StringsKt.z0(strD) || (strA = plusTextItem.a()) == null || StringsKt__StringsKt.z0(strA)) ? false : true;
        PlusThumbnail plusThumbnail = this.thumbnail;
        boolean z2 = plusThumbnail != null && plusThumbnail.isValid();
        h();
        return z && z2;
    }

    public final List<PlusButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
        }
        return this.validButtonList;
    }

    public /* synthetic */ PlusMusicContent(int i2, PlusThumbnail plusThumbnail, PlusTextItem plusTextItem, int i3, List list, List list2, T0 t0) {
        super(i2, t0);
        if ((i2 & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i2 & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = plusTextItem;
        }
        if ((i2 & 4) == 0) {
            this.buttonType = 0;
        } else {
            this.buttonType = i3;
        }
        this.buttonListParam = null;
        if ((i2 & 8) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list;
        }
        if ((i2 & 16) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list2;
        }
    }

    public /* synthetic */ PlusMusicContent(PlusThumbnail plusThumbnail, PlusTextItem plusTextItem, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : plusThumbnail, (i3 & 2) != 0 ? null : plusTextItem, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : list);
    }

    public PlusMusicContent(PlusThumbnail plusThumbnail, PlusTextItem plusTextItem, int i2, List<PlusButtonListItem> list) {
        this.thumbnail = plusThumbnail;
        this.textItem = plusTextItem;
        this.buttonType = i2;
        this.buttonListParam = list;
        this.buttonList = list;
    }
}
