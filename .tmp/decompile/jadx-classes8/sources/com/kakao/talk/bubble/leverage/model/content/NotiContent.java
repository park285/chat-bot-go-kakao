package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.ItemList;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailTitle;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: NotiContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("noti")
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b4\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002`_Bw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013B«\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0012\u0010\u001aJ'\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020&HÖ\u0001¢\u0006\u0004\b+\u0010(J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010*J\u001a\u0010/\u001a\u00020#2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b6\u00107\u001a\u0004\b3\u0010*\"\u0004\b4\u00105R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u00108\u0012\u0004\b=\u00107\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010>\u0012\u0004\bC\u00107\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bD\u0010E\u0012\u0004\bJ\u00107\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bQ\u00107\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bR\u0010S\u0012\u0004\bT\u00107R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bU\u0010S\u0012\u0004\bV\u00107R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bW\u0010S\u0012\u0004\bX\u00107R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bY\u0010S\u001a\u0004\bZ\u0010[R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\\\u0010S\u001a\u0004\b]\u0010[R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b^\u0010S\u001a\u0004\b^\u0010[¨\u0006a"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "header", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailTitle;", "thumbnailTitle", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "buttonType", "", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ItemList;", "itemListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "<init>", "(ILcom/kakao/talk/bubble/leverage/model/component/Header;Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailTitle;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "thumbnailList", "itemList", "buttonList", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/leverage/model/component/Header;Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailTitle;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "u", "(Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "n", "()I", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "I", "r", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "o", "()Lcom/kakao/talk/bubble/leverage/model/component/Header;", "setHeader", "(Lcom/kakao/talk/bubble/leverage/model/component/Header;)V", "getHeader$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailTitle;", "t", "()Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailTitle;", "setThumbnailTitle", "(Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailTitle;)V", "getThumbnailTitle$annotations", "f", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "q", "()Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "getTextItem$annotations", "g", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "h", "Ljava/util/List;", "getThumbnailListParam$annotations", "i", "getItemListParam$annotations", "j", "getButtonListParam$annotations", "k", "s", "()Ljava/util/List;", "l", "p", "m", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NotiContent extends CarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    @JvmField
    public static final KSerializer<Object>[] o;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Header header;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public ThumbnailTitle thumbnailTitle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public TextItem textItem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public Integer buttonType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<ThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<ItemList> itemListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final List<ThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final List<ItemList> itemList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final List<ButtonListItem> buttonList;

    /* JADX INFO: compiled from: NotiContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/NotiContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<NotiContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ThumbnailListItem.a aVar = ThumbnailListItem.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        ItemList.a aVar2 = ItemList.a.a;
        KSerializer<Object> fVar2 = new f<>(aVar2);
        ButtonListItem.a aVar3 = ButtonListItem.a.a;
        o = new KSerializer[]{null, null, null, null, null, fVar, fVar2, new f<>(aVar3), new f<>(aVar), new f<>(aVar2), new f<>(aVar3)};
    }

    public NotiContent() {
        this(0, null, null, null, null, null, null, null, 255, null);
    }

    @JvmStatic
    public static final /* synthetic */ void u(NotiContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = o;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.header != null) {
            output.z(serialDesc, 1, Header.a.a, self.header);
        }
        if (output.o(serialDesc, 2) || self.thumbnailTitle != null) {
            output.z(serialDesc, 2, ThumbnailTitle.a.a, self.thumbnailTitle);
        }
        if (output.o(serialDesc, 3) || self.textItem != null) {
            output.z(serialDesc, 3, TextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 4) || self.buttonType != null) {
            output.z(serialDesc, 4, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 5) || self.thumbnailListParam != null) {
            output.z(serialDesc, 5, pVarArr[5], self.thumbnailListParam);
        }
        if (output.o(serialDesc, 6) || self.itemListParam != null) {
            output.z(serialDesc, 6, pVarArr[6], self.itemListParam);
        }
        if (output.o(serialDesc, 7) || self.buttonListParam != null) {
            output.z(serialDesc, 7, pVarArr[7], self.buttonListParam);
        }
        if (output.o(serialDesc, 8) || !Intrinsics.e(self.thumbnailList, C1118q.y(self.thumbnailListParam))) {
            output.z(serialDesc, 8, pVarArr[8], self.thumbnailList);
        }
        if (output.o(serialDesc, 9) || !Intrinsics.e(self.itemList, C1118q.y(self.itemListParam))) {
            output.z(serialDesc, 9, pVarArr[9], self.itemList);
        }
        if (!output.o(serialDesc, 10) && Intrinsics.e(self.buttonList, C1118q.y(self.buttonListParam))) {
            return;
        }
        output.z(serialDesc, 10, pVarArr[10], self.buttonList);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public String d() {
        ThumbnailTitle thumbnailTitle = this.thumbnailTitle;
        if (thumbnailTitle != null) {
            return thumbnailTitle.b();
        }
        return null;
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        ThumbnailTitle thumbnailTitle = this.thumbnailTitle;
        boolean zIsValid = thumbnailTitle != null ? thumbnailTitle.isValid() : false;
        TextItem textItem = this.textItem;
        return zIsValid || (textItem != null ? textItem.isValid() : false);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotiContent)) {
            return false;
        }
        NotiContent notiContent = (NotiContent) other;
        return this.thumbnailCnt == notiContent.thumbnailCnt && Intrinsics.e(this.header, notiContent.header) && Intrinsics.e(this.thumbnailTitle, notiContent.thumbnailTitle) && Intrinsics.e(this.textItem, notiContent.textItem) && Intrinsics.e(this.buttonType, notiContent.buttonType) && Intrinsics.e(this.thumbnailListParam, notiContent.thumbnailListParam) && Intrinsics.e(this.itemListParam, notiContent.itemListParam) && Intrinsics.e(this.buttonListParam, notiContent.buttonListParam);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.thumbnailCnt) * 31;
        Header header = this.header;
        int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
        ThumbnailTitle thumbnailTitle = this.thumbnailTitle;
        int iHashCode3 = (iHashCode2 + (thumbnailTitle == null ? 0 : thumbnailTitle.hashCode())) * 31;
        TextItem textItem = this.textItem;
        int iHashCode4 = (iHashCode3 + (textItem == null ? 0 : textItem.hashCode())) * 31;
        Integer num = this.buttonType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        List<ThumbnailListItem> list = this.thumbnailListParam;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<ItemList> list2 = this.itemListParam;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ButtonListItem> list3 = this.buttonListParam;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    public final List<ButtonListItem> m() {
        return this.buttonList;
    }

    public final int n() {
        Integer num = this.buttonType;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    public final List<ItemList> p() {
        return this.itemList;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final TextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<ThumbnailListItem> s() {
        return this.thumbnailList;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ThumbnailTitle getThumbnailTitle() {
        return this.thumbnailTitle;
    }

    public String toString() {
        return "NotiContent(thumbnailCnt=" + this.thumbnailCnt + ", header=" + this.header + ", thumbnailTitle=" + this.thumbnailTitle + ", textItem=" + this.textItem + ", buttonType=" + this.buttonType + ", thumbnailListParam=" + this.thumbnailListParam + ", itemListParam=" + this.itemListParam + ", buttonListParam=" + this.buttonListParam + ")";
    }

    public /* synthetic */ NotiContent(int i, int i2, Header header, ThumbnailTitle thumbnailTitle, TextItem textItem, Integer num, List list, List list2, List list3, List list4, List list5, List list6, T0 t0) {
        super(i, t0);
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.header = null;
        } else {
            this.header = header;
        }
        if ((i & 4) == 0) {
            this.thumbnailTitle = null;
        } else {
            this.thumbnailTitle = thumbnailTitle;
        }
        if ((i & 8) == 0) {
            this.textItem = null;
        } else {
            this.textItem = textItem;
        }
        if ((i & 16) == 0) {
            this.buttonType = null;
        } else {
            this.buttonType = num;
        }
        if ((i & 32) == 0) {
            this.thumbnailListParam = null;
        } else {
            this.thumbnailListParam = list;
        }
        if ((i & 64) == 0) {
            this.itemListParam = null;
        } else {
            this.itemListParam = list2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list3;
        }
        if ((i & 256) == 0) {
            this.thumbnailList = C1118q.y(this.thumbnailListParam);
        } else {
            this.thumbnailList = list4;
        }
        if ((i & 512) == 0) {
            this.itemList = C1118q.y(this.itemListParam);
        } else {
            this.itemList = list5;
        }
        if ((i & 1024) == 0) {
            this.buttonList = C1118q.y(this.buttonListParam);
        } else {
            this.buttonList = list6;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ NotiContent(int r2, com.kakao.talk.bubble.leverage.model.component.Header r3, com.kakao.talk.bubble.leverage.model.component.ThumbnailTitle r4, com.kakao.talk.bubble.leverage.model.component.TextItem r5, java.lang.Integer r6, java.util.List r7, java.util.List r8, java.util.List r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.content.NotiContent.<init>(int, com.kakao.talk.bubble.leverage.model.component.Header, com.kakao.talk.bubble.leverage.model.component.ThumbnailTitle, com.kakao.talk.bubble.leverage.model.component.TextItem, java.lang.Integer, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public NotiContent(int i, Header header, ThumbnailTitle thumbnailTitle, TextItem textItem, Integer num, List<ThumbnailListItem> list, List<ItemList> list2, List<ButtonListItem> list3) {
        this.thumbnailCnt = i;
        this.header = header;
        this.thumbnailTitle = thumbnailTitle;
        this.textItem = textItem;
        this.buttonType = num;
        this.thumbnailListParam = list;
        this.itemListParam = list2;
        this.buttonListParam = list3;
        this.thumbnailList = C1118q.y(list);
        this.itemList = C1118q.y(list2);
        this.buttonList = C1118q.y(list3);
    }
}
