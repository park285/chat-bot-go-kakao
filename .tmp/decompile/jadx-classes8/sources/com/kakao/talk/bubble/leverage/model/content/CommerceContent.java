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
import com.kakao.talk.bubble.leverage.model.component.Commerce;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: CommerceContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("commerce")
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b=\b\u0087\b\u0018\u0000 j2\u00020\u0001:\u0002kjBq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013Bu\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0012\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020 H\u0016¢\u0006\u0004\b)\u0010\"J\u000f\u0010*\u001a\u00020 H\u0016¢\u0006\u0004\b*\u0010\"J\r\u0010+\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020#HÖ\u0001¢\u0006\u0004\b-\u0010%J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010,J\u001a\u00101\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b1\u00102R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u00104\u0012\u0004\b8\u00109\u001a\u0004\b5\u0010,\"\u0004\b6\u00107R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010:\u0012\u0004\b?\u00109\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010@\u0012\u0004\bE\u00109\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u00109\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u0010N\u0012\u0004\bS\u00109\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010T\u0012\u0004\bY\u00109\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010Z\u0012\u0004\b]\u00109\u001a\u0004\b[\u0010\\R(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010Z\u0012\u0004\b_\u00109\u001a\u0004\b^\u0010\\R$\u0010b\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b`\u0010Z\u0012\u0004\ba\u00109R$\u0010e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bc\u0010Z\u0012\u0004\bd\u00109R\u0019\u0010g\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bf\u0010\\R\u0019\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bh\u0010\\¨\u0006l"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/CommerceContent;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "profile", "buttonType", "Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "commerce", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "<init>", "(ILcom/kakao/talk/bubble/leverage/model/component/TextItem;Lcom/kakao/talk/bubble/leverage/model/component/Profile;Ljava/lang/Integer;Lcom/kakao/talk/bubble/leverage/model/component/Commerce;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/util/List;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/leverage/model/component/TextItem;Lcom/kakao/talk/bubble/leverage/model/component/Profile;Ljava/lang/Integer;Lcom/kakao/talk/bubble/leverage/model/component/Commerce;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "u", "(Lcom/kakao/talk/bubble/leverage/model/content/CommerceContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "", "h", "()F", "i", "j", "n", "()I", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "I", "s", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "r", "()Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "getTextItem$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "q", "()Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "setProfile", "(Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "getProfile$annotations", "f", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "g", "Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "o", "()Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "setCommerce", "(Lcom/kakao/talk/bubble/leverage/model/component/Commerce;)V", "getCommerce$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "p", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "getButtonListParam", "getButtonListParam$annotations", "k", "getValidThumbnailList$annotations", "validThumbnailList", "l", "getValidButtonList$annotations", "validButtonList", "t", "thumbnailList", "m", "buttonList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final /* data */ class CommerceContent extends CarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;

    @JvmField
    public static final KSerializer<Object>[] n = {null, null, null, null, null, null, new f<>(ThumbnailListItem.a.a), new f<>(ButtonListItem.a.a)};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public TextItem textItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Profile profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public Integer buttonType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public Commerce commerce;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<ThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<ThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<ButtonListItem> validButtonList;

    /* JADX INFO: compiled from: CommerceContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/CommerceContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/CommerceContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CommerceContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CommerceContent() {
        this(0, (TextItem) null, (Profile) null, (Integer) null, (Commerce) null, (Link) null, (List) null, (List) null, 255, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void u(CommerceContent self, d output, SerialDescriptor serialDesc) {
        Integer num;
        Content.f(self, output, serialDesc);
        p[] pVarArr = n;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, TextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.profile != null) {
            output.z(serialDesc, 2, Profile.a.a, self.profile);
        }
        if (output.o(serialDesc, 3) || (num = self.buttonType) == null || num.intValue() != 0) {
            output.z(serialDesc, 3, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 4) || self.commerce != null) {
            output.z(serialDesc, 4, Commerce.a.a, self.commerce);
        }
        if (output.o(serialDesc, 5) || self.link != null) {
            output.z(serialDesc, 5, Link.a.a, self.link);
        }
        if (output.o(serialDesc, 6) || self.thumbnailListParam != null) {
            output.z(serialDesc, 6, pVarArr[6], self.thumbnailListParam);
        }
        if (!output.o(serialDesc, 7) && self.buttonListParam == null) {
            return;
        }
        output.z(serialDesc, 7, pVarArr[7], self.buttonListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public String d() {
        String strD;
        String strA;
        TextItem textItem = this.textItem;
        String strD2 = "";
        if (textItem != null && (((strD = textItem.d()) != null && !StringsKt__StringsKt.z0(strD)) || ((strA = textItem.a()) != null && !StringsKt__StringsKt.z0(strA)))) {
            String strD3 = textItem.d();
            if (strD3 != null && !StringsKt__StringsKt.z0(strD3)) {
                strD2 = textItem.d();
            }
            String strA2 = textItem.a();
            if (strA2 != null && !StringsKt__StringsKt.z0(strA2)) {
                if (strD2 != null && !StringsKt__StringsKt.z0(strD2)) {
                    strD2 = strD2 + "\n\n";
                }
                return strD2 + textItem.a();
            }
        }
        return strD2;
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        TextItem textItem = this.textItem;
        boolean zIsValid = textItem != null ? textItem.isValid() : false;
        m();
        List<ThumbnailListItem> listT = t();
        return zIsValid || (listT != null ? listT.isEmpty() ^ true : false);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommerceContent)) {
            return false;
        }
        CommerceContent commerceContent = (CommerceContent) other;
        return this.thumbnailCnt == commerceContent.thumbnailCnt && Intrinsics.e(this.textItem, commerceContent.textItem) && Intrinsics.e(this.profile, commerceContent.profile) && Intrinsics.e(this.buttonType, commerceContent.buttonType) && Intrinsics.e(this.commerce, commerceContent.commerce) && Intrinsics.e(this.link, commerceContent.link) && Intrinsics.e(this.thumbnailListParam, commerceContent.thumbnailListParam) && Intrinsics.e(this.buttonListParam, commerceContent.buttonListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.content.CarouselChildContent
    public float h() {
        Thumbnail thumbnail;
        List<ThumbnailListItem> listT = t();
        if (listT == null || listT.isEmpty()) {
            return Float.MAX_VALUE;
        }
        List<ThumbnailListItem> listT2 = t();
        if (listT2 != null && !listT2.isEmpty() && (thumbnail = listT2.get(0).getThumbnail()) != null) {
            if (thumbnail.g()) {
                return 1.0f;
            }
            if (thumbnail.getHeight() != 0) {
                return thumbnail.getWidth() / thumbnail.getHeight();
            }
        }
        return super.h();
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.thumbnailCnt) * 31;
        TextItem textItem = this.textItem;
        int iHashCode2 = (iHashCode + (textItem == null ? 0 : textItem.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode3 = (iHashCode2 + (profile == null ? 0 : profile.hashCode())) * 31;
        Integer num = this.buttonType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Commerce commerce = this.commerce;
        int iHashCode5 = (iHashCode4 + (commerce == null ? 0 : commerce.hashCode())) * 31;
        Link link = this.link;
        int iHashCode6 = (iHashCode5 + (link == null ? 0 : link.hashCode())) * 31;
        List<ThumbnailListItem> list = this.thumbnailListParam;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<ButtonListItem> list2 = this.buttonListParam;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.kakao.talk.bubble.leverage.model.content.CarouselChildContent
    public boolean i() {
        List<ThumbnailListItem> listT = t();
        if (listT == null) {
            return false;
        }
        List<ThumbnailListItem> list = listT;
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

    @Override // com.kakao.talk.bubble.leverage.model.content.CarouselChildContent
    public boolean j() {
        Commerce commerce = this.commerce;
        return (commerce == null || !commerce.h() || commerce.i()) ? false : true;
    }

    public final List<ButtonListItem> m() {
        if (this.validButtonList == null) {
            this.validButtonList = C1118q.y(this.buttonListParam);
        }
        return this.validButtonList;
    }

    public final int n() {
        Integer num = this.buttonType;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Commerce getCommerce() {
        return this.commerce;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final TextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<ThumbnailListItem> t() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C1118q.y(this.thumbnailListParam);
        }
        return this.validThumbnailList;
    }

    public String toString() {
        return "CommerceContent(thumbnailCnt=" + this.thumbnailCnt + ", textItem=" + this.textItem + ", profile=" + this.profile + ", buttonType=" + this.buttonType + ", commerce=" + this.commerce + ", link=" + this.link + ", thumbnailListParam=" + this.thumbnailListParam + ", buttonListParam=" + this.buttonListParam + ")";
    }

    public /* synthetic */ CommerceContent(int i, int i2, TextItem textItem, Profile profile, Integer num, Commerce commerce, Link link, List list, List list2, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.thumbnailCnt = 0;
        } else {
            this.thumbnailCnt = i2;
        }
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = textItem;
        }
        if ((i & 4) == 0) {
            this.profile = null;
        } else {
            this.profile = profile;
        }
        if ((i & 8) == 0) {
            this.buttonType = 0;
        } else {
            this.buttonType = num;
        }
        if ((i & 16) == 0) {
            this.commerce = null;
        } else {
            this.commerce = commerce;
        }
        if ((i & 32) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
        if ((i & 64) == 0) {
            this.thumbnailListParam = null;
        } else {
            this.thumbnailListParam = list;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list2;
        }
        this.validThumbnailList = null;
        this.validButtonList = null;
    }

    public /* synthetic */ CommerceContent(int i, TextItem textItem, Profile profile, Integer num, Commerce commerce, Link link, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : textItem, (i2 & 4) != 0 ? null : profile, (i2 & 8) != 0 ? 0 : num, (i2 & 16) != 0 ? null : commerce, (i2 & 32) != 0 ? null : link, (i2 & 64) != 0 ? null : list, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : list2);
    }

    public CommerceContent(int i, TextItem textItem, Profile profile, Integer num, Commerce commerce, Link link, List<ThumbnailListItem> list, List<ButtonListItem> list2) {
        this.thumbnailCnt = i;
        this.textItem = textItem;
        this.profile = profile;
        this.buttonType = num;
        this.commerce = commerce;
        this.link = link;
        this.thumbnailListParam = list;
        this.buttonListParam = list2;
    }
}
