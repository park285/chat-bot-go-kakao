package com.kakao.talk.bubble.alimtalk.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Ry0.C1118q;
import com.google.common.collect.K;
import com.google.common.collect.k;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import com.kakao.talk.bubble.alimtalk.model.component.BigTextItem;
import com.kakao.talk.bubble.alimtalk.model.component.ButtonItem;
import com.kakao.talk.bubble.alimtalk.model.component.TextItem;
import com.kakao.talk.bubble.alimtalk.model.content.BasicContent;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import pa.r;

/* JADX INFO: compiled from: BasicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("basic")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002QRBM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eBg\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001c¢\u0006\u0004\b&\u0010\u001eJ\u0010\u0010'\u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u00105\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b;\u00105\u001a\u0004\b8\u0010)\"\u0004\b9\u0010:R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010<\u0012\u0004\bA\u00105\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010B\u0012\u0004\bG\u00105\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010B\u0012\u0004\bJ\u00105\u001a\u0004\bI\u0010DR$\u0010M\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bK\u0010B\u0012\u0004\bL\u00105R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010BR\u0019\u0010P\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\bO\u0010D¨\u0006S"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/content/BasicContent;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "Lcom/kakao/talk/bubble/alimtalk/model/component/BigTextItem;", "bigTextItem", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "textItem", "", "Lcom/kakao/talk/bubble/alimtalk/model/component/ButtonItem;", "buttonItems", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "thumbnailListParam", "<init>", "(Lcom/kakao/talk/bubble/alimtalk/model/component/BigTextItem;ILcom/kakao/talk/bubble/alimtalk/model/component/TextItem;Ljava/util/List;Ljava/util/List;)V", "seen0", "displayButtonItems", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/alimtalk/model/component/BigTextItem;ILcom/kakao/talk/bubble/alimtalk/model/component/TextItem;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "s", "(Lcom/kakao/talk/bubble/alimtalk/model/content/BasicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "alimtalkInfo", "l", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;)Ljava/util/List;", "r", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/kakao/talk/bubble/alimtalk/model/component/BigTextItem;", "j", "()Lcom/kakao/talk/bubble/alimtalk/model/component/BigTextItem;", "setBigTextItem", "(Lcom/kakao/talk/bubble/alimtalk/model/component/BigTextItem;)V", "getBigTextItem$annotations", "()V", "c", "I", "p", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "o", "()Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;)V", "getTextItem$annotations", "Ljava/util/List;", "k", "()Ljava/util/List;", "setButtonItems", "(Ljava/util/List;)V", "getButtonItems$annotations", "f", "getThumbnailListParam", "getThumbnailListParam$annotations", "g", "getValidThumbnailList$annotations", "validThumbnailList", "h", "q", "thumbnailList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final /* data */ class BasicContent extends AlimtalkContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    @JvmField
    public static final KSerializer<Object>[] j;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public BigTextItem bigTextItem;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public TextItem textItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<ButtonItem> buttonItems;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<ThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<ThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<ButtonItem> displayButtonItems;

    /* JADX INFO: compiled from: BasicContent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/content/BasicContent$Companion;", "", "<init>", "()V", "MAX_BUTTON_SIZE", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/content/BasicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BasicContent> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    static {
        ButtonItem.a aVar = ButtonItem.a.a;
        j = new KSerializer[]{null, null, null, new f<>(aVar), new f<>(ThumbnailListItem.a.a), new f<>(aVar)};
    }

    public BasicContent() {
        this(null, 0, null, null, null, 31, null);
    }

    public static final boolean m(AlimtalkInfo alimtalkInfo, ButtonItem buttonItem) {
        Link link;
        return (buttonItem != null && buttonItem.a()) || ((link = alimtalkInfo.getLink()) != null && link.isValid());
    }

    public static final boolean n(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @JvmStatic
    public static final /* synthetic */ void s(BasicContent self, d output, SerialDescriptor serialDesc) {
        AlimtalkContent.f(self, output, serialDesc);
        p[] pVarArr = j;
        if (output.o(serialDesc, 0) || self.bigTextItem != null) {
            output.z(serialDesc, 0, BigTextItem.a.a, self.bigTextItem);
        }
        if (output.o(serialDesc, 1) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 1, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 2) || self.textItem != null) {
            output.z(serialDesc, 2, TextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 3) || self.buttonItems != null) {
            output.z(serialDesc, 3, pVarArr[3], self.buttonItems);
        }
        if (output.o(serialDesc, 4) || self.thumbnailListParam != null) {
            output.z(serialDesc, 4, pVarArr[4], self.thumbnailListParam);
        }
        if (!output.o(serialDesc, 5) && self.displayButtonItems == null) {
            return;
        }
        output.z(serialDesc, 5, pVarArr[5], self.displayButtonItems);
    }

    @Override // com.kakao.talk.bubble.alimtalk.model.AlimtalkContent
    public String d() {
        TextItem textItem = this.textItem;
        if (textItem == null) {
            return "";
        }
        String strD = textItem.d();
        if (strD == null) {
            strD = "";
        }
        if (StringsKt__StringsKt.z0(strD)) {
            strD = "";
        }
        String strA = textItem.a();
        String str = strA != null ? strA : "";
        if (StringsKt__StringsKt.z0(str)) {
            return strD;
        }
        if (!StringsKt__StringsKt.z0(strD)) {
            strD = ((Object) strD) + "\n\n";
        }
        return ((Object) strD) + str;
    }

    @Override // com.kakao.talk.bubble.alimtalk.model.AlimtalkContent
    public boolean e() {
        TextItem textItem = this.textItem;
        if (textItem != null) {
            return textItem.f();
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicContent)) {
            return false;
        }
        BasicContent basicContent = (BasicContent) other;
        return Intrinsics.e(this.bigTextItem, basicContent.bigTextItem) && this.thumbnailCnt == basicContent.thumbnailCnt && Intrinsics.e(this.textItem, basicContent.textItem) && Intrinsics.e(this.buttonItems, basicContent.buttonItems) && Intrinsics.e(this.thumbnailListParam, basicContent.thumbnailListParam);
    }

    public int hashCode() {
        BigTextItem bigTextItem = this.bigTextItem;
        int iHashCode = (((bigTextItem == null ? 0 : bigTextItem.hashCode()) * 31) + Integer.hashCode(this.thumbnailCnt)) * 31;
        TextItem textItem = this.textItem;
        int iHashCode2 = (iHashCode + (textItem == null ? 0 : textItem.hashCode())) * 31;
        List<ButtonItem> list = this.buttonItems;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<ThumbnailListItem> list2 = this.thumbnailListParam;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final BigTextItem getBigTextItem() {
        return this.bigTextItem;
    }

    public final List<ButtonItem> k() {
        return this.buttonItems;
    }

    public final List<ButtonItem> l(final AlimtalkInfo alimtalkInfo) {
        Intrinsics.j(alimtalkInfo, "alimtalkInfo");
        List<ButtonItem> list = this.buttonItems;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (this.displayButtonItems == null) {
            final Function1 function1 = new Function1() { // from class: Mm.a
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BasicContent.m(alimtalkInfo, (ButtonItem) obj));
                }
            };
            ArrayList arrayListI = K.i(k.b(list, new r() { // from class: Mm.b
                public final boolean apply(Object obj) {
                    return BasicContent.n(function1, obj);
                }
            }));
            if (arrayListI.size() > 5) {
                arrayListI = K.i(arrayListI.subList(0, 5));
            }
            this.displayButtonItems = arrayListI;
        }
        return this.displayButtonItems;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final TextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<ThumbnailListItem> q() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C1118q.y(this.thumbnailListParam);
        }
        return this.validThumbnailList;
    }

    public final boolean r() {
        List<ThumbnailListItem> listQ = q();
        if (listQ == null) {
            return false;
        }
        List<ThumbnailListItem> list = listQ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ThumbnailListItem) it.next()).getThumbnail());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Thumbnail thumbnail = (Thumbnail) obj;
            if (thumbnail != null && thumbnail.g()) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "BasicContent(bigTextItem=" + this.bigTextItem + ", thumbnailCnt=" + this.thumbnailCnt + ", textItem=" + this.textItem + ", buttonItems=" + this.buttonItems + ", thumbnailListParam=" + this.thumbnailListParam + ")";
    }

    public /* synthetic */ BasicContent(int i2, BigTextItem bigTextItem, int i3, TextItem textItem, List list, List list2, List list3, T0 t0) {
        super(i2, t0);
        if ((i2 & 1) == 0) {
            this.bigTextItem = null;
        } else {
            this.bigTextItem = bigTextItem;
        }
        if ((i2 & 2) == 0) {
            this.thumbnailCnt = 0;
        } else {
            this.thumbnailCnt = i3;
        }
        if ((i2 & 4) == 0) {
            this.textItem = null;
        } else {
            this.textItem = textItem;
        }
        if ((i2 & 8) == 0) {
            this.buttonItems = null;
        } else {
            this.buttonItems = list;
        }
        if ((i2 & 16) == 0) {
            this.thumbnailListParam = null;
        } else {
            this.thumbnailListParam = list2;
        }
        this.validThumbnailList = null;
        if ((i2 & 32) == 0) {
            this.displayButtonItems = null;
        } else {
            this.displayButtonItems = list3;
        }
    }

    public /* synthetic */ BasicContent(BigTextItem bigTextItem, int i2, TextItem textItem, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : bigTextItem, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : textItem, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : list2);
    }

    public BasicContent(BigTextItem bigTextItem, int i2, TextItem textItem, List<ButtonItem> list, List<ThumbnailListItem> list2) {
        this.bigTextItem = bigTextItem;
        this.thumbnailCnt = i2;
        this.textItem = textItem;
        this.buttonItems = list;
        this.thumbnailListParam = list2;
    }
}
