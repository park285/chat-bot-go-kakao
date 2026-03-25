package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusCatalogContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b3\b\u0007\u0018\u0000 M2\u00020\u0001:\u0002NMB]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fBe\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eR(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R0\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010'\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u00100\u0012\u0004\b5\u0010'\u001a\u0004\b1\u00102\"\u0004\b3\u00104R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010)\u0012\u0004\b8\u0010'\u001a\u0004\b6\u0010+\"\u0004\b7\u0010-R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b9\u0010)\u0012\u0004\b<\u0010'\u001a\u0004\b:\u0010+\"\u0004\b;\u0010-R(\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b=\u0010!\u0012\u0004\b@\u0010'\u001a\u0004\b>\u0010#\"\u0004\b?\u0010%R$\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bA\u0010)\u0012\u0004\bB\u0010'R$\u0010E\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b>\u0010)\u0012\u0004\bD\u0010'R$\u0010H\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bF\u0010)\u0012\u0004\bG\u0010'R\u0019\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bI\u0010+R\u0019\u0010K\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bF\u0010+R\u0019\u0010L\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bA\u0010+¨\u0006O"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCatalogContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "", "thumbnailCount", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "header", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "catalogListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "buttonType", "<init>", "(ILjava/util/List;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Ljava/util/List;Ljava/util/List;I)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/util/List;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Ljava/util/List;Ljava/util/List;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "o", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCatalogContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "n", "b", "I", "l", "()I", "setThumbnailCount", "(I)V", "getThumbnailCount$annotations", "()V", "c", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "setThumbnailListParam", "(Ljava/util/List;)V", "getThumbnailListParam$annotations", "d", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "k", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "setHeader", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;)V", "getHeader$annotations", "getCatalogListParam", "setCatalogListParam", "getCatalogListParam$annotations", "f", "getButtonListParam", "setButtonListParam", "getButtonListParam$annotations", "g", "i", "setButtonType", "getButtonType$annotations", "h", "getValidThumbnailList$annotations", "validThumbnailList", "getValidList$annotations", "validList", "j", "getValidButtonList$annotations", "validButtonList", "m", "thumbnailList", "catalogList", "buttonList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusCatalogContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    @JvmField
    public static final KSerializer<Object>[] l = {null, new f<>(PlusThumbnailListItem.a.a), null, new f<>(PlusCatalogListItem.a.a), new f<>(PlusButtonListItem.a.a), null};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int thumbnailCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusHeader header;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<PlusCatalogListItem> catalogListParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int buttonType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<PlusCatalogListItem> validList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: compiled from: PlusCatalogContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCatalogContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCatalogContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusCatalogContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusCatalogContent() {
        this(0, (List) null, (PlusHeader) null, (List) null, (List) null, 0, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void o(PlusCatalogContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = l;
        if (output.o(serialDesc, 0) || self.thumbnailCount != 0) {
            output.l(serialDesc, 0, self.thumbnailCount);
        }
        if (output.o(serialDesc, 1) || self.thumbnailListParam != null) {
            output.z(serialDesc, 1, pVarArr[1], self.thumbnailListParam);
        }
        if (output.o(serialDesc, 2) || self.header != null) {
            output.z(serialDesc, 2, PlusHeader.a.a, self.header);
        }
        if (output.o(serialDesc, 3) || self.catalogListParam != null) {
            output.z(serialDesc, 3, pVarArr[3], self.catalogListParam);
        }
        if (output.o(serialDesc, 4) || self.buttonListParam != null) {
            output.z(serialDesc, 4, pVarArr[4], self.buttonListParam);
        }
        if (!output.o(serialDesc, 5) && self.buttonType == 0) {
            return;
        }
        output.l(serialDesc, 5, self.buttonType);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        m();
        h();
        IntRange intRange = new IntRange(1, 10);
        List<PlusCatalogListItem> listJ = j();
        Integer numValueOf = listJ != null ? Integer.valueOf(listJ.size()) : null;
        return numValueOf != null && intRange.n(numValueOf.intValue());
    }

    public final List<PlusButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonListParam);
        }
        return this.validButtonList;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getButtonType() {
        return this.buttonType;
    }

    public final List<PlusCatalogListItem> j() {
        if (this.validList == null) {
            this.validList = C2534m.p(this.catalogListParam);
        }
        return this.validList;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final PlusHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getThumbnailCount() {
        return this.thumbnailCount;
    }

    public final List<PlusThumbnailListItem> m() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C2534m.p(this.thumbnailListParam);
        }
        return this.validThumbnailList;
    }

    public final boolean n() {
        List<PlusThumbnailListItem> listM = m();
        if (listM == null) {
            return false;
        }
        List<PlusThumbnailListItem> list = listM;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PlusThumbnailListItem) it.next()).getThumbnail());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PlusThumbnail plusThumbnail = (PlusThumbnail) obj;
            if (plusThumbnail != null && plusThumbnail.f()) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        return true;
    }

    public /* synthetic */ PlusCatalogContent(int i, int i2, List list, PlusHeader plusHeader, List list2, List list3, int i3, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.thumbnailCount = 0;
        } else {
            this.thumbnailCount = i2;
        }
        if ((i & 2) == 0) {
            this.thumbnailListParam = null;
        } else {
            this.thumbnailListParam = list;
        }
        if ((i & 4) == 0) {
            this.header = null;
        } else {
            this.header = plusHeader;
        }
        if ((i & 8) == 0) {
            this.catalogListParam = null;
        } else {
            this.catalogListParam = list2;
        }
        if ((i & 16) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list3;
        }
        if ((i & 32) == 0) {
            this.buttonType = 0;
        } else {
            this.buttonType = i3;
        }
        this.validThumbnailList = null;
        this.validList = null;
        this.validButtonList = null;
    }

    public /* synthetic */ PlusCatalogContent(int i, List list, PlusHeader plusHeader, List list2, List list3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : list, (i3 & 4) != 0 ? null : plusHeader, (i3 & 8) != 0 ? null : list2, (i3 & 16) != 0 ? null : list3, (i3 & 32) != 0 ? 0 : i2);
    }

    public PlusCatalogContent(int i, List<PlusThumbnailListItem> list, PlusHeader plusHeader, List<PlusCatalogListItem> list2, List<PlusButtonListItem> list3, int i2) {
        this.thumbnailCount = i;
        this.thumbnailListParam = list;
        this.header = plusHeader;
        this.catalogListParam = list2;
        this.buttonListParam = list3;
        this.buttonType = i2;
    }
}
