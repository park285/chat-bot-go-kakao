package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusMelonMusicListItem;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: PlusMelonListContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b3\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002ONB\u0081\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010'\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u00100\u0012\u0004\b5\u0010'\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u00106\u0012\u0004\b;\u0010'\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010A\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010'\u001a\u0004\b>\u0010?R(\u0010E\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010=\u0012\u0004\bD\u0010'\u001a\u0004\bC\u0010?R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010=\u0012\u0004\bJ\u0010'\u001a\u0004\bG\u0010?\"\u0004\bH\u0010IR0\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010=\u0012\u0004\bL\u0010'\u001a\u0004\bF\u0010?\"\u0004\bK\u0010IR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010=R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010=¨\u0006P"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "", "seen0", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "header", "musicCount", "", "musicType", "buttonType", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;", "musicList", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonList", "validButtonList", "validMusicList", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "j", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "getHeader", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "setHeader", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;)V", "getHeader$annotations", "()V", "c", "I", "getMusicCount", "()I", "setMusicCount", "(I)V", "getMusicCount$annotations", "d", "Ljava/lang/String;", "getMusicType", "()Ljava/lang/String;", "setMusicType", "(Ljava/lang/String;)V", "getMusicType$annotations", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "f", "Ljava/util/List;", "getMusicListParam", "()Ljava/util/List;", "getMusicListParam$annotations", "musicListParam", "g", "getButtonListParam", "getButtonListParam$annotations", "buttonListParam", "h", "i", "setMusicList", "(Ljava/util/List;)V", "getMusicList$annotations", "setButtonList", "getButtonList$annotations", "k", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusMelonListContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    @JvmField
    public static final KSerializer<Object>[] m;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusHeader header;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int musicCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String musicType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer buttonType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<PlusMelonMusicListItem> musicListParam;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<PlusMelonMusicListItem> musicList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<PlusMelonMusicListItem> validMusicList;

    /* JADX INFO: compiled from: PlusMelonListContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusMelonListContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusMelonListContent.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/content/PlusMelonListContent;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusMelonListContent> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.content.PlusMelonListContent", aVar, 8);
            j0.p("HD", true);
            j0.p("KMC", true);
            j0.p("KMT", true);
            j0.p("BUT", false);
            j0.p("ITL", true);
            j0.p("BUL", true);
            j0.p("validButtonList", true);
            j0.p("validMusicList", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusMelonListContent deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            List list;
            List list2;
            List list3;
            List list4;
            int i2;
            PlusHeader plusHeader;
            String str;
            Integer num;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusMelonListContent.m;
            int i3 = 7;
            int i4 = 6;
            int i5 = 4;
            if (cVarB.i()) {
                PlusHeader plusHeader2 = (PlusHeader) cVarB.y(serialDescriptor, 0, PlusHeader.a.a, (Object) null);
                int iE = cVarB.e(serialDescriptor, 1);
                String str2 = (String) cVarB.y(serialDescriptor, 2, Y0.a, (Object) null);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 3, X.a, (Object) null);
                List list5 = (List) cVarB.y(serialDescriptor, 4, cVarArr[4], (Object) null);
                List list6 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], (Object) null);
                List list7 = (List) cVarB.y(serialDescriptor, 6, cVarArr[6], (Object) null);
                list = (List) cVarB.y(serialDescriptor, 7, cVarArr[7], (Object) null);
                plusHeader = plusHeader2;
                num = num2;
                str = str2;
                i = 255;
                list2 = list7;
                list3 = list6;
                list4 = list5;
                i2 = iE;
            } else {
                boolean z = true;
                int i6 = 0;
                List list8 = null;
                List list9 = null;
                List list10 = null;
                PlusHeader plusHeader3 = null;
                String str3 = null;
                Integer num3 = null;
                int iE2 = 0;
                List list11 = null;
                while (z) {
                    int i7 = i5;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i4 = 6;
                            i5 = 4;
                            break;
                        case 0:
                            plusHeader3 = (PlusHeader) cVarB.y(serialDescriptor, 0, PlusHeader.a.a, plusHeader3);
                            i6 |= 1;
                            i3 = 7;
                            i4 = 6;
                            i5 = 4;
                            break;
                        case 1:
                            iE2 = cVarB.e(serialDescriptor, 1);
                            i6 |= 2;
                            i3 = 7;
                            i5 = 4;
                            break;
                        case 2:
                            str3 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str3);
                            i6 |= 4;
                            i3 = 7;
                            i5 = 4;
                            break;
                        case 3:
                            num3 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num3);
                            i6 |= 8;
                            i3 = 7;
                            i5 = 4;
                            break;
                        case 4:
                            list11 = (List) cVarB.y(serialDescriptor, i7, cVarArr[i7], list11);
                            i6 |= 16;
                            i5 = i7;
                            i3 = 7;
                            break;
                        case 5:
                            list10 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], list10);
                            i6 |= 32;
                            i5 = i7;
                            break;
                        case 6:
                            list9 = (List) cVarB.y(serialDescriptor, i4, cVarArr[i4], list9);
                            i6 |= 64;
                            i5 = i7;
                            break;
                        case 7:
                            list8 = (List) cVarB.y(serialDescriptor, i3, cVarArr[i3], list8);
                            i6 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            i5 = i7;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i6;
                list = list8;
                list2 = list9;
                list3 = list10;
                list4 = list11;
                i2 = iE2;
                plusHeader = plusHeader3;
                str = str3;
                num = num3;
            }
            cVarB.c(serialDescriptor);
            return new PlusMelonListContent(i, plusHeader, i2, str, num, list4, list3, list2, list, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusMelonListContent value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PlusMelonListContent.j(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = PlusMelonListContent.m;
            KSerializer<?> kSerializerU = Ny0.a.u(PlusHeader.a.a);
            KSerializer<?> kSerializer = X.a;
            return new KSerializer[]{kSerializerU, kSerializer, Ny0.a.u(Y0.a), Ny0.a.u(kSerializer), Ny0.a.u(kSerializerArr[4]), Ny0.a.u(kSerializerArr[5]), Ny0.a.u(kSerializerArr[6]), Ny0.a.u(kSerializerArr[7])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        PlusMelonMusicListItem.a aVar = PlusMelonMusicListItem.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        PlusButtonListItem.a aVar2 = PlusButtonListItem.a.a;
        m = new KSerializer[]{null, null, null, null, fVar, new f<>(aVar2), new f<>(aVar2), new f<>(aVar)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlusMelonListContent(int i, PlusHeader plusHeader, int i2, String str, Integer num, List list, List list2, List list3, List list4, T0 t0) {
        super(i, t0);
        if (8 != (i & 8)) {
            E0.b(i, 8, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.header = null;
        } else {
            this.header = plusHeader;
        }
        if ((i & 2) == 0) {
            this.musicCount = 0;
        } else {
            this.musicCount = i2;
        }
        if ((i & 4) == 0) {
            this.musicType = null;
        } else {
            this.musicType = str;
        }
        this.buttonType = num;
        this.musicListParam = null;
        this.buttonListParam = null;
        if ((i & 16) == 0) {
            this.musicList = null;
        } else {
            this.musicList = list;
        }
        if ((i & 32) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list2;
        }
        if ((i & 64) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list3;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.validMusicList = null;
        } else {
            this.validMusicList = list4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void j(PlusMelonListContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = m;
        if (output.o(serialDesc, 0) || self.header != null) {
            output.z(serialDesc, 0, PlusHeader.a.a, self.header);
        }
        if (output.o(serialDesc, 1) || self.musicCount != 0) {
            output.l(serialDesc, 1, self.musicCount);
        }
        if (output.o(serialDesc, 2) || self.musicType != null) {
            output.z(serialDesc, 2, Y0.a, self.musicType);
        }
        output.z(serialDesc, 3, X.a, self.buttonType);
        if (output.o(serialDesc, 4) || !Intrinsics.e(self.i(), self.musicListParam)) {
            output.z(serialDesc, 4, pVarArr[4], self.i());
        }
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.h(), self.buttonListParam)) {
            output.z(serialDesc, 5, pVarArr[5], self.h());
        }
        if (output.o(serialDesc, 6) || self.validButtonList != null) {
            output.z(serialDesc, 6, pVarArr[6], self.validButtonList);
        }
        if (!output.o(serialDesc, 7) && self.validMusicList == null) {
            return;
        }
        output.z(serialDesc, 7, pVarArr[7], self.validMusicList);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        PlusHeader plusHeader = this.header;
        boolean z = plusHeader != null && plusHeader.isValid();
        List<PlusMelonMusicListItem> listI = i();
        boolean z2 = listI != null && (listI.isEmpty() ^ true);
        List<PlusButtonListItem> listH = h();
        return z && z2 && (listH != null && (listH.isEmpty() ^ true));
    }

    public final List<PlusButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
        }
        return this.validButtonList;
    }

    public final List<PlusMelonMusicListItem> i() {
        if (this.validMusicList == null) {
            this.validMusicList = C2534m.p(this.musicList);
        }
        return this.validMusicList;
    }
}
