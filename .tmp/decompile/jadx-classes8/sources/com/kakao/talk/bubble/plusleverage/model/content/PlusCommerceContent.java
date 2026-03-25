package com.kakao.talk.bubble.plusleverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Ry0.C2534m;
import Sz0.t;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCommerce;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusProfile;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusCommerceContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("commerce")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\bA\b\u0007\u0018\u0000 f2\u00020\u0001:\u0002gfB\u0095\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020!H\u0016¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020!H\u0016¢\u0006\u0004\b+\u0010#J\r\u0010,\u001a\u00020\u0002¢\u0006\u0004\b,\u0010-R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b3\u00104\u001a\u0004\b0\u0010-\"\u0004\b1\u00102R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u00105\u0012\u0004\b:\u00104\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010;\u0012\u0004\b@\u00104\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bA\u0010B\u0012\u0004\bG\u00104\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bH\u0010I\u0012\u0004\bN\u00104\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010O\u0012\u0004\bT\u00104\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010U\u0012\u0004\bX\u00104\u001a\u0004\bV\u0010WR(\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010U\u0012\u0004\b[\u00104\u001a\u0004\bZ\u0010WR0\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b]\u0010U\u0012\u0004\ba\u00104\u001a\u0004\b^\u0010W\"\u0004\b_\u0010`R0\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bb\u0010U\u0012\u0004\be\u00104\u001a\u0004\bc\u0010W\"\u0004\bd\u0010`R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010UR\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010U¨\u0006h"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselChildContent;", "", "seen0", "thumbnailCnt", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "profile", "buttonType", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;", "commerce", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailList", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonList", "validThumbnailList", "validButtonList", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IILcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;Ljava/lang/Integer;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "u", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "", "h", "()F", "i", "j", "n", "()I", "c", "I", "s", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "r", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "getTextItem$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "q", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "setProfile", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;)V", "getProfile$annotations", "f", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "g", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;", "o", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;", "setCommerce", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;)V", "getCommerce$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "p", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "thumbnailListParam", "getButtonListParam", "getButtonListParam$annotations", "buttonListParam", "k", "t", "setThumbnailList", "(Ljava/util/List;)V", "getThumbnailList$annotations", "l", "m", "setButtonList", "getButtonList$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final class PlusCommerceContent extends PlusCarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int o = 8;

    @JvmField
    public static final KSerializer<Object>[] p;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusTextItem textItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PlusProfile profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Integer buttonType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public PlusCommerce commerce;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: compiled from: PlusCommerceContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusCommerceContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusCommerceContent.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusCommerceContent> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("commerce", aVar, 10);
            j0.p("THC", true);
            j0.p("TI", true);
            j0.p("PR", true);
            j0.p("BUT", false);
            j0.p("CMC", true);
            j0.p("L", true);
            j0.p("THL", true);
            j0.p("BUL", true);
            j0.p("validThumbnailList", true);
            j0.p("validButtonList", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusCommerceContent deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            List list;
            PlusLink plusLink;
            List list2;
            PlusCommerce plusCommerce;
            List list3;
            List list4;
            Integer num;
            PlusProfile plusProfile;
            int i;
            PlusTextItem plusTextItem;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusCommerceContent.p;
            int i2 = 9;
            int i3 = 8;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                PlusTextItem plusTextItem2 = (PlusTextItem) cVarB.y(serialDescriptor, 1, PlusTextItem.a.a, (Object) null);
                PlusProfile plusProfile2 = (PlusProfile) cVarB.y(serialDescriptor, 2, PlusProfile.a.a, (Object) null);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 3, X.a, (Object) null);
                PlusCommerce plusCommerce2 = (PlusCommerce) cVarB.y(serialDescriptor, 4, PlusCommerce.a.a, (Object) null);
                PlusLink plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 5, PlusLink.a.a, (Object) null);
                List list5 = (List) cVarB.y(serialDescriptor, 6, cVarArr[6], (Object) null);
                List list6 = (List) cVarB.y(serialDescriptor, 7, cVarArr[7], (Object) null);
                List list7 = (List) cVarB.y(serialDescriptor, 8, cVarArr[8], (Object) null);
                list3 = (List) cVarB.y(serialDescriptor, 9, cVarArr[9], (Object) null);
                plusLink = plusLink2;
                num = num2;
                plusCommerce = plusCommerce2;
                plusProfile = plusProfile2;
                i = 1023;
                list = list6;
                list2 = list5;
                list4 = list7;
                plusTextItem = plusTextItem2;
            } else {
                int i4 = 7;
                int i5 = 6;
                boolean z = true;
                iE = 0;
                List list8 = null;
                PlusLink plusLink3 = null;
                List list9 = null;
                PlusCommerce plusCommerce3 = null;
                List list10 = null;
                List list11 = null;
                Integer num3 = null;
                PlusTextItem plusTextItem3 = null;
                int i6 = 0;
                PlusProfile plusProfile3 = null;
                while (z) {
                    int i7 = i3;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 0:
                            iE = cVarB.e(serialDescriptor, 0);
                            i6 |= 1;
                            i2 = 9;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 1:
                            plusTextItem3 = (PlusTextItem) cVarB.y(serialDescriptor, 1, PlusTextItem.a.a, plusTextItem3);
                            i6 |= 2;
                            i2 = 9;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 2:
                            plusProfile3 = (PlusProfile) cVarB.y(serialDescriptor, 2, PlusProfile.a.a, plusProfile3);
                            i6 |= 4;
                            i2 = 9;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 3:
                            num3 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num3);
                            i6 |= 8;
                            i2 = 9;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 4:
                            plusCommerce3 = (PlusCommerce) cVarB.y(serialDescriptor, 4, PlusCommerce.a.a, plusCommerce3);
                            i6 |= 16;
                            i2 = 9;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 5:
                            plusLink3 = (PlusLink) cVarB.y(serialDescriptor, 5, PlusLink.a.a, plusLink3);
                            i6 |= 32;
                            i2 = 9;
                            i3 = 8;
                            i5 = 6;
                            i4 = 7;
                            break;
                        case 6:
                            list9 = (List) cVarB.y(serialDescriptor, i5, cVarArr[i5], list9);
                            i6 |= 64;
                            i2 = 9;
                            i3 = 8;
                            i4 = 7;
                            break;
                        case 7:
                            list8 = (List) cVarB.y(serialDescriptor, i4, cVarArr[i4], list8);
                            i6 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            i2 = 9;
                            i3 = 8;
                            break;
                        case 8:
                            list11 = (List) cVarB.y(serialDescriptor, i7, cVarArr[i7], list11);
                            i6 |= 256;
                            i3 = i7;
                            i2 = 9;
                            break;
                        case 9:
                            list10 = (List) cVarB.y(serialDescriptor, i2, cVarArr[i2], list10);
                            i6 |= 512;
                            i3 = i7;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                list = list8;
                plusLink = plusLink3;
                list2 = list9;
                plusCommerce = plusCommerce3;
                list3 = list10;
                list4 = list11;
                num = num3;
                plusProfile = plusProfile3;
                i = i6;
                plusTextItem = plusTextItem3;
            }
            int i8 = iE;
            cVarB.c(serialDescriptor);
            return new PlusCommerceContent(i, i8, plusTextItem, plusProfile, num, plusCommerce, plusLink, list2, list, list4, list3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusCommerceContent value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PlusCommerceContent.u(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = PlusCommerceContent.p;
            KSerializer<?> kSerializer = X.a;
            return new KSerializer[]{kSerializer, Ny0.a.u(PlusTextItem.a.a), Ny0.a.u(PlusProfile.a.a), Ny0.a.u(kSerializer), Ny0.a.u(PlusCommerce.a.a), Ny0.a.u(PlusLink.a.a), Ny0.a.u(kSerializerArr[6]), Ny0.a.u(kSerializerArr[7]), Ny0.a.u(kSerializerArr[8]), Ny0.a.u(kSerializerArr[9])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        PlusThumbnailListItem.a aVar = PlusThumbnailListItem.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        PlusButtonListItem.a aVar2 = PlusButtonListItem.a.a;
        p = new KSerializer[]{null, null, null, null, null, null, fVar, new f<>(aVar2), new f<>(aVar), new f<>(aVar2)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlusCommerceContent(int i, int i2, PlusTextItem plusTextItem, PlusProfile plusProfile, Integer num, PlusCommerce plusCommerce, PlusLink plusLink, List list, List list2, List list3, List list4, T0 t0) {
        super(i, t0);
        if (8 != (i & 8)) {
            E0.b(i, 8, a.a.getDescriptor());
        }
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = plusTextItem;
        }
        if ((i & 4) == 0) {
            this.profile = null;
        } else {
            this.profile = plusProfile;
        }
        this.buttonType = num;
        if ((i & 16) == 0) {
            this.commerce = null;
        } else {
            this.commerce = plusCommerce;
        }
        if ((i & 32) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
        this.thumbnailListParam = null;
        this.buttonListParam = null;
        if ((i & 64) == 0) {
            this.thumbnailList = null;
        } else {
            this.thumbnailList = list;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list2;
        }
        if ((i & 256) == 0) {
            this.validThumbnailList = null;
        } else {
            this.validThumbnailList = list3;
        }
        if ((i & 512) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void u(PlusCommerceContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = p;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, PlusTextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.profile != null) {
            output.z(serialDesc, 2, PlusProfile.a.a, self.profile);
        }
        output.z(serialDesc, 3, X.a, self.buttonType);
        if (output.o(serialDesc, 4) || self.commerce != null) {
            output.z(serialDesc, 4, PlusCommerce.a.a, self.commerce);
        }
        if (output.o(serialDesc, 5) || self.link != null) {
            output.z(serialDesc, 5, PlusLink.a.a, self.link);
        }
        if (output.o(serialDesc, 6) || !Intrinsics.e(self.t(), self.thumbnailListParam)) {
            output.z(serialDesc, 6, pVarArr[6], self.t());
        }
        if (output.o(serialDesc, 7) || !Intrinsics.e(self.m(), self.buttonListParam)) {
            output.z(serialDesc, 7, pVarArr[7], self.m());
        }
        if (output.o(serialDesc, 8) || self.validThumbnailList != null) {
            output.z(serialDesc, 8, pVarArr[8], self.validThumbnailList);
        }
        if (!output.o(serialDesc, 9) && self.validButtonList == null) {
            return;
        }
        output.z(serialDesc, 9, pVarArr[9], self.validButtonList);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public String d() {
        String strD;
        PlusTextItem plusTextItem = this.textItem;
        strD = "";
        if (plusTextItem != null && (t.u(plusTextItem.d()) || t.u(plusTextItem.a()))) {
            strD = t.u(plusTextItem.d()) ? plusTextItem.d() : "";
            if (t.u(plusTextItem.a())) {
                if (t.u(strD)) {
                    strD = strD + "\n\n";
                }
                return strD + plusTextItem.a();
            }
        }
        return strD;
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        PlusTextItem plusTextItem = this.textItem;
        boolean z = plusTextItem != null && plusTextItem.isValid();
        m();
        List<PlusThumbnailListItem> listT = t();
        return z || (listT != null && (listT.isEmpty() ^ true));
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent
    public float h() {
        PlusThumbnail thumbnail;
        List<PlusThumbnailListItem> listT = t();
        if (listT == null || listT.isEmpty()) {
            return Float.MAX_VALUE;
        }
        List<PlusThumbnailListItem> listT2 = t();
        if (listT2 != null && !listT2.isEmpty() && (thumbnail = listT2.get(0).getThumbnail()) != null) {
            if (thumbnail.f()) {
                return 1.0f;
            }
            if (thumbnail.getHeight() != 0) {
                return thumbnail.getWidth() / thumbnail.getHeight();
            }
        }
        return super.h();
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent
    public boolean i() {
        List<PlusThumbnailListItem> listT = t();
        if (listT == null) {
            return false;
        }
        List<PlusThumbnailListItem> list = listT;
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

    @Override // com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent
    public boolean j() {
        PlusCommerce plusCommerce = this.commerce;
        return (plusCommerce == null || !plusCommerce.g() || plusCommerce.h()) ? false : true;
    }

    public final List<PlusButtonListItem> m() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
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
    public final PlusCommerce getCommerce() {
        return this.commerce;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final PlusProfile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final PlusTextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<PlusThumbnailListItem> t() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C2534m.p(this.thumbnailList);
        }
        return this.validThumbnailList;
    }
}
