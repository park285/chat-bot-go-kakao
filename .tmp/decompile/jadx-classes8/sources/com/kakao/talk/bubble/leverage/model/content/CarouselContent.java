package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import Rm.a;
import Ry0.C1106e;
import com.google.common.collect.K;
import com.google.common.collect.k;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.CarouselHead;
import com.kakao.talk.bubble.leverage.model.component.CarouselTail;
import com.kakao.talk.bubble.leverage.model.content.CarouselChildContent;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import iy0.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.serialization.KSerializer;
import pa.r;

/* JADX INFO: compiled from: CarouselContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("carousel")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0001ABB\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0013J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b(\u0010\u0010\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010\u0010\u001a\u0004\b+\u0010,R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010\u0010\u001a\u0004\b0\u00101R-\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u00103\u0012\u0004\b6\u0010\u0010\u001a\u0004\b4\u00105R5\u0010<\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u00103\u0012\u0004\b;\u0010\u0010\u001a\u0004\b8\u00105\"\u0004\b9\u0010:R\u0013\u0010>\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b=\u0010,R\u0013\u0010@\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b?\u00101¨\u0006B"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "", "type", "Lcom/kakao/talk/bubble/leverage/model/component/CarouselHead;", "headParam", "Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;", "tailParam", "", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselChildContent;", "Lkotlin/jvm/JvmSuppressWildcards;", "listParam", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/CarouselHead;Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;Ljava/util/List;)V", "", "x", "()V", "", "e", "()Z", "u", "", "k", "()F", "v", "w", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "t", "setType", "(Ljava/lang/String;)V", "getType$annotations", "c", "Lcom/kakao/talk/bubble/leverage/model/component/CarouselHead;", "o", "()Lcom/kakao/talk/bubble/leverage/model/component/CarouselHead;", "getHeadParam$annotations", "d", "Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;", "s", "()Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;", "getTailParam$annotations", "Ljava/util/List;", "q", "()Ljava/util/List;", "getListParam$annotations", "f", "p", "setItemList", "(Ljava/util/List;)V", "getItemList$annotations", "itemList", "n", "head", "r", "tail", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o(with = C1106e.class)
@SourceDebugExtension
public final /* data */ class CarouselContent extends Content {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final CarouselHead headParam;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final CarouselTail tailParam;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<CarouselChildContent> listParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<CarouselChildContent> itemList;

    /* JADX INFO: compiled from: CarouselContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent$Companion;", "", "<init>", "()V", "MIN_IMAGE_VIEW_RATIO", "", "MAX_IMAGE_VIEW_RATIO", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CarouselContent> serializer() {
            return C1106e.a;
        }

        public Companion() {
        }
    }

    public CarouselContent() {
        this(null, null, null, null, 15, null);
    }

    public static final float l(CarouselChildContent carouselChildContent) {
        Intrinsics.j(carouselChildContent, "it");
        return carouselChildContent.h();
    }

    public static final boolean m(Ref.FloatRef floatRef, float f) {
        return f < floatRef.C;
    }

    public static final boolean y(CarouselChildContent carouselChildContent) {
        return carouselChildContent != null && carouselChildContent.e();
    }

    public static final boolean z(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        List<CarouselChildContent> list = this.itemList;
        boolean z = false;
        if (list != null && list.isEmpty()) {
            z = true;
        }
        return !z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarouselContent)) {
            return false;
        }
        CarouselContent carouselContent = (CarouselContent) other;
        return Intrinsics.e(this.type, carouselContent.type) && Intrinsics.e(this.headParam, carouselContent.headParam) && Intrinsics.e(this.tailParam, carouselContent.tailParam) && Intrinsics.e(this.listParam, carouselContent.listParam);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CarouselHead carouselHead = this.headParam;
        int iHashCode2 = (iHashCode + (carouselHead == null ? 0 : carouselHead.hashCode())) * 31;
        CarouselTail carouselTail = this.tailParam;
        int iHashCode3 = (iHashCode2 + (carouselTail == null ? 0 : carouselTail.hashCode())) * 31;
        List<CarouselChildContent> list = this.listParam;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final float k() {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.C = 2.0f;
        List<CarouselChildContent> list = this.itemList;
        if (list != null) {
            Iterator it = SequencesKt___SequencesKt.R(SequencesKt___SequencesKt.e0(CollectionsKt.asSequence(list), new Function1() { // from class: Um.d
                public final Object invoke(Object obj) {
                    return Float.valueOf(CarouselContent.l((CarouselChildContent) obj));
                }
            }), new Function1() { // from class: Um.e
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CarouselContent.m(floatRef, ((Float) obj).floatValue()));
                }
            }).iterator();
            while (it.hasNext()) {
                floatRef.C = ((Number) it.next()).floatValue();
            }
        }
        return Math.min(Math.max(floatRef.C, 0.75f), 2.0f);
    }

    public final CarouselHead n() {
        CarouselHead carouselHead = this.headParam;
        if (carouselHead == null) {
            return null;
        }
        if (s.J(this.type, a.COMMERCE.getType(), true) || s.J(this.type, a.FEED.getType(), true)) {
            return carouselHead;
        }
        return null;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final CarouselHead getHeadParam() {
        return this.headParam;
    }

    public final List<CarouselChildContent> p() {
        return this.itemList;
    }

    public final List<CarouselChildContent> q() {
        return this.listParam;
    }

    public final CarouselTail r() {
        CarouselTail carouselTail = this.tailParam;
        if (carouselTail == null) {
            return null;
        }
        if (s.J(this.type, a.COMMERCE.getType(), true) || s.J(this.type, a.FEED.getType(), true)) {
            return carouselTail;
        }
        return null;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final CarouselTail getTailParam() {
        return this.tailParam;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public String toString() {
        return "CarouselContent(type=" + this.type + ", headParam=" + this.headParam + ", tailParam=" + this.tailParam + ", listParam=" + this.listParam + ")";
    }

    public final boolean u() {
        CarouselTail carouselTailR = r();
        if (carouselTailR != null) {
            return carouselTailR.e();
        }
        return false;
    }

    public final boolean v() {
        List<CarouselChildContent> list = this.itemList;
        if (list != null) {
            List<CarouselChildContent> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((CarouselChildContent) it.next()) instanceof UnknownContent) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        List<CarouselChildContent> list = this.itemList;
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CarouselChildContent) obj).j()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return false;
        }
        return true;
    }

    public final void x() {
        List<CarouselChildContent> list = this.itemList;
        if (list != null) {
            final Function1 function1 = new Function1() { // from class: Um.b
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CarouselContent.y((CarouselChildContent) obj));
                }
            };
            this.itemList = K.i(k.b(list, new r() { // from class: Um.c
                public final boolean apply(Object obj) {
                    return CarouselContent.z(function1, obj);
                }
            }));
        }
    }

    public /* synthetic */ CarouselContent(String str, CarouselHead carouselHead, CarouselTail carouselTail, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : carouselHead, (i & 4) != 0 ? null : carouselTail, (i & 8) != 0 ? null : list);
    }

    public CarouselContent(String str, CarouselHead carouselHead, CarouselTail carouselTail, List<CarouselChildContent> list) {
        this.type = str;
        this.headParam = carouselHead;
        this.tailParam = carouselTail;
        this.listParam = list;
        this.itemList = list;
        x();
    }
}
