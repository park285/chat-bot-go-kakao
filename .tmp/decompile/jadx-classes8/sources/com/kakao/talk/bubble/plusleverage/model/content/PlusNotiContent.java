package com.kakao.talk.bubble.plusleverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusItemList;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailTitle;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusNotiContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("noti")
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b>\b\u0007\u0018\u0000 e2\u00020\u0001:\u0002feBw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013B«\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0012\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b2\u00103\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u00104\u0012\u0004\b9\u00103\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010:\u0012\u0004\b?\u00103\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010A\u0012\u0004\bF\u00103\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010H\u0012\u0004\bM\u00103\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010O\u0012\u0004\bR\u00103\u001a\u0004\bP\u0010QR(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bS\u0010O\u0012\u0004\bU\u00103\u001a\u0004\bT\u0010QR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010O\u0012\u0004\bX\u00103\u001a\u0004\bW\u0010QR0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bY\u0010O\u0012\u0004\b]\u00103\u001a\u0004\bZ\u0010Q\"\u0004\b[\u0010\\R0\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b^\u0010O\u0012\u0004\ba\u00103\u001a\u0004\b_\u0010Q\"\u0004\b`\u0010\\R0\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bb\u0010O\u0012\u0004\bd\u00103\u001a\u0004\bb\u0010Q\"\u0004\bc\u0010\\R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010OR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010OR\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010O¨\u0006g"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusNotiContent;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "header", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailTitle;", "thumbnailTitle", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "buttonType", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemList;", "itemListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "<init>", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailTitle;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "thumbnailList", "itemList", "buttonList", "validThumbnailList", "validItemList", "validButtonList", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailTitle;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "p", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusNotiContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "c", "I", "getThumbnailCnt", "()I", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "getHeader", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "setHeader", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;)V", "getHeader$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailTitle;", "getThumbnailTitle", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailTitle;", "setThumbnailTitle", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailTitle;)V", "getThumbnailTitle$annotations", "f", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "getTextItem", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "getTextItem$annotations", "g", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "h", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "i", "getItemListParam", "getItemListParam$annotations", "j", "getButtonListParam", "getButtonListParam$annotations", "k", "o", "setThumbnailList", "(Ljava/util/List;)V", "getThumbnailList$annotations", "l", "n", "setItemList", "getItemList$annotations", "m", "setButtonList", "getButtonList$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusNotiContent extends PlusCarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    @JvmField
    public static final KSerializer<Object>[] r;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusHeader header;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PlusThumbnailTitle thumbnailTitle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PlusTextItem textItem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Integer buttonType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<PlusItemList> itemListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<PlusItemList> itemList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public List<PlusItemList> validItemList;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: compiled from: PlusNotiContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusNotiContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusNotiContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusNotiContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        PlusThumbnailListItem.a aVar = PlusThumbnailListItem.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        PlusItemList.a aVar2 = PlusItemList.a.a;
        KSerializer<Object> fVar2 = new f<>(aVar2);
        PlusButtonListItem.a aVar3 = PlusButtonListItem.a.a;
        r = new KSerializer[]{null, null, null, null, null, fVar, fVar2, new f<>(aVar3), new f<>(aVar), new f<>(aVar2), new f<>(aVar3)};
    }

    public PlusNotiContent() {
        this(0, null, null, null, null, null, null, null, 255, null);
    }

    @JvmStatic
    public static final /* synthetic */ void p(PlusNotiContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = r;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.header != null) {
            output.z(serialDesc, 1, PlusHeader.a.a, self.header);
        }
        if (output.o(serialDesc, 2) || self.thumbnailTitle != null) {
            output.z(serialDesc, 2, PlusThumbnailTitle.a.a, self.thumbnailTitle);
        }
        if (output.o(serialDesc, 3) || self.textItem != null) {
            output.z(serialDesc, 3, PlusTextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 4) || self.buttonType != null) {
            output.z(serialDesc, 4, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.o(), self.thumbnailListParam)) {
            output.z(serialDesc, 5, pVarArr[5], self.o());
        }
        if (output.o(serialDesc, 6) || !Intrinsics.e(self.n(), self.itemListParam)) {
            output.z(serialDesc, 6, pVarArr[6], self.n());
        }
        if (output.o(serialDesc, 7) || !Intrinsics.e(self.m(), self.buttonListParam)) {
            output.z(serialDesc, 7, pVarArr[7], self.m());
        }
        if (output.o(serialDesc, 8) || self.validThumbnailList != null) {
            output.z(serialDesc, 8, pVarArr[8], self.validThumbnailList);
        }
        if (output.o(serialDesc, 9) || self.validItemList != null) {
            output.z(serialDesc, 9, pVarArr[9], self.validItemList);
        }
        if (!output.o(serialDesc, 10) && self.validButtonList == null) {
            return;
        }
        output.z(serialDesc, 10, pVarArr[10], self.validButtonList);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public String d() {
        String strB;
        PlusThumbnailTitle plusThumbnailTitle = this.thumbnailTitle;
        if (plusThumbnailTitle == null || (strB = plusThumbnailTitle.b()) == null || StringsKt__StringsKt.z0(strB)) {
            return null;
        }
        String strB2 = plusThumbnailTitle.b();
        return (strB2 == null || StringsKt__StringsKt.z0(strB2)) ? "" : plusThumbnailTitle.b();
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        PlusThumbnailTitle plusThumbnailTitle = this.thumbnailTitle;
        boolean z = plusThumbnailTitle != null && plusThumbnailTitle.isValid();
        PlusTextItem plusTextItem = this.textItem;
        return z || (plusTextItem != null && plusTextItem.isValid());
    }

    public final List<PlusButtonListItem> m() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
        }
        return this.validButtonList;
    }

    public final List<PlusItemList> n() {
        if (this.validItemList == null) {
            this.validItemList = C2534m.p(this.itemList);
        }
        return this.validItemList;
    }

    public final List<PlusThumbnailListItem> o() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C2534m.p(this.thumbnailList);
        }
        return this.validThumbnailList;
    }

    public /* synthetic */ PlusNotiContent(int i, int i2, PlusHeader plusHeader, PlusThumbnailTitle plusThumbnailTitle, PlusTextItem plusTextItem, Integer num, List list, List list2, List list3, List list4, List list5, List list6, T0 t0) {
        super(i, t0);
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.header = null;
        } else {
            this.header = plusHeader;
        }
        if ((i & 4) == 0) {
            this.thumbnailTitle = null;
        } else {
            this.thumbnailTitle = plusThumbnailTitle;
        }
        if ((i & 8) == 0) {
            this.textItem = null;
        } else {
            this.textItem = plusTextItem;
        }
        if ((i & 16) == 0) {
            this.buttonType = null;
        } else {
            this.buttonType = num;
        }
        this.thumbnailListParam = null;
        this.itemListParam = null;
        this.buttonListParam = null;
        if ((i & 32) == 0) {
            this.thumbnailList = null;
        } else {
            this.thumbnailList = list;
        }
        if ((i & 64) == 0) {
            this.itemList = null;
        } else {
            this.itemList = list2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list3;
        }
        if ((i & 256) == 0) {
            this.validThumbnailList = null;
        } else {
            this.validThumbnailList = list4;
        }
        if ((i & 512) == 0) {
            this.validItemList = null;
        } else {
            this.validItemList = list5;
        }
        if ((i & 1024) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list6;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PlusNotiContent(int r2, com.kakao.talk.bubble.plusleverage.model.component.PlusHeader r3, com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailTitle r4, com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem r5, java.lang.Integer r6, java.util.List r7, java.util.List r8, java.util.List r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L5
            r2 = 0
        L5:
            r11 = r10 & 2
            r0 = 0
            if (r11 == 0) goto Lb
            r3 = r0
        Lb:
            r11 = r10 & 4
            if (r11 == 0) goto L10
            r4 = r0
        L10:
            r11 = r10 & 8
            if (r11 == 0) goto L15
            r5 = r0
        L15:
            r11 = r10 & 16
            if (r11 == 0) goto L1a
            r6 = r0
        L1a:
            r11 = r10 & 32
            if (r11 == 0) goto L1f
            r7 = r0
        L1f:
            r11 = r10 & 64
            if (r11 == 0) goto L24
            r8 = r0
        L24:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L32
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3b
        L32:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3b:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.model.content.PlusNotiContent.<init>(int, com.kakao.talk.bubble.plusleverage.model.component.PlusHeader, com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailTitle, com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem, java.lang.Integer, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public PlusNotiContent(int i, PlusHeader plusHeader, PlusThumbnailTitle plusThumbnailTitle, PlusTextItem plusTextItem, Integer num, List<PlusThumbnailListItem> list, List<PlusItemList> list2, List<PlusButtonListItem> list3) {
        this.thumbnailCnt = i;
        this.header = plusHeader;
        this.thumbnailTitle = plusThumbnailTitle;
        this.textItem = plusTextItem;
        this.buttonType = num;
        this.thumbnailListParam = list;
        this.itemListParam = list2;
        this.buttonListParam = list3;
        this.thumbnailList = list;
        this.itemList = list2;
        this.buttonList = list3;
    }
}
