package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import My0.p;
import Qy0.C;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import android.icu.text.DecimalFormat;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import en.c;
import en.d;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusCatalogListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b>\b\u0007\u0018\u0000 b2\u00020\u0001:\u0002b4B¹\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018B¯\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001dH\u0016¢\u0006\u0004\b(\u0010\u001fJ!\u0010+\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010*\u001a\u00020\u001d¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001d¢\u0006\u0004\b-\u0010\u001fJ\r\u0010.\u001a\u00020\u001d¢\u0006\u0004\b.\u0010\u001fJ\r\u0010/\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u001d¢\u0006\u0004\b1\u0010\u001fJ\r\u00102\u001a\u00020\u001d¢\u0006\u0004\b2\u0010\u001fJ\r\u00103\u001a\u00020\u001d¢\u0006\u0004\b3\u0010\u001fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u00109\u001a\u0004\b<\u0010=R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010@\u0012\u0004\bB\u00109\u001a\u0004\bA\u00100R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010@\u0012\u0004\bC\u00109\u001a\u0004\b:\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010E\u0012\u0004\bH\u00109\u001a\u0004\bF\u0010GR\"\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u0010E\u0012\u0004\bJ\u00109\u001a\u0004\b?\u0010GR\"\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010E\u0012\u0004\bL\u00109\u001a\u0004\bI\u0010GR\"\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010@\u0012\u0004\bN\u00109\u001a\u0004\bK\u00100R\"\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010E\u0012\u0004\bP\u00109\u001a\u0004\bO\u0010GR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010@\u0012\u0004\bS\u00109\u001a\u0004\bR\u00100R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bF\u0010T\u0012\u0004\bW\u00109\u001a\u0004\bU\u0010VR\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010E\u0012\u0004\bX\u00109\u001a\u0004\bD\u0010GR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bR\u0010@\u0012\u0004\bZ\u00109\u001a\u0004\bY\u00100R \u0010\u0014\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010[\u0012\u0004\b^\u00109\u001a\u0004\b\\\u0010]R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010_\u0012\u0004\ba\u00109\u001a\u0004\bM\u0010`¨\u0006c"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "Len/d;", "Len/c;", "type", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "title", "description", "", "regularPrice", "discountPrice", "generalPrice", "generalPriceDescription", "specialPrice", "specialPriceDescription", "", "fixedRate", "fixedAmount", "currencyUnit", "currentPosition", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "<init>", "(Len/c;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILen/c;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;LQy0/T0;)V", "", "v", "()Z", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "w", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isValid", "price", "hasCurrencyUnit", "i", "(Ljava/lang/Double;Z)Ljava/lang/String;", "q", "r", "d", "()Ljava/lang/String;", "s", "t", "u", "a", "Len/c;", "p", "()Len/c;", "getType$annotations", "()V", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "n", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail$annotations", "c", "Ljava/lang/String;", "o", "getTitle$annotations", "getDescription$annotations", "e", "Ljava/lang/Double;", "k", "()Ljava/lang/Double;", "getRegularPrice$annotations", "f", "getDiscountPrice$annotations", "g", "getGeneralPrice$annotations", "h", "getGeneralPriceDescription$annotations", "l", "getSpecialPrice$annotations", "j", "m", "getSpecialPriceDescription$annotations", "Ljava/lang/Integer;", "getFixedRate", "()Ljava/lang/Integer;", "getFixedRate$annotations", "getFixedAmount$annotations", "getCurrencyUnit", "getCurrencyUnit$annotations", "I", "getCurrentPosition", "()I", "getCurrentPosition$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "getLink$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusCatalogListItem implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    @JvmField
    public static final KSerializer<Object>[] q = {J.c("com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogType", c.values()), null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Double regularPrice;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Double discountPrice;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Double generalPrice;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String generalPriceDescription;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Double specialPrice;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String specialPriceDescription;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Integer fixedRate;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Double fixedAmount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String currencyUnit;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int currentPosition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final PlusLink link;

    /* JADX INFO: compiled from: PlusCatalogListItem.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem$Companion;", "", "<init>", "()V", "", "", "a", "(D)Z", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "serializer", "()Lkotlinx/serialization/KSerializer;", "MAX_RP_DP", "D", "MAX_FD", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(double d) {
            return 0.0d <= d && d <= 9.9999999E7d;
        }

        public final KSerializer<PlusCatalogListItem> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PlusCatalogListItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusCatalogListItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogListItem", aVar, 15);
            j0.p("TYPE", true);
            j0.p("TH", true);
            j0.p("T", true);
            j0.p("D", true);
            j0.p("RP", true);
            j0.p("DP", true);
            j0.p("GP", true);
            j0.p("GPD", true);
            j0.p("SP", true);
            j0.p("SPD", true);
            j0.p("DR", true);
            j0.p("FD", true);
            j0.p("CU", true);
            j0.p("CP", true);
            j0.p("L", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusCatalogListItem deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Double d;
            c cVar;
            String str;
            PlusLink plusLink;
            Integer num;
            Double d2;
            String str2;
            Double d3;
            Double d4;
            String str3;
            Double d5;
            PlusThumbnail plusThumbnail;
            String str4;
            String str5;
            int i2;
            String str6;
            String str7;
            String str8;
            PlusThumbnail plusThumbnail2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusCatalogListItem.q;
            PlusLink plusLink2 = null;
            if (cVarB.i()) {
                c cVar2 = (c) cVarB.y(serialDescriptor, 0, cVarArr[0], (Object) null);
                PlusThumbnail plusThumbnail3 = (PlusThumbnail) cVarB.y(serialDescriptor, 1, PlusThumbnail.a.a, (Object) null);
                Y0 y0 = Y0.a;
                String str9 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str10 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                C c = C.a;
                Double d6 = (Double) cVarB.y(serialDescriptor, 4, c, (Object) null);
                Double d7 = (Double) cVarB.y(serialDescriptor, 5, c, (Object) null);
                Double d8 = (Double) cVarB.y(serialDescriptor, 6, c, (Object) null);
                String str11 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                Double d9 = (Double) cVarB.y(serialDescriptor, 8, c, (Object) null);
                String str12 = (String) cVarB.y(serialDescriptor, 9, y0, (Object) null);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 10, X.a, (Object) null);
                d = (Double) cVarB.y(serialDescriptor, 11, c, (Object) null);
                String str13 = (String) cVarB.y(serialDescriptor, 12, y0, (Object) null);
                int iE = cVarB.e(serialDescriptor, 13);
                i = 32767;
                num = num2;
                plusLink = (PlusLink) cVarB.y(serialDescriptor, 14, PlusLink.a.a, (Object) null);
                str4 = str9;
                str5 = str13;
                str = str10;
                str3 = str12;
                str2 = str11;
                d3 = d8;
                d5 = d7;
                i2 = iE;
                d2 = d9;
                d4 = d6;
                plusThumbnail = plusThumbnail3;
                cVar = cVar2;
            } else {
                int i3 = 1;
                i = 0;
                int i4 = 0;
                int iE2 = 0;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                PlusThumbnail plusThumbnail4 = null;
                d = null;
                Integer num3 = null;
                Double d10 = null;
                String str17 = null;
                Double d11 = null;
                Double d12 = null;
                String str18 = null;
                Double d13 = null;
                c cVar3 = null;
                while (i3 != 0) {
                    PlusThumbnail plusThumbnail5 = plusThumbnail4;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            i3 = i4;
                            str14 = str14;
                            plusThumbnail4 = plusThumbnail5;
                            i4 = i3;
                            break;
                        case 0:
                            str7 = str14;
                            str8 = str16;
                            int i5 = i4;
                            cVar3 = (c) cVarB.y(serialDescriptor, i5, cVarArr[i4], cVar3);
                            i |= 1;
                            plusThumbnail2 = plusThumbnail5;
                            i4 = i5;
                            plusThumbnail4 = plusThumbnail2;
                            str16 = str8;
                            str14 = str7;
                            break;
                        case 1:
                            str7 = str14;
                            str8 = str16;
                            plusThumbnail2 = (PlusThumbnail) cVarB.y(serialDescriptor, 1, PlusThumbnail.a.a, plusThumbnail5);
                            i |= 2;
                            plusThumbnail4 = plusThumbnail2;
                            str16 = str8;
                            str14 = str7;
                            break;
                        case 2:
                            str16 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str16);
                            i |= 4;
                            str14 = str14;
                            plusThumbnail4 = plusThumbnail5;
                            break;
                        case 3:
                            str6 = str16;
                            str15 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str15);
                            i |= 8;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 4:
                            str6 = str16;
                            d12 = (Double) cVarB.y(serialDescriptor, 4, C.a, d12);
                            i |= 16;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 5:
                            str6 = str16;
                            d13 = (Double) cVarB.y(serialDescriptor, 5, C.a, d13);
                            i |= 32;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 6:
                            str6 = str16;
                            d11 = (Double) cVarB.y(serialDescriptor, 6, C.a, d11);
                            i |= 64;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 7:
                            str6 = str16;
                            str17 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str17);
                            i |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 8:
                            str6 = str16;
                            d10 = (Double) cVarB.y(serialDescriptor, 8, C.a, d10);
                            i |= 256;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 9:
                            str6 = str16;
                            str18 = (String) cVarB.y(serialDescriptor, 9, Y0.a, str18);
                            i |= 512;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case 10:
                            str6 = str16;
                            num3 = (Integer) cVarB.y(serialDescriptor, 10, X.a, num3);
                            i |= 1024;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            str6 = str16;
                            d = (Double) cVarB.y(serialDescriptor, 11, C.a, d);
                            i |= 2048;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            str6 = str16;
                            str14 = (String) cVarB.y(serialDescriptor, 12, Y0.a, str14);
                            i |= 4096;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            str6 = str16;
                            iE2 = cVarB.e(serialDescriptor, 13);
                            i |= 8192;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            str6 = str16;
                            plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 14, PlusLink.a.a, plusLink2);
                            i |= Op.c.DELETED_ALL_CHAT_TYPE;
                            plusThumbnail4 = plusThumbnail5;
                            str16 = str6;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                cVar = cVar3;
                str = str15;
                plusLink = plusLink2;
                num = num3;
                d2 = d10;
                str2 = str17;
                d3 = d11;
                d4 = d12;
                str3 = str18;
                d5 = d13;
                plusThumbnail = plusThumbnail4;
                str4 = str16;
                str5 = str14;
                i2 = iE2;
            }
            int i6 = i;
            Double d14 = d;
            cVarB.c(serialDescriptor);
            return new PlusCatalogListItem(i6, cVar, plusThumbnail, str4, str, d4, d5, d3, str2, d2, str3, num, d14, str5, i2, plusLink, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusCatalogListItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusCatalogListItem.w(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(PlusCatalogListItem.q[0]);
            KSerializer<?> kSerializerU2 = Ny0.a.u(PlusThumbnail.a.a);
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU3 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU4 = Ny0.a.u(y0);
            C c = C.a;
            KSerializer<?> kSerializerU5 = Ny0.a.u(c);
            KSerializer<?> kSerializerU6 = Ny0.a.u(c);
            KSerializer<?> kSerializerU7 = Ny0.a.u(c);
            KSerializer<?> kSerializerU8 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU9 = Ny0.a.u(c);
            KSerializer<?> kSerializerU10 = Ny0.a.u(y0);
            KSerializer<?> kSerializer = X.a;
            return new KSerializer[]{kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, kSerializerU5, kSerializerU6, kSerializerU7, kSerializerU8, kSerializerU9, kSerializerU10, Ny0.a.u(kSerializer), Ny0.a.u(c), Ny0.a.u(y0), kSerializer, Ny0.a.u(PlusLink.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: PlusCatalogListItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Commerce01.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.Commerce02.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.Content.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public PlusCatalogListItem() {
        this((c) null, (PlusThumbnail) null, (String) null, (String) null, (Double) null, (Double) null, (Double) null, (String) null, (Double) null, (String) null, (Integer) null, (Double) null, (String) null, 0, (PlusLink) null, 32767, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ String j(PlusCatalogListItem plusCatalogListItem, Double d, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return plusCatalogListItem.i(d, z);
    }

    private final boolean v() {
        String str = this.currencyUnit;
        return str == null || StringsKt__StringsKt.z0(str) || this.currentPosition != 1;
    }

    @JvmStatic
    public static final /* synthetic */ void w(PlusCatalogListItem self, Py0.d output, SerialDescriptor serialDesc) {
        p[] pVarArr = q;
        if (output.o(serialDesc, 0) || self.type != null) {
            output.z(serialDesc, 0, pVarArr[0], self.type);
        }
        if (output.o(serialDesc, 1) || self.thumbnail != null) {
            output.z(serialDesc, 1, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 2) || self.title != null) {
            output.z(serialDesc, 2, Y0.a, self.title);
        }
        if (output.o(serialDesc, 3) || self.description != null) {
            output.z(serialDesc, 3, Y0.a, self.description);
        }
        if (output.o(serialDesc, 4) || self.regularPrice != null) {
            output.z(serialDesc, 4, C.a, self.regularPrice);
        }
        if (output.o(serialDesc, 5) || self.discountPrice != null) {
            output.z(serialDesc, 5, C.a, self.discountPrice);
        }
        if (output.o(serialDesc, 6) || self.generalPrice != null) {
            output.z(serialDesc, 6, C.a, self.generalPrice);
        }
        if (output.o(serialDesc, 7) || self.generalPriceDescription != null) {
            output.z(serialDesc, 7, Y0.a, self.generalPriceDescription);
        }
        if (output.o(serialDesc, 8) || self.specialPrice != null) {
            output.z(serialDesc, 8, C.a, self.specialPrice);
        }
        if (output.o(serialDesc, 9) || self.specialPriceDescription != null) {
            output.z(serialDesc, 9, Y0.a, self.specialPriceDescription);
        }
        if (output.o(serialDesc, 10) || self.fixedRate != null) {
            output.z(serialDesc, 10, X.a, self.fixedRate);
        }
        if (output.o(serialDesc, 11) || self.fixedAmount != null) {
            output.z(serialDesc, 11, C.a, self.fixedAmount);
        }
        if (output.o(serialDesc, 12) || self.currencyUnit != null) {
            output.z(serialDesc, 12, Y0.a, self.currencyUnit);
        }
        if (output.o(serialDesc, 13) || self.currentPosition != 0) {
            output.l(serialDesc, 13, self.currentPosition);
        }
        if (!output.o(serialDesc, 14) && self.link == null) {
            return;
        }
        output.z(serialDesc, 14, PlusLink.a.a, self.link);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getDiscountPrice() {
        return this.discountPrice;
    }

    public final String d() {
        Integer num = this.fixedRate;
        if (num == null) {
            return "";
        }
        String str = num.intValue() + "%";
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Double getFixedAmount() {
        return this.fixedAmount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Double getGeneralPrice() {
        return this.generalPrice;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGeneralPriceDescription() {
        return this.generalPriceDescription;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    public final String i(Double price, boolean hasCurrencyUnit) {
        String str;
        if (price == null) {
            return "";
        }
        String str2 = v() ? new DecimalFormat("#,##0").format(price.doubleValue()) : new DecimalFormat("#,##0.00").format(price.doubleValue());
        if (!hasCurrencyUnit || (str = this.currencyUnit) == null || StringsKt__StringsKt.z0(str)) {
            Intrinsics.g(str2);
            return str2;
        }
        if (v()) {
            return str2 + this.currencyUnit;
        }
        return this.currencyUnit + str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // en.d
    public boolean isValid() throws NoWhenBranchMatchedException {
        PlusThumbnail plusThumbnail;
        String str;
        PlusLink plusLink;
        Double d;
        String str2;
        String str3;
        if (this.type != null && (plusThumbnail = this.thumbnail) != null && plusThumbnail.isValid() && (str = this.title) != null && !StringsKt__StringsKt.z0(str)) {
            c cVar = this.type;
            int i = cVar == null ? -1 : b.a[cVar.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Double d2 = this.generalPrice;
                    if (d2 != null) {
                        Companion companion = INSTANCE;
                        if (companion.a(d2.doubleValue()) && (((d = this.specialPrice) != null && companion.a(d.doubleValue()) && (str3 = this.specialPriceDescription) != null && !StringsKt__StringsKt.z0(str3)) || (this.specialPrice == null && ((str2 = this.specialPriceDescription) == null || StringsKt__StringsKt.z0(str2))))) {
                        }
                    }
                } else if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                plusLink = this.link;
                if (plusLink == null && plusLink.isValid()) {
                    return true;
                }
            } else {
                Double d3 = this.regularPrice;
                boolean z = d3 != null && INSTANCE.a(d3.doubleValue());
                Double d4 = this.discountPrice;
                boolean z2 = d4 != null && INSTANCE.a(d4.doubleValue());
                boolean z3 = this.regularPrice != null;
                boolean z4 = this.discountPrice != null;
                if ((z3 || z4) && ((!z3 || z) && (!z4 || z2))) {
                    plusLink = this.link;
                    if (plusLink == null) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Double getRegularPrice() {
        return this.regularPrice;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Double getSpecialPrice() {
        return this.specialPrice;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSpecialPriceDescription() {
        return this.specialPriceDescription;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final PlusThumbnail getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final c getType() {
        return this.type;
    }

    public final boolean q() {
        Integer num = this.fixedRate;
        if (num != null && num.intValue() > 0) {
            return true;
        }
        Double d = this.fixedAmount;
        return d != null && d.doubleValue() > 0.0d;
    }

    public final boolean r() {
        Integer num = this.fixedRate;
        return num != null && ((double) num.intValue()) > 0.0d;
    }

    public final boolean s() {
        Double d = this.fixedAmount;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue > 0.0d && 0.0d <= dDoubleValue && dDoubleValue <= 999999.0d) {
                return true;
            }
        }
        return false;
    }

    public final boolean t() {
        Double d = this.generalPrice;
        return d != null && INSTANCE.a(d.doubleValue());
    }

    public final boolean u() {
        String str;
        Double d = this.specialPrice;
        return (d == null || !INSTANCE.a(d.doubleValue()) || (str = this.specialPriceDescription) == null || StringsKt__StringsKt.z0(str)) ? false : true;
    }

    public /* synthetic */ PlusCatalogListItem(int i, c cVar, PlusThumbnail plusThumbnail, String str, String str2, Double d, Double d2, Double d3, String str3, Double d4, String str4, Integer num, Double d5, String str5, int i2, PlusLink plusLink, T0 t0) {
        if ((i & 1) == 0) {
            this.type = null;
        } else {
            this.type = cVar;
        }
        if ((i & 2) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i & 4) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i & 8) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        if ((i & 16) == 0) {
            this.regularPrice = null;
        } else {
            this.regularPrice = d;
        }
        if ((i & 32) == 0) {
            this.discountPrice = null;
        } else {
            this.discountPrice = d2;
        }
        if ((i & 64) == 0) {
            this.generalPrice = null;
        } else {
            this.generalPrice = d3;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.generalPriceDescription = null;
        } else {
            this.generalPriceDescription = str3;
        }
        if ((i & 256) == 0) {
            this.specialPrice = null;
        } else {
            this.specialPrice = d4;
        }
        if ((i & 512) == 0) {
            this.specialPriceDescription = null;
        } else {
            this.specialPriceDescription = str4;
        }
        if ((i & 1024) == 0) {
            this.fixedRate = null;
        } else {
            this.fixedRate = num;
        }
        if ((i & 2048) == 0) {
            this.fixedAmount = null;
        } else {
            this.fixedAmount = d5;
        }
        if ((i & 4096) == 0) {
            this.currencyUnit = null;
        } else {
            this.currencyUnit = str5;
        }
        this.currentPosition = (i & 8192) == 0 ? 0 : i2;
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
    }

    public PlusCatalogListItem(c cVar, PlusThumbnail plusThumbnail, String str, String str2, Double d, Double d2, Double d3, String str3, Double d4, String str4, Integer num, Double d5, String str5, int i, PlusLink plusLink) {
        this.type = cVar;
        this.thumbnail = plusThumbnail;
        this.title = str;
        this.description = str2;
        this.regularPrice = d;
        this.discountPrice = d2;
        this.generalPrice = d3;
        this.generalPriceDescription = str3;
        this.specialPrice = d4;
        this.specialPriceDescription = str4;
        this.fixedRate = num;
        this.fixedAmount = d5;
        this.currencyUnit = str5;
        this.currentPosition = i;
        this.link = plusLink;
    }

    public /* synthetic */ PlusCatalogListItem(c cVar, PlusThumbnail plusThumbnail, String str, String str2, Double d, Double d2, Double d3, String str3, Double d4, String str4, Integer num, Double d5, String str5, int i, PlusLink plusLink, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cVar, (i2 & 2) != 0 ? null : plusThumbnail, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : d, (i2 & 32) != 0 ? null : d2, (i2 & 64) != 0 ? null : d3, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str3, (i2 & 256) != 0 ? null : d4, (i2 & 512) != 0 ? null : str4, (i2 & 1024) != 0 ? null : num, (i2 & 2048) != 0 ? null : d5, (i2 & 4096) != 0 ? null : str5, (i2 & 8192) != 0 ? 0 : i, (i2 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : plusLink);
    }
}
