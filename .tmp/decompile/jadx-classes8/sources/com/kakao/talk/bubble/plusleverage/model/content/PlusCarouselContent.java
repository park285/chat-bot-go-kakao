package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import Ry0.C2526e;
import cn.EnumC1821a;
import com.google.common.collect.K;
import com.google.common.collect.k;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselHead;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselTail;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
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

/* JADX INFO: compiled from: PlusCarouselContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o(with = C2526e.class)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b.\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BBB\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0013J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0013J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0013R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u0010\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010\u0010\u001a\u0004\b$\u0010%R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010\u0010\u001a\u0004\b)\u0010*R-\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010,\u0012\u0004\b/\u0010\u0010\u001a\u0004\b-\u0010.R*\u00105\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u0010#\u0012\u0004\b4\u0010\u0010\u001a\u0004\b1\u0010%\"\u0004\b2\u00103R*\u0010;\u001a\u0004\u0018\u00010\u00068F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u0010(\u0012\u0004\b:\u0010\u0010\u001a\u0004\b7\u0010*\"\u0004\b8\u00109R5\u0010A\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b<\u0010,\u0012\u0004\b@\u0010\u0010\u001a\u0004\b=\u0010.\"\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "", "type", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "headParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;", "tailParam", "", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselChildContent;", "Lkotlin/jvm/JvmSuppressWildcards;", "listParam", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;Ljava/util/List;)V", "", "y", "()V", "", "e", "()Z", "u", "", "k", "()F", "w", "v", "x", "b", "Ljava/lang/String;", "t", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getType$annotations", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "o", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "getHeadParam$annotations", "d", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;", "s", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;", "getTailParam$annotations", "Ljava/util/List;", "q", "()Ljava/util/List;", "getListParam$annotations", "f", "n", "setHead", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;)V", "getHead$annotations", "head", "g", "r", "setTail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;)V", "getTail$annotations", "tail", "h", "p", "setItemList", "(Ljava/util/List;)V", "getItemList$annotations", "itemList", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusCarouselContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusCarouselHead headParam;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusCarouselTail tailParam;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<PlusCarouselChildContent> listParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PlusCarouselHead head;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public PlusCarouselTail tail;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<PlusCarouselChildContent> itemList;

    /* JADX INFO: compiled from: PlusCarouselContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent$Companion;", "", "<init>", "()V", "MIN_IMAGE_VIEW_RATIO", "", "MAX_IMAGE_VIEW_RATIO", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PlusCarouselContent> serializer() {
            return C2526e.a;
        }

        public Companion() {
        }
    }

    public PlusCarouselContent() {
        this(null, null, null, null, 15, null);
    }

    public static final boolean A(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final float l(PlusCarouselChildContent plusCarouselChildContent) {
        Intrinsics.j(plusCarouselChildContent, "it");
        return plusCarouselChildContent.h();
    }

    public static final boolean m(Ref.FloatRef floatRef, float f) {
        return f < floatRef.C;
    }

    public static final boolean z(PlusCarouselChildContent plusCarouselChildContent) {
        return plusCarouselChildContent != null && plusCarouselChildContent.e();
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        List<PlusCarouselChildContent> list = this.itemList;
        boolean z = false;
        if (list != null && list.isEmpty()) {
            z = true;
        }
        return !z;
    }

    public final float k() {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.C = 2.0f;
        List<PlusCarouselChildContent> list = this.itemList;
        if (list != null) {
            Iterator it = SequencesKt___SequencesKt.R(SequencesKt___SequencesKt.e0(CollectionsKt.asSequence(list), new Function1() { // from class: fn.d
                public final Object invoke(Object obj) {
                    return Float.valueOf(PlusCarouselContent.l((PlusCarouselChildContent) obj));
                }
            }), new Function1() { // from class: fn.e
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(PlusCarouselContent.m(floatRef, ((Float) obj).floatValue()));
                }
            }).iterator();
            while (it.hasNext()) {
                floatRef.C = ((Number) it.next()).floatValue();
            }
        }
        return Math.min(Math.max(floatRef.C, 0.5f), 2.0f);
    }

    public final PlusCarouselHead n() {
        if (s.J(this.type, EnumC1821a.COMMERCE.getType(), true) || s.J(this.type, EnumC1821a.FEED.getType(), true)) {
            return this.head;
        }
        return null;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final PlusCarouselHead getHeadParam() {
        return this.headParam;
    }

    public final List<PlusCarouselChildContent> p() {
        return this.itemList;
    }

    public final List<PlusCarouselChildContent> q() {
        return this.listParam;
    }

    public final PlusCarouselTail r() {
        if (s.J(this.type, EnumC1821a.COMMERCE.getType(), true) || s.J(this.type, EnumC1821a.FEED.getType(), true)) {
            return this.tail;
        }
        return null;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final PlusCarouselTail getTailParam() {
        return this.tailParam;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean u() {
        PlusCarouselTail plusCarouselTailR = r();
        return plusCarouselTailR != null && plusCarouselTailR.e();
    }

    public final boolean v() {
        List<PlusCarouselChildContent> list = this.itemList;
        if (list != null) {
            List<PlusCarouselChildContent> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((PlusCarouselChildContent) it.next()) instanceof PlusUnknownContent) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean w() {
        List<PlusCarouselChildContent> list = this.itemList;
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PlusCarouselChildContent) obj).i()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return false;
        }
        return true;
    }

    public final boolean x() {
        List<PlusCarouselChildContent> list = this.itemList;
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PlusCarouselChildContent) obj).j()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return false;
        }
        return true;
    }

    public final void y() {
        List<PlusCarouselChildContent> list = this.itemList;
        if (list != null) {
            final Function1 function1 = new Function1() { // from class: fn.b
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(PlusCarouselContent.z((PlusCarouselChildContent) obj));
                }
            };
            this.itemList = K.i(k.b(list, new r() { // from class: fn.c
                public final boolean apply(Object obj) {
                    return PlusCarouselContent.A(function1, obj);
                }
            }));
        }
    }

    public /* synthetic */ PlusCarouselContent(String str, PlusCarouselHead plusCarouselHead, PlusCarouselTail plusCarouselTail, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : plusCarouselHead, (i2 & 4) != 0 ? null : plusCarouselTail, (i2 & 8) != 0 ? null : list);
    }

    public PlusCarouselContent(String str, PlusCarouselHead plusCarouselHead, PlusCarouselTail plusCarouselTail, List<PlusCarouselChildContent> list) {
        this.type = str;
        this.headParam = plusCarouselHead;
        this.tailParam = plusCarouselTail;
        this.listParam = list;
        this.head = plusCarouselHead;
        this.tail = plusCarouselTail;
        this.itemList = list;
        y();
    }
}
